package io.horizontalsystems.bankwallet.core.adapters

import io.horizontalsystems.bankwallet.core.ICoinManager
import io.horizontalsystems.bankwallet.core.managers.SolanaKitWrapper
import io.horizontalsystems.bankwallet.entities.TransactionValue
import io.horizontalsystems.bankwallet.entities.nft.NftUid
import io.horizontalsystems.bankwallet.entities.transactionrecords.solana.SolanaIncomingTransactionRecord
import io.horizontalsystems.bankwallet.entities.transactionrecords.solana.SolanaOutgoingTransactionRecord
import io.horizontalsystems.bankwallet.entities.transactionrecords.solana.SolanaTransactionRecord
import io.horizontalsystems.bankwallet.entities.transactionrecords.solana.SolanaUnknownTransactionRecord
import io.horizontalsystems.bankwallet.modules.transactions.TransactionSource
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.marketkit.models.Token
import io.horizontalsystems.marketkit.models.TokenQuery
import io.horizontalsystems.marketkit.models.TokenType
import io.horizontalsystems.solanakit.models.FullTransaction
import java.math.BigDecimal

class SolanaTransactionConverter(
        private val coinManager: ICoinManager,
        private val source: TransactionSource,
        private val baseToken: Token,
        solanaKitWrapper: SolanaKitWrapper
) {
    private val userAddress = solanaKitWrapper.solanaKit.receiveAddress

    companion object {
        private const val TAG = "SOLANA_SYNC"  // 统一标签：与 SolanaKit 交易同步保持一致
    }

    fun transactionRecord(fullTransaction: FullTransaction): SolanaTransactionRecord? {
        val transaction = fullTransaction.transaction
        val incomingTransfers = mutableListOf<SolanaTransactionRecord.Transfer>()
        val outgoingTransfers = mutableListOf<SolanaTransactionRecord.Transfer>()

        android.util.Log.d(TAG, "=== Converting transaction: ${transaction.hash} ===")
        android.util.Log.d(TAG, "  timestamp: ${transaction.timestamp}, pending: ${transaction.pending}, error: ${transaction.error}")
        android.util.Log.d(TAG, "  SOL amount: ${transaction.amount}, from: ${transaction.from}, to: ${transaction.to}")
        android.util.Log.d(TAG, "  tokenTransfers count: ${fullTransaction.tokenTransfers.size}")

        transaction.amount?.let {
            // 兼容性处理：数据库中旧数据可能是 lamports（未转换），新数据是 SOL（已转换）
            // 判断逻辑：如果数值 > 1000，很可能是 lamports（1 SOL = 10^9 lamports）
            val solAmount = if (it.abs() > BigDecimal(1000)) {
                // 可能是 lamports，转换为 SOL
                val converted = it.movePointLeft(9)
                android.util.Log.d(TAG, "  Large SOL amount detected ($it), converting to SOL: $converted")
                converted
            } else {
                // 已经是 SOL 单位
                it
            }
            
            // Swap 识别：如果同时有 SPL Token 转账，SOL 的变化方向应该与主要 Token 流向相反
            // 例如：卖出 TRUMP 换 SOL → Token outgoing + SOL incoming
            val hasSplTransfers = fullTransaction.tokenTransfers.isNotEmpty()
            val hasTokenOutgoing = fullTransaction.tokenTransfers.any { !it.tokenTransfer.incoming }
            val hasTokenIncoming = fullTransaction.tokenTransfers.any { it.tokenTransfer.incoming }
            
            // 判定逻辑：
            // 1. from == to == userAddress 且有 SPL 转账：swap 场景
            //    - 如果有 Token 转出 → SOL 应该是转入（买入 SOL）
            //    - 如果有 Token 转入 → SOL 应该是转出（卖出 SOL）
            // 2. from == userAddress, to != userAddress：真正的转出
            // 3. to == userAddress, from != userAddress：真正的转入
            
            if (transaction.from == userAddress && transaction.to == userAddress) {
                // 自己转给自己（swap 场景或纯手续费）
                if (hasSplTransfers) {
                    // Swap：根据 Token 流向判断 SOL 的角色
                    when {
                        hasTokenOutgoing && !hasTokenIncoming -> {
                            // Token 转出 → 买入 SOL（SOL incoming）
                            val transactionValue = TransactionValue.CoinValue(baseToken, solAmount)
                            incomingTransfers.add(SolanaTransactionRecord.Transfer(transaction.from, transactionValue))
                            android.util.Log.d(TAG, "  Added SOL incoming transfer (swap result): $solAmount")
                        }
                        hasTokenIncoming && !hasTokenOutgoing -> {
                            // Token 转入 → 卖出 SOL（SOL outgoing）
                            val transactionValue = TransactionValue.CoinValue(baseToken, solAmount.multiply(BigDecimal.valueOf(-1)))
                            outgoingTransfers.add(SolanaTransactionRecord.Transfer(transaction.to, transactionValue))
                            android.util.Log.d(TAG, "  Added SOL outgoing transfer (swap cost): $solAmount")
                        }
                        else -> {
                            // 双向 swap 或复杂交易，忽略 SOL 部分（可能只是手续费）
                            android.util.Log.d(TAG, "  Complex swap with bidirectional tokens, treating SOL as fee (skipping)")
                        }
                    }
                } else {
                    android.util.Log.d(TAG, "  SOL self-transfer without SPL, skipping")
                }
            } else if (transaction.from == userAddress) {
                // 真正的转出
                val transactionValue = TransactionValue.CoinValue(baseToken, solAmount.multiply(BigDecimal.valueOf(-1)))
                outgoingTransfers.add(SolanaTransactionRecord.Transfer(transaction.to, transactionValue))
                android.util.Log.d(TAG, "  Added SOL outgoing transfer: $solAmount")
            } else if (transaction.to == userAddress) {
                // 真正的转入
                val transactionValue = TransactionValue.CoinValue(baseToken, solAmount)
                incomingTransfers.add(SolanaTransactionRecord.Transfer(transaction.from, transactionValue))
                android.util.Log.d(TAG, "  Added SOL incoming transfer: $solAmount")
            } else {
                android.util.Log.d(TAG, "  SOL transfer not related to user address")
            }
        }

        for ((index, fullTokenTransfer) in fullTransaction.tokenTransfers.withIndex()) {
            val tokenTransfer = fullTokenTransfer.tokenTransfer
            val mintAccount = fullTokenTransfer.mintAccount
            android.util.Log.d(TAG, "  TokenTransfer[$index]: mint=${tokenTransfer.mintAddress}, incoming=${tokenTransfer.incoming}")
            android.util.Log.d(TAG, "    [AMOUNT_DB] amount=${tokenTransfer.amount.toPlainString()}, scale=${tokenTransfer.amount.scale()}, stripZeros=${tokenTransfer.amount.stripTrailingZeros().toPlainString()}")
            
            // 关键修复：检测并转换可能存储错误的 raw unit amount
            // 如果 amount > 10000 且 decimals > 0，可能是存储时的 raw unit 格式
            // 需要执行 movePointLeft(decimals) 转换为正确的 UI unit
            val dbAmount = tokenTransfer.amount
            val correctedAmount = if (dbAmount.abs() > BigDecimal(10000) && mintAccount.decimals > 0 && dbAmount.scale() == 0) {
                android.util.Log.w(TAG, "    [AUTOCORRECT] Detected raw unit format! Converting $dbAmount by movePointLeft(${mintAccount.decimals})")
                dbAmount.movePointLeft(mintAccount.decimals).stripTrailingZeros()
            } else {
                dbAmount
            }
            android.util.Log.d(TAG, "    amount (should be UI unit): ${correctedAmount.toPlainString()} decimals=${mintAccount.decimals}")
            android.util.Log.d(TAG, "    MintAccount: name=${mintAccount.name}, symbol=${mintAccount.symbol}, decimals=${mintAccount.decimals}, isNft=${mintAccount.isNft}")
            
            val query = TokenQuery(BlockchainType.Solana, TokenType.Spl(tokenTransfer.mintAddress))
            val token = coinManager.getToken(query)
            android.util.Log.d(TAG, "    coinManager.getToken result: ${token?.coin?.code ?: "NULL"}")

            val transactionValue = when {
                token != null -> {
                    // correctedAmount 已经是 UI 单位的 BigDecimal（经过自动修正）
                    // 不需要再次调用 movePointLeft，否则会导致双重小数点移位
                    // 对于 outgoing 交易，需要添加负号
                    val amount = if (tokenTransfer.incoming) {
                        correctedAmount
                    } else {
                        correctedAmount.multiply(BigDecimal.valueOf(-1))
                    }
                    android.util.Log.d(TAG, "    [CoinValue] token=${token.coin.code}, tokenDecimals=${token.decimals}, displayAmount=$amount")
                    TransactionValue.CoinValue(token, amount)
                }
                mintAccount.isNft -> {
                    android.util.Log.d(TAG, "    -> Using NftValue")
                    // NFT 的 amount 通常是 1，方向由 incoming 决定
                    val amount = if (tokenTransfer.incoming) {
                        correctedAmount
                    } else {
                        correctedAmount.multiply(BigDecimal.valueOf(-1))
                    }
                    TransactionValue.NftValue(
                        NftUid.Solana(mintAccount.address),
                        amount,
                        mintAccount.name,
                        mintAccount.symbol
                    )
                }
                else -> {
                    // Use mintAccount info to create TokenValue for unknown SPL tokens
                    // This ensures swap transactions display token name/symbol even for non-enabled tokens
                    // correctedAmount 已经是 UI 单位，不需要再次 movePointLeft
                    // 对于 outgoing 交易，需要添加负号
                    val decimals = mintAccount.decimals
                    val amount = if (tokenTransfer.incoming) {
                        correctedAmount
                    } else {
                        correctedAmount.multiply(BigDecimal.valueOf(-1))
                    }
                    android.util.Log.d(TAG, "    [TokenValue] name=${mintAccount.name}, symbol=${mintAccount.symbol}, decimals=$decimals, displayAmount=$amount")
                    TransactionValue.TokenValue(
                        tokenName = mintAccount.name ?: mintAccount.symbol ?: mintAccount.address.take(8),
                        tokenCode = mintAccount.symbol ?: "SPL",
                        tokenDecimals = decimals,
                        value = amount
                    )
                }
            }

            if (tokenTransfer.incoming) {
                incomingTransfers.add(SolanaTransactionRecord.Transfer(null, transactionValue))
                android.util.Log.d(TAG, "    Added to incomingTransfers")
            } else {
                outgoingTransfers.add(SolanaTransactionRecord.Transfer(null, transactionValue))
                android.util.Log.d(TAG, "    Added to outgoingTransfers")
            }
        }

        android.util.Log.d(TAG, "  Final: incomingTransfers=${incomingTransfers.size}, outgoingTransfers=${outgoingTransfers.size}")

        // Swap 交易优化：只显示最主要的输入和输出，隐藏中间路由和费用抵扣
        // 策略：
        // 1. 对于 incoming，选择金额最大的（用户真正收到的代币）
        // 2. 对于 outgoing，选择金额最大的（用户真正支付的代币）
        // 3. 过滤掉极小金额（< 0.000001）的手续费抵扣
        
        fun getTransferAmount(value: TransactionValue): BigDecimal {
            return when (value) {
                is TransactionValue.CoinValue -> value.value.abs()
                is TransactionValue.TokenValue -> value.value.abs()
                else -> BigDecimal.ZERO
            }
        }
        
        val significantThreshold = BigDecimal("0.000001")
        
        // 过滤极小金额，然后按金额排序，取最大的
        val primaryIncoming = incomingTransfers
            .filter { getTransferAmount(it.value) >= significantThreshold }
            .maxByOrNull { getTransferAmount(it.value) }
            ?.let { listOf(it) } ?: emptyList()
        
        val primaryOutgoing = outgoingTransfers
            .filter { getTransferAmount(it.value) >= significantThreshold }
            .maxByOrNull { getTransferAmount(it.value) }
            ?.let { listOf(it) } ?: emptyList()
        
        android.util.Log.d(TAG, "  Primary transfers: incoming=${primaryIncoming.size} (${primaryIncoming.firstOrNull()?.let { getTransferAmount(it.value) }}), outgoing=${primaryOutgoing.size} (${primaryOutgoing.firstOrNull()?.let { getTransferAmount(it.value) }})")

        // 如果没有任何主要的收款或付款，则认为该交易当前无法解析为对用户有意义的资产变动
        if (primaryIncoming.isEmpty() && primaryOutgoing.isEmpty()) {
            android.util.Log.d(TAG, "  No primary transfers detected, skip UI record for ${transaction.hash}")
            android.util.Log.d(TAG, "=== End converting ${transaction.hash} (hidden) ===")
            return null
        }

        val result = when {
            (primaryIncoming.size == 1 && primaryOutgoing.isEmpty()) -> {
                val transfer = primaryIncoming.first()
                android.util.Log.d(TAG, "  Result: SolanaIncomingTransactionRecord")
                SolanaIncomingTransactionRecord(transaction, baseToken, source, transfer.address, transfer.value)
            }

            (primaryIncoming.isEmpty() && primaryOutgoing.size == 1) -> {
                val transfer = primaryOutgoing.first()
                android.util.Log.d(TAG, "  Result: SolanaOutgoingTransactionRecord")
                SolanaOutgoingTransactionRecord(transaction, baseToken, source, transfer.address, transfer.value, transfer.address == userAddress)
            }

            else -> {
                android.util.Log.d(TAG, "  Result: SolanaUnknownTransactionRecord (swap or complex tx)")
                // 传递主要的输入/输出，隐藏中间路由细节
                SolanaUnknownTransactionRecord(transaction, baseToken, source, primaryIncoming, primaryOutgoing)
            }
        }
        
        android.util.Log.d(TAG, "=== End converting ${transaction.hash} ===")
        return result
    }

}
