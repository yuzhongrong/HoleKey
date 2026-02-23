package io.horizontalsystems.solanakit.transactions

import com.solana.api.Api
import com.solana.rxsolana.api.getBlockHeight
import io.horizontalsystems.solanakit.database.transaction.TransactionStorage
import io.horizontalsystems.solanakit.models.RpcSource
import io.horizontalsystems.solanakit.models.Transaction as SolanaTransaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.rx2.await
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.util.logging.Logger

class PendingTransactionSyncer(
    private val rpcClient: Api,
    private val storage: TransactionStorage,
    private val transactionManager: TransactionManager,
    private val rpcSource: RpcSource
) {
    private val logger = Logger.getLogger("PendingTransactionSyncer")
    
    companion object {
        private const val TAG = "SOLANA_SYNC"  // 统一标签：与 TransactionSyncer 保持一致
    }

    suspend fun sync() {
        android.util.Log.d(TAG, "[Pending] ========== Starting pending tx sync ==========")
        val updatedTransactions = mutableListOf<SolanaTransaction>()

        val pendingTransactions = storage.pendingTransactions()
        android.util.Log.d(TAG, "[Pending] Found ${pendingTransactions.size} pending transactions")
        
        if (pendingTransactions.isEmpty()) {
            android.util.Log.d(TAG, "[Pending] No pending transactions, skipping")
            return
        }

        val currentBlockHeight = try {
            android.util.Log.d(TAG, "[Pending] Fetching current block height...")
            val height = rpcClient.getBlockHeight().await()
            android.util.Log.d(TAG, "[Pending] Current block height: $height")
            height
        } catch (error: Throwable) {
            android.util.Log.e(TAG, "[Pending] Failed to get block height: ${error.message}", error)
            return
        }

        for (pendingTx: SolanaTransaction in pendingTransactions) {
            try {
                android.util.Log.d(TAG, "[Pending] ----------------------------------------")
                android.util.Log.d(TAG, "[Pending] Checking tx: ${pendingTx.hash}")
                android.util.Log.d(TAG, "[Pending] Retry count: ${pendingTx.retryCount}, Last valid height: ${pendingTx.lastValidBlockHeight}")
                logger.info("Checking pending tx: ${pendingTx.hash}")
                
                android.util.Log.d(TAG, "[Pending] Querying RPC (${rpcSource.url}) for transaction (5s timeout)...")
                val txResult = withTimeout(5000) {
                    getTransactionStatus(pendingTx.hash)
                }
                android.util.Log.d(TAG, "[Pending] RPC query completed for ${pendingTx.hash}")

                when (txResult) {
                    is TransactionResult.Confirmed -> {
                        val status = if (txResult.error == null) "SUCCESS" else "FAILED: ${txResult.error}"
                        android.util.Log.d(TAG, "[Pending] Tx ${pendingTx.hash} status: $status")
                        logger.info("Tx ${pendingTx.hash} confirmed: $status")
                        updatedTransactions.add(
                            pendingTx.copy(pending = false, error = txResult.error)
                        )
                    }
                    is TransactionResult.NotFound -> {
                        android.util.Log.d(TAG, "[Pending] Tx ${pendingTx.hash} not found on chain")
                        // Transaction not found, check if expired
                        if (currentBlockHeight > pendingTx.lastValidBlockHeight) {
                            android.util.Log.w(TAG, "[Pending] Tx expired and not found, marking as failed")
                            updatedTransactions.add(
                                pendingTx.copy(pending = false, error = "Transaction expired")
                            )
                        }
                    }
                    is TransactionResult.Error -> {
                        throw Exception(txResult.message)
                    }
                }

            } catch (error: Throwable) {
                android.util.Log.w(TAG, "[Pending] Exception for tx ${pendingTx.hash}: ${error.message}")
                if (currentBlockHeight <= pendingTx.lastValidBlockHeight) {
                    android.util.Log.d(TAG, "[Pending] Tx still valid (current: $currentBlockHeight <= last valid: ${pendingTx.lastValidBlockHeight}), retrying...")
                    sendTransaction(pendingTx.base64Encoded)

                    updatedTransactions.add(
                        pendingTx.copy(retryCount = pendingTx.retryCount + 1)
                    )
                } else {
                    android.util.Log.w(TAG, "[Pending] Tx expired (current: $currentBlockHeight > last valid: ${pendingTx.lastValidBlockHeight})")
                }

                logger.info("getConfirmedTx exception ${error.message ?: error.javaClass.simpleName}")
            }
        }

        android.util.Log.d(TAG, "[Pending] Updating ${updatedTransactions.size} transactions in storage")
        storage.updateTransactions(updatedTransactions)
        transactionManager.notifyTransactionsUpdate(storage.getFullTransactions(updatedTransactions.map { it.hash }))
        android.util.Log.d(TAG, "[Pending] ========== Pending tx sync completed ==========")
    }

    /**
     * Query transaction status using the new getTransaction RPC method
     * (replaces deprecated getConfirmedTransaction)
     * Uses rpcSource.url which is the user-selected RPC endpoint
     */
    private suspend fun getTransactionStatus(signature: String): TransactionResult = withContext(Dispatchers.IO) {
        var connection: HttpURLConnection? = null
        try {
            val rpcUrl = rpcSource.url.toString()
            android.util.Log.d(TAG, "[Pending] Calling getTransaction on: $rpcUrl")
            
            connection = URL(rpcUrl).openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.connectTimeout = 5000
            connection.readTimeout = 5000
            connection.doOutput = true

            val body = """{"jsonrpc":"2.0","id":${System.currentTimeMillis()},"method":"getTransaction","params":["$signature",{"encoding":"json","maxSupportedTransactionVersion":0}]}"""
            
            connection.outputStream.use { it.write(body.toByteArray()) }

            val responseCode = connection.responseCode
            val responseBody = if (responseCode == HttpURLConnection.HTTP_OK) {
                connection.inputStream.use { BufferedReader(InputStreamReader(it)).readText() }
            } else {
                connection.errorStream?.use { BufferedReader(InputStreamReader(it)).readText() } ?: "Unknown error"
            }

            android.util.Log.d(TAG, "[Pending] getTransaction response code: $responseCode")

            val json = JSONObject(responseBody)
            
            // Check for RPC error
            if (json.has("error")) {
                val error = json.getJSONObject("error")
                return@withContext TransactionResult.Error(error.optString("message", "RPC error"))
            }

            // Check result
            if (json.isNull("result")) {
                return@withContext TransactionResult.NotFound
            }

            val result = json.getJSONObject("result")
            val meta = result.optJSONObject("meta")
            val err = meta?.opt("err")
            
            val errorString = when {
                err == null || err == JSONObject.NULL -> null
                err is JSONObject -> err.toString()
                else -> err.toString()
            }

            TransactionResult.Confirmed(errorString)
        } catch (e: Exception) {
            android.util.Log.e(TAG, "[Pending] getTransaction failed: ${e.message}", e)
            TransactionResult.Error(e.message ?: "Unknown error")
        } finally {
            connection?.disconnect()
        }
    }

    private fun sendTransaction(encodedTransaction: String) {
        try {
            android.util.Log.d(TAG, "[Pending] Resending transaction via ${rpcSource.url}...")
            val connection = URL(rpcSource.url.toString()).openConnection() as HttpURLConnection
            connection.requestMethod = "POST"
            connection.setRequestProperty("Content-Type", "application/json")
            connection.doOutput = true
            connection.outputStream.use {

                val body = "{" +
                        "\"method\": \"sendTransaction\", " +
                        "\"jsonrpc\": \"2.0\", " +
                        "\"id\": ${System.currentTimeMillis()}, " +
                        "\"params\": [" +
                        "\"$encodedTransaction\", " +
                        "{" +
                        "\"encoding\": \"base64\"," +
                        "\"skipPreflight\": false," +
                        "\"preflightCommitment\": \"confirmed\"," +
                        "\"maxRetries\": 0" +
                        "}" +
                        "]" +
                        "}"

                it.write(body.toByteArray())
            }
            val responseBody = connection.inputStream.use {
                BufferedReader(InputStreamReader(it)).use { reader ->
                    reader.readText()
                }
            }
            android.util.Log.d(TAG, "[Pending] Resend response: $responseBody")
            connection.disconnect()
        } catch (e: Throwable) {
            android.util.Log.e(TAG, "[Pending] Failed to resend transaction: ${e.message}", e)
        }
    }

}

/**
 * Sealed class representing the result of a transaction query
 */
sealed class TransactionResult {
    /** Transaction found and confirmed (success or failed) */
    data class Confirmed(val error: String?) : TransactionResult()
    /** Transaction not found on chain */
    object NotFound : TransactionResult()
    /** RPC call failed */
    data class Error(val message: String) : TransactionResult()
}
