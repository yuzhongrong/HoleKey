package io.horizontalsystems.solanakit.transactions

import com.metaplex.lib.programs.token_metadata.TokenMetadataProgram
import com.metaplex.lib.programs.token_metadata.accounts.MetadataAccount
import com.metaplex.lib.programs.token_metadata.accounts.MetaplexTokenStandard.FungibleAsset
import com.metaplex.lib.programs.token_metadata.accounts.MetaplexTokenStandard.NonFungible
import com.metaplex.lib.programs.token_metadata.accounts.MetaplexTokenStandard.NonFungibleEdition
import com.solana.api.Api
import com.solana.api.getMultipleAccounts
import com.solana.core.PublicKey
import com.solana.models.buffer.BufferInfo
import com.solana.models.buffer.Mint
import com.solana.programs.TokenProgram
import io.horizontalsystems.solanakit.SolanaKit
import io.horizontalsystems.solanakit.database.transaction.TransactionStorage
import io.horizontalsystems.solanakit.models.FullTokenTransfer
import io.horizontalsystems.solanakit.models.FullTransaction
import io.horizontalsystems.solanakit.models.LastSyncedTransaction
import io.horizontalsystems.solanakit.models.MintAccount
import io.horizontalsystems.solanakit.models.RpcSource
import io.horizontalsystems.solanakit.models.TokenAccount
import io.horizontalsystems.solanakit.models.TokenTransfer
import io.horizontalsystems.solanakit.models.Transaction
import io.horizontalsystems.solanakit.noderpc.NftClient
import io.horizontalsystems.solanakit.noderpc.endpoints.SignatureInfo
import io.horizontalsystems.solanakit.noderpc.endpoints.getSignaturesForAddress
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.math.BigDecimal
import java.net.HttpURLConnection
import java.net.URL
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

interface ITransactionListener {
    fun onUpdateTransactionSyncState(syncState: SolanaKit.SyncState)
}

