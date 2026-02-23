package io.horizontalsystems.solanakit.transactions

import com.solana.actions.Action
import com.solana.core.Account
import com.solana.core.PublicKey
import com.solana.core.TransactionInstruction
import io.horizontalsystems.solanakit.SolanaKit
import io.horizontalsystems.solanakit.core.TokenAccountManager
import io.horizontalsystems.solanakit.database.transaction.TransactionStorage
import io.horizontalsystems.solanakit.models.Address
import io.horizontalsystems.solanakit.models.FullTokenTransfer
import io.horizontalsystems.solanakit.models.FullTransaction
import io.horizontalsystems.solanakit.models.RpcSource
import io.horizontalsystems.solanakit.models.TokenAccount
import io.horizontalsystems.solanakit.models.TokenTransfer
import io.horizontalsystems.solanakit.models.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.rx2.await
import org.sol4k.Connection
import org.sol4k.api.Commitment
import java.math.BigDecimal
import java.time.Instant

class TransactionManager(
    private val address: Address,
    private val storage: TransactionStorage,
    private val rpcAction: Action,
    private val tokenAccountManager: TokenAccountManager,
    private val rpcSource: RpcSource
) {

    private val addressString = address.publicKey.toBase58()
    private val _transactionsFlow = MutableStateFlow<List<FullTransaction>>(listOf())
    val transactionsFlow: StateFlow<List<FullTransaction>> = _transactionsFlow
    
    companion object {
        private const val TAG = "SOLANA_SYNC"  // 统一标签：与 TransactionSyncer 保持一致
    }

    fun allTransactionsFlow(incoming: Boolean?): Flow<List<FullTransaction>> = _transactionsFlow.map { txList ->
        val incoming = incoming ?: return@map txList

        txList.filter { fullTransaction ->
            hasSolTransfer(fullTransaction, incoming) || fullTransaction.tokenTransfers.any { it.tokenTransfer.incoming == incoming }
        }
    }.filter { it.isNotEmpty() }

    fun solTransactionsFlow(incoming: Boolean?): Flow<List<FullTransaction>> = _transactionsFlow.map { txList ->
        txList.filter { hasSolTransfer(it, incoming) }
    }.filter { it.isNotEmpty() }

    fun splTransactionsFlow(mintAddress: String, incoming: Boolean?): Flow<List<FullTransaction>> = _transactionsFlow.map { txList ->
        txList.filter { fullTransaction ->
            hasSplTransfer(mintAddress, fullTransaction.tokenTransfers, incoming)
        }
    }.filter { it.isNotEmpty() }


    suspend fun getAllTransaction(incoming: Boolean?, fromHash: String?, limit: Int?): List<FullTransaction> =
        storage.getTransactions(incoming, fromHash, limit)

    suspend fun getSolTransaction(incoming: Boolean?, fromHash: String?, limit: Int?): List<FullTransaction> =
        storage.getSolTransactions(incoming, fromHash, limit)

    suspend fun getSplTransaction(mintAddress: String, incoming: Boolean?, fromHash: String?, limit: Int?): List<FullTransaction> =
        storage.getSplTransactions(mintAddress, incoming, fromHash, limit)

    suspend fun handle(syncedTransactions: List<FullTransaction>, syncedTokenAccounts: List<TokenAccount>) {
        android.util.Log.d(TAG, "[Manager] handle() called with ${syncedTransactions.size} transactions, ${syncedTokenAccounts.size} token accounts")
        val existingMintAddresses = mutableListOf<String>()

        if (syncedTransactions.isNotEmpty()) {
            android.util.Log.d(TAG, "[Manager] Processing ${syncedTransactions.size} synced transactions...")
            val existingTransactionsMap = storage.getFullTransactions(syncedTransactions.map { it.transaction.hash }).groupBy { it.transaction.hash }
            android.util.Log.d(TAG, "[Manager] Found ${existingTransactionsMap.size} existing transactions in storage")
            
            val transactions = syncedTransactions.map { syncedTx ->
                val existingTx = existingTransactionsMap[syncedTx.transaction.hash]?.firstOrNull()

                if (existingTx == null) syncedTx
                else {
                    val syncedTxHeader = syncedTx.transaction
                    val existingTxHeader = existingTx.transaction
                    
                    android.util.Log.d(TAG, "[Manager] Merging tx ${syncedTx.transaction.hash}: pending ${existingTxHeader.pending} -> ${syncedTxHeader.pending}")

                    FullTransaction(
                        transaction = Transaction(
                            hash = syncedTxHeader.hash,
                            timestamp = syncedTxHeader.timestamp,
                            fee = syncedTxHeader.fee,
                            from = syncedTxHeader.from ?: existingTxHeader.from,
                            to = syncedTxHeader.to ?: existingTxHeader.to,
                            amount = syncedTxHeader.amount ?: existingTxHeader.amount,
                            error = syncedTxHeader.error,
                            pending = syncedTxHeader.pending && existingTxHeader.pending,
                            ),
                        tokenTransfers = syncedTx.tokenTransfers.ifEmpty {
                            for (tokenTransfer in existingTx.tokenTransfers) {
                                existingMintAddresses.add(tokenTransfer.mintAccount.address)
                            }

                            existingTx.tokenTransfers
                        }
                    )
                }
            }

            android.util.Log.d(TAG, "[Manager] Adding ${transactions.size} transactions to storage...")
            storage.addTransactions(transactions)
            android.util.Log.d(TAG, "[Manager] Emitting ${transactions.size} transactions to flow")
            _transactionsFlow.tryEmit(transactions)
        }

        if (syncedTokenAccounts.isNotEmpty() || existingMintAddresses.isNotEmpty()) {
            android.util.Log.d(TAG, "[Manager] Adding token accounts: ${syncedTokenAccounts.size} new, ${existingMintAddresses.size} existing")
            tokenAccountManager.addAccount(syncedTokenAccounts.toSet().toList(), existingMintAddresses.toSet().toList())
        }
        
        android.util.Log.d(TAG, "[Manager] handle() completed")
    }

    fun notifyTransactionsUpdate(transactions: List<FullTransaction>) {
        android.util.Log.d(TAG, "[Manager] notifyTransactionsUpdate() called with ${transactions.size} transactions")
        transactions.forEach { tx ->
            android.util.Log.d(TAG, "[Manager] Notifying update for tx ${tx.transaction.hash}: pending=${tx.transaction.pending}, error=${tx.transaction.error}")
        }
        _transactionsFlow.tryEmit(transactions)
    }

    private fun hasSolTransfer(fullTransaction: FullTransaction, incoming: Boolean?): Boolean {
        val amount = fullTransaction.transaction.amount ?: return false
        val incoming = incoming ?: return true

        return amount > BigDecimal.ZERO &&
                ((incoming && fullTransaction.transaction.to == addressString) || (!incoming && fullTransaction.transaction.from == addressString))
    }

    private fun hasSplTransfer(mintAddress: String, tokenTransfers: List<FullTokenTransfer>, incoming: Boolean?): Boolean =
        tokenTransfers.any { fullTokenTransfer ->
            if (fullTokenTransfer.mintAccount.address != mintAddress) return false
            val incoming = incoming ?: return@any true

            fullTokenTransfer.tokenTransfer.incoming == incoming
        }

    suspend fun sendSol(toAddress: Address, amount: Long, signerAccount: Account): FullTransaction {
        val connection = Connection(rpcSource.url.toString())
        val blockHash = connection.getLatestBlockhashExtended(Commitment.FINALIZED)
        val (transactionHash, base64Encoded) = rpcAction.sendSOL(
            account = signerAccount,
            destination = toAddress.publicKey,
            amount = amount,
            instructions = priorityFeeInstructions(),
            recentBlockHash = blockHash.blockhash
        ).await()

        val fullTransaction = FullTransaction(
            Transaction(
                hash = transactionHash,
                timestamp = Instant.now().epochSecond,
                fee = SolanaKit.fee,
                from = addressString,
                to = toAddress.publicKey.toBase58(),
                amount = amount.toBigDecimal(),
                pending = true,
                blockHash = blockHash.blockhash,
                lastValidBlockHeight = blockHash.lastValidBlockHeight,
                base64Encoded = base64Encoded
            ),
            listOf()
        )

        storage.addTransactions(listOf(fullTransaction))
        _transactionsFlow.tryEmit(listOf(fullTransaction))

        return fullTransaction
    }

    private fun priorityFeeInstructions(): List<TransactionInstruction> {
        val computeUnitLimit = ComputeBudgetProgram.setComputeUnitLimit(units = 300_000)
        val computeUnitPrice = ComputeBudgetProgram.setComputeUnitPrice(microLamports = 500_000)
        return listOf(computeUnitLimit, computeUnitPrice)
    }

    suspend fun sendSpl(mintAddress: Address, toAddress: Address, amount: Long, signerAccount: Account): FullTransaction {
        val mintAddressString = mintAddress.publicKey.toBase58()
        val fullTokenAccount = tokenAccountManager.getFullTokenAccountByMintAddress(mintAddressString)
            ?: throw Exception("TokenAccount not found for $mintAddressString")
        val tokenAccount = fullTokenAccount.tokenAccount
        val mintAccount = fullTokenAccount.mintAccount

        val connection = Connection(rpcSource.url.toString())
        val blockHash = connection.getLatestBlockhashExtended(Commitment.FINALIZED)

        val (transactionHash, base64Trx) = rpcAction.sendSPLTokens(
            mintAddress = mintAddress.publicKey,
            fromPublicKey = PublicKey(tokenAccount.address),
            destinationAddress = toAddress.publicKey,
            amount = amount,
            account = signerAccount,
            allowUnfundedRecipient = true,
            instructions = priorityFeeInstructions(),
            recentBlockHash = blockHash.blockhash
        ).await()

        android.util.Log.d("SOLANA_TX", "[SendSPL] Sent SPL token: mint=$mintAddressString, rawAmount=$amount, uiAmount=${amount.toBigDecimal().movePointLeft(mintAccount.decimals)}, decimals=${mintAccount.decimals}")

        val fullTransaction = FullTransaction(
            Transaction(
                hash = transactionHash,
                timestamp = Instant.now().epochSecond,
                fee = SolanaKit.fee,
                pending = true,
                blockHash = blockHash.blockhash,
                lastValidBlockHeight = blockHash.lastValidBlockHeight,
                base64Encoded = base64Trx
            ),
            listOf(
                FullTokenTransfer(
                    TokenTransfer(transactionHash, mintAddressString, false, amount.toBigDecimal().movePointLeft(mintAccount.decimals)),
                    mintAccount
                )
            )
        )

        storage.addTransactions(listOf(fullTransaction))
        val storedAmount = fullTransaction.tokenTransfers.firstOrNull()?.tokenTransfer?.amount
        android.util.Log.d("SOLANA_TX", "[SendSPL] Stored in DB: tokenTransfer.amount=$storedAmount (should be UI unit)")
        _transactionsFlow.tryEmit(listOf(fullTransaction))

        return fullTransaction
    }

}