class TransactionSyncer(
    private val publicKey: PublicKey,
    private val rpcClient: Api,
    private val solscanClient: SolscanClient,
    private val nftClient: NftClient,
    private val storage: TransactionStorage,
    private val transactionManager: TransactionManager,
    private val pendingTransactionSyncer: PendingTransactionSyncer,
    private val rpcSource: RpcSource
) {
    var syncState: SolanaKit.SyncState = SolanaKit.SyncState.NotSynced(SolanaKit.SyncError.NotStarted())
        private set(value) {
            if (value != field) {
                field = value
                listener?.onUpdateTransactionSyncState(value)
            }
        }

    var listener: ITransactionListener? = null

    suspend fun sync() {
        if (syncState is SolanaKit.SyncState.Syncing) {
            android.util.Log.d(TAG, "[Syncer] Already syncing, skipping...")
            return
        }

        android.util.Log.d(TAG, "[Syncer] ========== Starting sync ==========")
        syncState = SolanaKit.SyncState.Syncing()

        android.util.Log.d(TAG, "[Syncer] Step 1: Syncing pending transactions...")
        pendingTransactionSyncer.sync()
        android.util.Log.d(TAG, "[Syncer] Step 1: Pending sync completed")

        val lastTransactionHash = storage.lastNonPendingTransaction()?.hash
        val lastTxTimestamp = storage.lastNonPendingTransaction()?.timestamp
        android.util.Log.d(TAG, "[Syncer] Last non-pending tx hash: $lastTransactionHash")
        android.util.Log.d(TAG, "[Syncer] Last non-pending tx timestamp: $lastTxTimestamp")

        // 检查 checkpoint 交易是否缺失详情，如果缺失则补全
        if (lastTransactionHash != null) {
            val checkpointTx: FullTransaction? = storage.getFullTransactions(listOf(lastTransactionHash)).firstOrNull()
            if (checkpointTx != null) {
                val tx = checkpointTx.transaction
                val needsEnhancement = tx.from == null && tx.to == null && checkpointTx.tokenTransfers.isEmpty()
                android.util.Log.d(TAG, "[Syncer] Checkpoint tx details: from=${tx.from}, to=${tx.to}, amount=${tx.amount}, tokenTransfers=${checkpointTx.tokenTransfers.size}")
                
                if (needsEnhancement) {
                    android.util.Log.d(TAG, "[Syncer] Checkpoint transaction is missing details, will enhance it")
                    try {
                        val enhancedList = enhanceTransactionsFromRpc(listOf(checkpointTx), mutableMapOf())
                        if (enhancedList.isNotEmpty()) {
                            val enhanced = enhancedList.first()
                            android.util.Log.d(TAG, "[Syncer] Enhanced checkpoint: from=${enhanced.transaction.from}, to=${enhanced.transaction.to}, amount=${enhanced.transaction.amount}, tokens=${enhanced.tokenTransfers.size}")
                            // 更新到数据库
                            transactionManager.handle(listOf(enhanced), emptyList<TokenAccount>())
                            android.util.Log.d(TAG, "[Syncer] Checkpoint transaction enhanced successfully")
                        }
                    } catch (e: Exception) {
                        android.util.Log.w(TAG, "[Syncer] Failed to enhance checkpoint transaction: ${e.message}")
                    }
                }
            }
        }

        try {
            android.util.Log.d(TAG, "[Syncer] Step 2: Fetching signatures from RPC node...")
            android.util.Log.d(TAG, "[Syncer] RPC URL: ${rpcSource.url}")
            
            // 获取所有需要查询的地址（主地址 + 所有 Token Accounts）
            val allTokenAccounts = storage.getTokenAccounts()
            val addressesToQuery = mutableListOf<PublicKey>()
            addressesToQuery.add(publicKey)  // 主地址
            allTokenAccounts.forEach { addressesToQuery.add(PublicKey.valueOf(it.address)) }  // Token Accounts
            
            android.util.Log.d(TAG, "[Syncer] Querying ${addressesToQuery.size} addresses (1 main + ${allTokenAccounts.size} token accounts)")
            android.util.Log.d(TAG, "[Syncer] Using strategy: until-based (checkpoint: $lastTransactionHash)")
            
            val rpcSignatureInfos = getSignaturesFromMultipleAddresses(addressesToQuery, lastTransactionHash)
            android.util.Log.d(TAG, "[Syncer] Step 2: Got ${rpcSignatureInfos.size} unique signatures from RPC")
            
            // 打印 RPC 返回的时间范围
            if (rpcSignatureInfos.isNotEmpty()) {
                val timestamps = rpcSignatureInfos.mapNotNull { it.blockTime }
                if (timestamps.isNotEmpty()) {
                    android.util.Log.d(TAG, "[Syncer] RPC signatures time range: ${timestamps.minOrNull()} to ${timestamps.maxOrNull()}")
                }
            }
            
            // 打印每个 RPC 签名的详细信息
            rpcSignatureInfos.forEachIndexed { index, sig ->
                android.util.Log.d(TAG, "[Syncer] RPC Signature[$index]: hash=${sig.signature}, blockTime=${sig.blockTime}, err=${sig.err}, slot=${sig.slot}, memo=${sig.memo}")
            }

            // Step 3 & 4: Try to fetch from Solscan, but continue if it fails (network issue)
            var solTransfers = emptyList<SolscanTransaction>()
            var splTransfers = emptyList<SolscanTransaction>()
            
            try {
                android.util.Log.d(TAG, "[Syncer] Step 3: Fetching SOL transfers from Solscan...")
                solTransfers = solscanClient.solTransfers(publicKey.toBase58(), storage.getSyncedBlockTime(solscanClient.solSyncSourceName)?.hash)
                android.util.Log.d(TAG, "[Syncer] Step 3: Got ${solTransfers.size} SOL transfers")
                // 打印每个 SOL 转账的详细信息
                solTransfers.forEachIndexed { index, tx ->
                    android.util.Log.d(TAG, "[Syncer] SOL Transfer[$index]: hash=${tx.hash}, from=${tx.solTransferSource}, to=${tx.solTransferDestination}, amount=${tx.solAmount}, blockTime=${tx.blockTime}")
                }
            } catch (e: Throwable) {
                android.util.Log.w(TAG, "[Syncer] Step 3: Solscan SOL transfers failed (continuing without it): ${e.message}")
            }

            try {
                android.util.Log.d(TAG, "[Syncer] Step 4: Fetching SPL transfers from Solscan...")
                splTransfers = solscanClient.splTransfers(publicKey.toBase58(), storage.getSyncedBlockTime(solscanClient.splSyncSourceName)?.hash)
                android.util.Log.d(TAG, "[Syncer] Step 4: Got ${splTransfers.size} SPL transfers")
                // 打印每个 SPL 转账的详细信息
                splTransfers.forEachIndexed { index, tx ->
                    android.util.Log.d(TAG, "[Syncer] SPL Transfer[$index]: hash=${tx.hash}, mint=${tx.mintAccountAddress}, change=${tx.splBalanceChange}, tokenAccount=${tx.tokenAccountAddress}, blockTime=${tx.blockTime}")
                }
            } catch (e: Throwable) {
                android.util.Log.w(TAG, "[Syncer] Step 4: Solscan SPL transfers failed (continuing without it): ${e.message}")
            }

            val solscanExportedTxs = (solTransfers + splTransfers).sortedByDescending { it.blockTime }
            android.util.Log.d(TAG, "[Syncer] Total Solscan txs: ${solscanExportedTxs.size}")

            android.util.Log.d(TAG, "[Syncer] Step 5: Getting mint accounts...")
            val mintAddresses = solscanExportedTxs.mapNotNull { it.mintAccountAddress }.toSet().toList()
            android.util.Log.d(TAG, "[Syncer] Found ${mintAddresses.size} unique mint addresses")
            val mintAccounts = getMintAccounts(mintAddresses)
            android.util.Log.d(TAG, "[Syncer] Step 5: Got ${mintAccounts.size} mint accounts")

            android.util.Log.d(TAG, "[Syncer] Step 6: Building token accounts...")
            val tokenAccounts = buildTokenAccounts(solscanExportedTxs, mintAccounts)
            android.util.Log.d(TAG, "[Syncer] Step 6: Built ${tokenAccounts.size} token accounts")

            android.util.Log.d(TAG, "[Syncer] Step 7: Merging transactions...")
            var transactions = merge(rpcSignatureInfos, solscanExportedTxs, mintAccounts)
            android.util.Log.d(TAG, "[Syncer] Step 7: Merged ${transactions.size} transactions")

            // 补全缺失详情的交易（例如 Solscan 返回空的情况）
            val transactionsToEnhance = transactions.filter { fullTx ->
                fullTx.transaction.from == null && fullTx.transaction.to == null && fullTx.tokenTransfers.isEmpty()
            }
            if (transactionsToEnhance.isNotEmpty()) {
                android.util.Log.d(TAG, "[Syncer] Step 7.5: Enhancing ${transactionsToEnhance.size} transactions via RPC...")
                val enhancedMintAccounts = mintAccounts.toMutableMap()
                val enhancedTransactions = enhanceTransactionsFromRpc(transactionsToEnhance, enhancedMintAccounts)
                
                // 替换列表中的交易
                val txMap = transactions.associateBy { it.transaction.hash }.toMutableMap()
                enhancedTransactions.forEach { txMap[it.transaction.hash] = it }
                transactions = txMap.values.toList()
                android.util.Log.d(TAG, "[Syncer] Step 7.5: Enhancement completed")
            }

            // 打印合并并增强后每个交易的完整数据
            transactions.forEachIndexed { index, fullTx ->
                val tx = fullTx.transaction
                android.util.Log.d(TAG, "[Syncer] FinalTx[$index]: hash=${tx.hash}, from=${tx.from}, to=${tx.to}, amount=${tx.amount}, fee=${tx.fee}, tokenTransfers=${fullTx.tokenTransfers.size}")
            }

            android.util.Log.d(TAG, "[Syncer] Step 8: Handling transactions...")
            transactionManager.handle(transactions, tokenAccounts)
            android.util.Log.d(TAG, "[Syncer] Step 8: Transactions handled")

            if (solTransfers.isNotEmpty()) {
                storage.setSyncedBlockTime(LastSyncedTransaction(solscanClient.solSyncSourceName, solTransfers.first().hash))
                android.util.Log.d(TAG, "[Syncer] Updated SOL sync checkpoint: ${solTransfers.first().hash}")
            }

            if (splTransfers.isNotEmpty()) {
                storage.setSyncedBlockTime(LastSyncedTransaction(solscanClient.splSyncSourceName, splTransfers.first().hash))
                android.util.Log.d(TAG, "[Syncer] Updated SPL sync checkpoint: ${splTransfers.first().hash}")
            }

            syncState = SolanaKit.SyncState.Synced()
            android.util.Log.d(TAG, "[Syncer] ========== Sync completed successfully ==========")
        } catch (exception: Throwable) {
            android.util.Log.e(TAG, "[Syncer] ========== Sync FAILED ==========", exception)
            android.util.Log.e(TAG, "[Syncer] Error: ${exception.message}")
            syncState = SolanaKit.SyncState.NotSynced(exception)
        }
    }

    private fun merge(rpcSignatureInfos: List<SignatureInfo>, solscanTxsMap: List<SolscanTransaction>, mintAccounts: Map<String, MintAccount>): List<FullTransaction> {
        val transactions = mutableMapOf<String, FullTransaction>()

        android.util.Log.d(TAG, "[Merge] Starting merge: ${rpcSignatureInfos.size} RPC signatures, ${solscanTxsMap.size} Solscan txs")
        android.util.Log.d(TAG, "[Merge] MintAccounts available: ${mintAccounts.keys.joinToString()}")

        for (signatureInfo in rpcSignatureInfos) {
            signatureInfo.blockTime?.let { blockTime ->
                val transaction = Transaction(signatureInfo.signature, blockTime, error = signatureInfo.err?.toString(), pending = false)
                transactions[signatureInfo.signature] = FullTransaction(transaction, listOf())
            }
        }

        val groupedSolscanTxs = solscanTxsMap.groupBy { it.hash }
        android.util.Log.d(TAG, "[Merge] Grouped into ${groupedSolscanTxs.size} unique tx hashes")

        for ((hash, solscanTxs) in groupedSolscanTxs) {
            try {
                android.util.Log.d(TAG, "[Merge] Processing tx: $hash (${solscanTxs.size} Solscan entries)")
                val existingTransaction = transactions[hash]?.transaction
                val solscanTx = solscanTxs.first()
                
                android.util.Log.d(TAG, "[Merge]   SOL: from=${solscanTx.solTransferSource}, to=${solscanTx.solTransferDestination}, amount=${solscanTx.solAmount}")
                
                // Solscan 返回的 solAmount 是 lamports（Long），需要转换为 SOL：lamports / 10^9
                val solAmountInSol = solscanTx.solAmount?.let { lamports ->
                    BigDecimal(lamports).movePointLeft(9)  // 1 SOL = 10^9 lamports
                }
                
                val mergedTransaction = Transaction(
                    hash,
                    existingTransaction?.timestamp ?: solscanTx.blockTime,
                    solscanTx.fee?.toBigDecimalOrNull(),
                    solscanTx.solTransferSource,
                    solscanTx.solTransferDestination,
                    solAmountInSol,  // 使用转换后的 SOL 数量
                    existingTransaction?.error,
                    pending = false
                )

                val tokenTransfers: List<FullTokenTransfer> = solscanTxs.mapNotNull { tx ->
                    val mintAddress = tx.mintAccountAddress
                    if (mintAddress == null) {
                        android.util.Log.d(TAG, "[Merge]   Entry has no mintAccountAddress (SOL transfer only)")
                        return@mapNotNull null
                    }
                    
                    val mintAccount = mintAccounts[mintAddress]
                    if (mintAccount == null) {
                        android.util.Log.w(TAG, "[Merge]   MintAccount NOT FOUND for: $mintAddress")
                        return@mapNotNull null
                    }
                    
                    // Solscan 返回的 splBalanceChange 已经是 UI 单位（已除以 decimals），直接使用
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "] Processing token transfer: mint=" + mintAddress)
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "]   Raw splBalanceChange from API: " + tx.splBalanceChange)
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "]   MintAccount decimals: " + mintAccount.decimals)
                    
                    val amount = tx.splBalanceChange?.toBigDecimalOrNull()
                    if (amount == null) {
                        android.util.Log.w(TAG, "[Merge]   [TX: " + hash + "] splBalanceChange is null for mint: " + mintAddress)
                        return@mapNotNull null
                    }
                    
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "]   Parsed amount as BigDecimal: " + amount)
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "]   Amount > BigDecimal.ZERO? " + (amount > BigDecimal.ZERO))
                    android.util.Log.d(TAG, "[Merge]   [TX: " + hash + "] Final TokenTransfer: symbol=" + mintAccount.symbol + ", name=" + mintAccount.name + ", amount=" + amount + " (UI unit), incoming=" + (amount > BigDecimal.ZERO))
                    
                    FullTokenTransfer(
                        TokenTransfer(hash, mintAddress, amount > BigDecimal.ZERO, amount),
                        mintAccount
                    )
                }

                android.util.Log.d(TAG, "[Merge]   Created ${tokenTransfers.size} tokenTransfers for tx $hash")
                transactions[hash] = FullTransaction(mergedTransaction, tokenTransfers)
            } catch (e: Throwable) {
                android.util.Log.e(TAG, "[Merge]   Error processing tx $hash: ${e.message}", e)
                continue
            }
        }

        android.util.Log.d(TAG, "[Merge] Finished: ${transactions.size} total transactions")
        return transactions.values.toList()
    }

    private suspend fun getSignaturesFromMultipleAddresses(addresses: List<PublicKey>, lastTransactionHash: String?): List<SignatureInfo> {
        android.util.Log.d(TAG, "[Syncer] Fetching signatures from ${addresses.size} addresses...")
        
        val allSignatures = mutableMapOf<String, SignatureInfo>()  // 使用 Map 去重
        
        for ((index, address) in addresses.withIndex()) {
            android.util.Log.d(TAG, "[Syncer] Fetching signatures for address[$index]: ${address.toBase58()}")
            try {
                val signatures = getSignaturesFromRpcNode(address, lastTransactionHash)
                android.util.Log.d(TAG, "[Syncer] Address[$index] returned ${signatures.size} signatures")
                
                // 合并到总列表，自动去重（相同的交易哈希只保留一份）
                signatures.forEach { sig ->
                    if (!allSignatures.containsKey(sig.signature)) {
                        allSignatures[sig.signature] = sig
                    }
                }
            } catch (e: Exception) {
                android.util.Log.w(TAG, "[Syncer] Failed to fetch signatures for address[$index]: ${e.message}")
            }
        }
        
        // 按时间排序（最新的在前）
        val sortedSignatures = allSignatures.values.sortedByDescending { it.blockTime }
        android.util.Log.d(TAG, "[Syncer] Total unique signatures after merging: ${sortedSignatures.size}")
        
        return sortedSignatures
    }

    private suspend fun getSignaturesFromRpcNode(address: PublicKey, lastTransactionHash: String?): List<SignatureInfo> {
        android.util.Log.d(TAG, "[Syncer] Using until-based pagination strategy (checkpoint: $lastTransactionHash)")
        
        val signatureObjects = mutableListOf<SignatureInfo>()
        var untilSignature: String? = null  // 用于分页的 until 参数

        do {
            // 第一次：until=null（获取最新交易）
            // 后续：until=上一批最后一个签名（继续向前翻页）
            val signatureObjectsChunk = getSignaturesChunk(address, untilSignature)
            
            if (signatureObjectsChunk.isEmpty()) {
                android.util.Log.d(TAG, "[Syncer] No more signatures, stopping pagination")
                break
            }
            
            android.util.Log.d(TAG, "[Syncer] Fetched ${signatureObjectsChunk.size} signatures (until: $untilSignature)")
            
            // 打印本批次所有签名
            signatureObjectsChunk.forEachIndexed { index, sig ->
                android.util.Log.d(TAG, "[Syncer]   [$index] ${sig.signature} (blockTime: ${sig.blockTime})")
            }
            
            // 检查是否遇到数据库中已有的交易（checkpoint）
            val checkpointIndex = signatureObjectsChunk.indexOfFirst { it.signature == lastTransactionHash }
            
            if (checkpointIndex >= 0) {
                // 找到 checkpoint，只添加 checkpoint 之前的新交易（不包括 checkpoint 本身）
                val newSignatures = signatureObjectsChunk.subList(0, checkpointIndex)
                signatureObjects.addAll(newSignatures)
                android.util.Log.d(TAG, "[Syncer] Found checkpoint at index $checkpointIndex, added ${newSignatures.size} new signatures before it")
                android.util.Log.d(TAG, "[Syncer] Total fetched: ${signatureObjects.size} new signatures")
                break
            } else {
                // 没找到 checkpoint，添加全部并继续翻页
                signatureObjects.addAll(signatureObjectsChunk)
                android.util.Log.d(TAG, "[Syncer] Checkpoint not found, added all ${signatureObjectsChunk.size} signatures, total: ${signatureObjects.size}")
            }
            
            // 如果返回的数量小于限制，说明已经到达历史记录末尾
            if (signatureObjectsChunk.size < rpcSignaturesCount) {
                android.util.Log.d(TAG, "[Syncer] Reached end of history (got ${signatureObjectsChunk.size} < $rpcSignaturesCount)")
                break
            }
            
            // 更新 until 参数为本批次最后一个签名，继续向前翻页
            untilSignature = signatureObjectsChunk.last().signature
            android.util.Log.d(TAG, "[Syncer] Continuing pagination with until: $untilSignature")

        } while (true)

        android.util.Log.d(TAG, "[Syncer] Pagination completed, total new signatures: ${signatureObjects.size}")
        return signatureObjects
    }

    private suspend fun getSignaturesChunk(address: PublicKey, until: String? = null) = suspendCoroutine<List<SignatureInfo>> { continuation ->
        android.util.Log.d(TAG, "[Syncer] Fetching signature chunk - until: $until")
        rpcClient.getSignaturesForAddress(address, until = until, before = null, limit = rpcSignaturesCount) { result ->
            result.onSuccess { signatureObjects ->
                android.util.Log.d(TAG, "[Syncer] Signature chunk received: ${signatureObjects.size} signatures")
                continuation.resume(signatureObjects)
            }

            result.onFailure { exception ->
                android.util.Log.e(TAG, "[Syncer] Failed to fetch signature chunk: ${exception.message}", exception)
                continuation.resumeWithException(exception)
            }
        }
    }

    private suspend fun getMintAccounts(mintAddresses: List<String>) : Map<String, MintAccount> {
        if (mintAddresses.isEmpty()) {
            return mutableMapOf()
        }

        val publicKeys = mintAddresses.map { PublicKey.valueOf(it) }

        val mintAccountData = suspendCoroutine<List<BufferInfo<Mint>?>> { continuation ->
            rpcClient.getMultipleAccounts(publicKeys, Mint::class.java) { result ->
                result.onSuccess {
                    continuation.resume(it)
                }

                result.onFailure { exception ->
                    continuation.resumeWithException(exception)
                }
            }
        }

        val metadataAccountsMap = mutableMapOf<String, MetadataAccount>()
        nftClient.findAllByMintList(publicKeys).getOrThrow()
            .filterNotNull()
            .filter { it.owner == tokenMetadataProgramId }
            .forEach {
                val metadata = it.data?.value ?: return@forEach
                metadataAccountsMap[metadata.mint.toBase58()] = metadata
            }

        val mintAccounts = mutableMapOf<String, MintAccount>()

        for ((index, mintAddress) in mintAddresses.withIndex()) {
            val account = mintAccountData[index] ?: continue
            val owner = account.owner
            val mint = account.data?.value

            if (owner != tokenProgramId || mint == null) continue

            val metadataAccount = metadataAccountsMap[mintAddress]

            val isNft = when {
                mint.decimals != 0 -> false
                mint.supply == 1L && mint.mintAuthority == null -> true
                metadataAccount?.tokenStandard == NonFungible -> true
                metadataAccount?.tokenStandard == FungibleAsset -> true
                metadataAccount?.tokenStandard == NonFungibleEdition -> true
                else -> false
            }

            val collectionAddress = metadataAccount?.collection?.let {
                if (!it.verified) return@let null
                it.key.toBase58()
            }

            val mintAccount = MintAccount(
                mintAddress, mint.decimals, mint.supply,
                isNft,
                metadataAccount?.data?.name,
                metadataAccount?.data?.symbol,
                metadataAccount?.data?.uri,
                collectionAddress
            )

            mintAccounts[mintAddress] = mintAccount
        }

        return mintAccounts
    }

    private fun buildTokenAccounts(solscanExportedTxs: List<SolscanTransaction>, mintAccounts: Map<String, MintAccount>): List<TokenAccount> =
        solscanExportedTxs.mapNotNull { solscanTx ->
            val mintAccount = solscanTx.mintAccountAddress?.let { mintAccounts[it] } ?: return@mapNotNull null
            val tokenAccountAddress = solscanTx.tokenAccountAddress ?: return@mapNotNull null

            TokenAccount(tokenAccountAddress, mintAccount.address, BigDecimal.ZERO, mintAccount.decimals)
        }.toSet().toMutableList()

    private suspend fun enhanceTransactionsFromRpc(transactions: List<FullTransaction>, mintAccounts: MutableMap<String, MintAccount>): List<FullTransaction> {
        val enhancedTransactions = mutableListOf<FullTransaction>()
        val userAddress = publicKey.toBase58()
        
        // 获取所有属于用户的 Token Account 地址，用于匹配交易中的账户
        val userTokenAccountAddresses = storage.getTokenAccounts().map { it.address }.toSet()
        android.util.Log.d(TAG, "[Enhance] User has ${userTokenAccountAddresses.size} token accounts in storage")

        for (fullTx in transactions) {
            try {
                android.util.Log.d(TAG, "[Enhance] Fetching details for tx: ${fullTx.transaction.hash}")
                val json = fetchTransactionDetails(fullTx.transaction.hash) ?: continue
                            
                val meta = json.optJSONObject("meta") ?: continue
                val transactionJson = json.optJSONObject("transaction") ?: continue
                val message = transactionJson.optJSONObject("message") ?: continue
                val accountKeysArray = message.optJSONArray("accountKeys") ?: continue
                            
                // V0 交易支持：合并基础 accountKeys 和 loadedAddresses
                val loadedAddresses = meta.optJSONObject("loadedAddresses")
                val writable = loadedAddresses?.optJSONArray("writable") ?: org.json.JSONArray()
                val readonly = loadedAddresses?.optJSONArray("readonly") ?: org.json.JSONArray()
                            
                // 构建完整的账户列表：基础 accountKeys + writable + readonly
                val fullAccountKeys = mutableListOf<String>()
                for (i in 0 until accountKeysArray.length()) {
                    fullAccountKeys.add(accountKeysArray.getString(i))
                }
                for (i in 0 until writable.length()) {
                    fullAccountKeys.add(writable.getString(i))
                }
                for (i in 0 until readonly.length()) {
                    fullAccountKeys.add(readonly.getString(i))
                }
                            
                val accountKeys = fullAccountKeys
                android.util.Log.d(TAG, "[Enhance] Total accountKeys: ${accountKeys.size} (base: ${accountKeysArray.length()}, writable: ${writable.length()}, readonly: ${readonly.length()})")
                
                // 只要交易中涉及主地址或任何已知的 Token Account，就继续解析
                val userIndex = accountKeys.indexOf(userAddress)
                val involvedTokenAccountIndices = accountKeys.indices.filter { i -> userTokenAccountAddresses.contains(accountKeys[i]) }
                
                if (userIndex == -1 && involvedTokenAccountIndices.isEmpty()) {
                    android.util.Log.w(TAG, "[Enhance] No user related address (main or token account) found in accountKeys for tx ${fullTx.transaction.hash}")
                    continue
                }

                // 1. 解析 SOL 变化（仅限涉及主地址时）
                val preBalances = meta.optJSONArray("preBalances")
                val postBalances = meta.optJSONArray("postBalances")
                var solAmount: BigDecimal? = null
                var fromAddress: String? = null
                var toAddress: String? = null

                if (userIndex != -1 && preBalances != null && postBalances != null) {
                    val pre = preBalances.getLong(userIndex)
                    val post = postBalances.getLong(userIndex)
                    val diff = post - pre
                    if (diff != 0L) {
                        solAmount = BigDecimal(diff).abs().movePointLeft(9)
                        if (diff > 0) {
                            toAddress = userAddress
                            // 尝试寻找发送者（通常是第一个签名的账户）
                            fromAddress = accountKeys.firstOrNull()
                        } else {
                            fromAddress = userAddress
                            // 尝试寻找接收者（寻找 balance 增加最多的账户）
                            var maxIncrease = 0L
                            var receiverIndex = -1
                            for (i in 0 until preBalances.length()) {
                                if (i == userIndex) continue
                                val d = postBalances.getLong(i) - preBalances.getLong(i)
                                if (d > maxIncrease) {
                                    maxIncrease = d
                                    receiverIndex = i
                                }
                            }
                            if (receiverIndex != -1) toAddress = accountKeys[receiverIndex]
                        }
                    }
                }

                // 2. 解析代币变化 (Token Transfers)
                val preTokenBalances = meta.optJSONArray("preTokenBalances")
                val postTokenBalances = meta.optJSONArray("postTokenBalances")
                val tokenTransfers = mutableListOf<FullTokenTransfer>()
                
                val tokenChanges = mutableMapOf<String, BigDecimal>() // mint -> net change
                val mintsToFetch = mutableSetOf<String>()
                
                fun processTokenBalances(balances: org.json.JSONArray?, isPost: Boolean) {
                    if (balances == null) return
                    for (i in 0 until balances.length()) {
                        val balanceObj = balances.getJSONObject(i)
                        val accountIdx = balanceObj.getInt("accountIndex")
                        val mint = balanceObj.getString("mint")
                        val owner = balanceObj.optString("owner", "")
                        val uiBalance = balanceObj.getJSONObject("uiTokenAmount").optDouble("uiAmount", 0.0)
                        val rawBalance = balanceObj.getJSONObject("uiTokenAmount").optString("amount", "0")
                        android.util.Log.d(TAG, "[Enhance] Token balance (${if(isPost) "post" else "pre"}): mint=$mint, uiAmount=$uiBalance, rawAmount=$rawBalance")
                        
                        // 匹配逻辑：owner 是主地址，或者 accountIndex 对应的地址是用户的 Token Account 地址
                        val isUserAccount = owner == userAddress || (accountIdx < accountKeys.size && userTokenAccountAddresses.contains(accountKeys[accountIdx]))
                        
                        if (!isUserAccount) continue
                        
                        val multiplier = if (isPost) 1.0 else -1.0
                        tokenChanges[mint] = (tokenChanges[mint] ?: BigDecimal.ZERO) + BigDecimal(uiBalance * multiplier)
                        mintsToFetch.add(mint)
                    }
                }
                
                processTokenBalances(preTokenBalances, false)
                processTokenBalances(postTokenBalances, true)
                
                // 补全缺失的 Mint 信息
                val missingMints = mintsToFetch.filter { !mintAccounts.containsKey(it) }
                if (missingMints.isNotEmpty()) {
                    try {
                        mintAccounts.putAll(getMintAccounts(missingMints))
                    } catch (e: Exception) {
                        android.util.Log.w(TAG, "[Enhance] Failed to fetch ${missingMints.size} mint accounts (rentEpoch overflow?): ${e.message}")
                        // 创建简化的 MintAccount（从 tokenBalances 中提取 decimals）
                        missingMints.forEach { mint ->
                            // 尝试从 postTokenBalances 中找到该 mint 的 decimals
                            var decimals = 0
                            postTokenBalances?.let { balances ->
                                for (i in 0 until balances.length()) {
                                    val balanceObj = balances.getJSONObject(i)
                                    if (balanceObj.getString("mint") == mint) {
                                        decimals = balanceObj.getJSONObject("uiTokenAmount").getInt("decimals")
                                        break
                                    }
                                }
                            }
                            
                            mintAccounts[mint] = MintAccount(
                                address = mint,
                                decimals = decimals,
                                supply = 0L,
                                isNft = false,
                                name = null,
                                symbol = null,
                                uri = null,
                                collectionAddress = null
                            )
                            android.util.Log.d(TAG, "[Enhance] Created fallback MintAccount for $mint (decimals=$decimals)")
                        }
                    }
                }
                
                for ((mint, change) in tokenChanges) {
                    if (change.signum() == 0) continue
                    val mintAccount = mintAccounts[mint] ?: continue
                    // 关键修复：确保amount精度正确，避免浮点数精度问题
                    val cleanedAmount = change.abs().stripTrailingZeros()
                    android.util.Log.d(TAG, "[Enhance] Final TokenTransfer: mint=$mint, symbol=${mintAccount.symbol}, uiAmount=$cleanedAmount (decimal precision fixed), decimals=${mintAccount.decimals}")
                    tokenTransfers.add(FullTokenTransfer(
                        TokenTransfer(fullTx.transaction.hash, mint, change.signum() > 0, cleanedAmount),
                        mintAccount
                    ))
                }

                val enhancedTx = fullTx.transaction.copy(
                    from = fromAddress ?: fullTx.transaction.from,
                    to = toAddress ?: fullTx.transaction.to,
                    amount = solAmount ?: fullTx.transaction.amount,
                    fee = BigDecimal(meta.optLong("fee", 0L)).movePointLeft(9)
                )
                
                enhancedTransactions.add(FullTransaction(enhancedTx, tokenTransfers))
                android.util.Log.d(TAG, "[Enhance] Successfully enhanced tx: ${fullTx.transaction.hash}. SOL diff: $solAmount, Tokens: ${tokenTransfers.size}")

            } catch (e: Exception) {
                android.util.Log.e(TAG, "[Enhance] Failed to enhance tx ${fullTx.transaction.hash}: ${e.message}", e)
                e.printStackTrace()
                enhancedTransactions.add(fullTx)
            }
        }
        return enhancedTransactions
    }

    private suspend fun fetchTransactionDetails(signature: String): JSONObject? = withContext(Dispatchers.IO) {
        var connection: HttpURLConnection? = null
        try {
            connection = URL(rpcSource.url.toString()).openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true
            connection.connectTimeout = 10000
            connection.readTimeout = 10000

            val body = """{"jsonrpc":"2.0","id":1,"method":"getTransaction","params":["$signature",{"encoding":"json","maxSupportedTransactionVersion":0}]}"""
            connection.outputStream.use { it.write(body.toByteArray()) }

            if (connection.responseCode == HttpURLConnection.HTTP_OK) {
                val response = connection.inputStream.use { it.bufferedReader().readText() }
                return@withContext JSONObject(response).optJSONObject("result")
            }
        } catch (e: Exception) {
            android.util.Log.e(TAG, "[Enhance] RPC getTransaction call failed: ${e.message}")
        } finally {
            connection?.disconnect()
        }
        null
    }

    companion object {
        private const val TAG = "SOLANA_SYNC"  // 统一标签：交易同步相关所有日志
        val tokenProgramId = TokenProgram.PROGRAM_ID.toBase58()
        val tokenMetadataProgramId = TokenMetadataProgram.publicKey.toBase58()
        const val rpcSignaturesCount = 50  // 降低为 50，避免 RPC 节点拒绝
    }

}
