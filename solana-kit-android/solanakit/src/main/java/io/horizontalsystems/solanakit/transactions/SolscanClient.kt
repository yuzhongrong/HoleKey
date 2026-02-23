package io.horizontalsystems.solanakit.transactions

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.ResponseBody
import okhttp3.logging.HttpLoggingInterceptor
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine


class SolscanClient(
    auth: String,
    debug: Boolean
) {
    val solSyncSourceName = "solscan.io/solTransfers"
    val splSyncSourceName = "solscan.io/splTransfers"
    private val url = "https://public-api.solscan.io"

    private val httpClient = httpClient(auth, debug)

    suspend fun solTransfers(account: String, lastSolTransferHash: String?): List<SolscanTransaction> {
        val transactionsLimit = if (lastSolTransferHash != null) 5 else maxTransactionsLimit
        val solscanTxs = mutableListOf<SolscanTransaction>()
        var solscanTxsChunk: List<SolscanTransaction>

        var page = 0
        do {
            solscanTxsChunk = solTransfersChunk(account, transactionsLimit, page)

            val index = lastSolTransferHash?.let { solscanTxsChunk.indexOfFirst { it.hash == lastSolTransferHash } }
            if (lastSolTransferHash != null && index != null && index >= 0) {
                solscanTxs.addAll(solscanTxsChunk.subList(0, index))
                break
            } else {
                solscanTxs.addAll(solscanTxsChunk)
            }
            page += 1
        } while (solscanTxsChunk.size == transactionsLimit && page < maxPagesSynced)

        return solscanTxs
    }

    suspend fun splTransfers(account: String, lastSplTransferHash: String?): List<SolscanTransaction> {
        val transactionsLimit = if (lastSplTransferHash != null) 5 else maxTransactionsLimit
        val solscanTxs = mutableListOf<SolscanTransaction>()
        var solscanTxsChunk: List<SolscanTransaction>

        var page = 0
        do {
            solscanTxsChunk = splTransfersChunk(account, transactionsLimit, page)

            val index = lastSplTransferHash?.let { solscanTxsChunk.indexOfFirst { it.hash == lastSplTransferHash } }
            if (lastSplTransferHash != null && index != null && index >= 0) {
                solscanTxs.addAll(solscanTxsChunk.subList(0, index))
                break
            } else {
                solscanTxs.addAll(solscanTxsChunk)
            }
            page += 1
        } while (solscanTxsChunk.size == transactionsLimit && page < maxPagesSynced)

        return solscanTxs
    }

    private suspend fun solTransfersChunk(account: String, limit: Int, page: Int): List<SolscanTransaction> {
        val path = "/account/solTransfers?account=$account&limit=$limit&offset=${limit * page}"
        val request: Request = Request.Builder().url(url + path).build()

        android.util.Log.d(TAG, "[SolscanClient] Fetching SOL transfers: page=$page, limit=$limit, account=$account")

        return suspendCoroutine { continuation ->
            try {
                val response = httpClient.newCall(request).execute()
                val responseCode = response.code
                val responseBody = response.body
                val responseString = responseBody?.string() ?: ""
                android.util.Log.d(TAG, "[SolscanClient] SOL response code: $responseCode")
                android.util.Log.d(TAG, "[SolscanClient] SOL response body: $responseString")
                
                // 检查空响应
                if (responseString.isBlank()) {
                    android.util.Log.w(TAG, "[SolscanClient] ⚠️ Empty response from Solscan API")
                    continuation.resumeWithException(RuntimeException("Solscan returned empty response, code: $responseCode"))
                    return@suspendCoroutine
                }
                
                // 检查 HTTP 错误码
                if (responseCode !in 200..299) {
                    android.util.Log.w(TAG, "[SolscanClient] ⚠️ HTTP error $responseCode, response: $responseString")
                    continuation.resumeWithException(RuntimeException("Solscan HTTP error: $responseCode - $responseString"))
                    return@suspendCoroutine
                }
                
                val resultObject = JSONObject(responseString)
                val txObjects: JSONArray = resultObject.getJSONArray("data")
                android.util.Log.d(TAG, "[SolscanClient] SOL transfers count: ${txObjects.length()}")

                val transactions = mutableListOf<SolscanTransaction>()
                for (i in 0 until txObjects.length()) {
                    val txObject: JSONObject = txObjects.getJSONObject(i)
                    val txHash = txObject.getString("txHash")
                    val src = txObject.getString("src")
                    val dst = txObject.getString("dst")
                    val lamport = txObject.getLong("lamport")
                    
                    android.util.Log.d(TAG, "[SolscanClient] SOL tx: hash=$txHash, src=$src, dst=$dst, lamport=$lamport")
                    
                    transactions.add(
                        SolscanTransaction(
                            hash = txHash,
                            blockTime = txObject.getLong("blockTime"),
                            fee = txObject.getString("fee"),
                            solTransferSource = src,
                            solTransferDestination = dst,
                            solAmount = lamport
                        )
                    )
                }

                android.util.Log.d(TAG, "[SolscanClient] Parsed ${transactions.size} SOL transactions")
                continuation.resume(transactions)
            } catch (e: IOException) {
                android.util.Log.e(TAG, "[SolscanClient] SOL transfer fetch error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            } catch (e: org.json.JSONException) {
                android.util.Log.e(TAG, "[SolscanClient] SOL JSON parsing error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            } catch (e: Exception) {
                android.util.Log.e(TAG, "[SolscanClient] SOL unexpected error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            }
        }
    }

    private suspend fun splTransfersChunk(account: String, limit: Int, page: Int): List<SolscanTransaction> {
        val path = "/account/splTransfers?account=$account&limit=$limit&offset=${limit * page}"
        val request: Request = Request.Builder().url(url + path).build()

        android.util.Log.d(TAG, "[SolscanClient] Fetching SPL transfers: page=$page, limit=$limit")

        return suspendCoroutine { continuation ->
            try {
                val response = httpClient.newCall(request).execute()
                val responseCode = response.code
                val responseBody = response.body
                val responseString = responseBody?.string() ?: ""
                android.util.Log.d(TAG, "[SolscanClient] SPL response code: $responseCode")
                android.util.Log.d(TAG, "[SolscanClient] SPL response body: $responseString")
                
                // 检查空响应
                if (responseString.isBlank()) {
                    android.util.Log.w(TAG, "[SolscanClient] ⚠️ Empty response from Solscan API")
                    continuation.resumeWithException(RuntimeException("Solscan returned empty response, code: $responseCode"))
                    return@suspendCoroutine
                }
                
                // 检查 HTTP 错误码
                if (responseCode !in 200..299) {
                    android.util.Log.w(TAG, "[SolscanClient] ⚠️ HTTP error $responseCode, response: $responseString")
                    continuation.resumeWithException(RuntimeException("Solscan HTTP error: $responseCode - $responseString"))
                    return@suspendCoroutine
                }
                
                val resultObject = JSONObject(responseString)
                val txObjects: JSONArray = resultObject.getJSONArray("data")
                android.util.Log.d(TAG, "[SolscanClient] SPL transfers count: ${txObjects.length()}")

                val transactions = mutableListOf<SolscanTransaction>()
                for (i in 0 until txObjects.length()) {
                    val txObject: JSONObject = txObjects.getJSONObject(i)
                    val signatureArray: JSONArray = txObject.getJSONArray("signature")
                    val signature = signatureArray.getString(0)
                    val tokenAddress = txObject.getString("tokenAddress")
                    val changeAmount = txObject.getString("changeAmount")
                    
                    android.util.Log.d(TAG, "[SolscanClient] SPL tx: hash=$signature, token=$tokenAddress, change=$changeAmount")

                    transactions.add(
                        SolscanTransaction(
                            hash = signature,
                            blockTime = txObject.getLong("blockTime"),
                            fee = txObject.getString("fee"),
                            tokenAccountAddress = txObject.getString("address"),
                            mintAccountAddress = tokenAddress,
                            splBalanceChange = changeAmount
                        )
                    )
                }

                android.util.Log.d(TAG, "[SolscanClient] Parsed ${transactions.size} SPL transactions")
                continuation.resume(transactions)
            } catch (e: IOException) {
                android.util.Log.e(TAG, "[SolscanClient] SPL transfer fetch error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            } catch (e: org.json.JSONException) {
                android.util.Log.e(TAG, "[SolscanClient] SPL JSON parsing error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            } catch (e: Exception) {
                android.util.Log.e(TAG, "[SolscanClient] SPL unexpected error: ${e.message}", e)
                continuation.resumeWithException(RuntimeException(e))
            }
        }
    }

    private fun httpClient(apiKey: String, debug: Boolean): OkHttpClient {
        android.util.Log.d(TAG, "[SolscanClient] httpClient init - apiKey length: ${apiKey.length}, isEmpty: ${apiKey.isEmpty()}, isBlank: ${apiKey.isBlank()}")
        android.util.Log.d(TAG, "[SolscanClient] apiKey value: '$apiKey'")
        require(apiKey.isNotBlank()) { "Api Key can not be empty" }

        val headersInterceptor = Interceptor { chain ->
            val requestBuilder = chain.request().newBuilder()
            requestBuilder.header("token", apiKey)
            chain.proceed(requestBuilder.build())
        }

        val client = OkHttpClient.Builder()
        client.addInterceptor(headersInterceptor)

        if (debug) {
            val logging = HttpLoggingInterceptor()
            logging.level = HttpLoggingInterceptor.Level.BODY
            client.addInterceptor(logging)
        }

        return client.build()
    }

//    This method uses `exportTransactions` endpoint of solscan.io API, which is not working for unknown reasons.
//
//    fun transactions(account: String, fromTime: Long?, onComplete: (Result<List<SolscanExportedTransaction>>) -> Unit) {
//        val path = "/account/exportTransactions?account=${account}&type=all&fromTime=${fromTime ?: 0}&toTime=10000000000"
//
//        val request: Request = Request.Builder().url(url + path).build()
//        httpClient.newCall(request).enqueue(object : Callback {
//            override fun onFailure(call: Call, e: IOException) {
//                onComplete(Result.failure(RuntimeException(e)))
//            }
//
//            override fun onResponse(call: Call, response: Response) {
//                response.body?.let { body ->
//                    val result = readCsv(body.byteStream())
//                    onComplete(Result.success(result))
//                } ?: run {
//                    onComplete(Result.failure(NetworkingError.invalidResponseNoData))
//                }
//
//            }
//        })
//    }
//
//    private fun readCsv(inputStream: InputStream): List<SolscanTransaction> {
//        val reader = inputStream.bufferedReader()
//        reader.readLine()
//
//        return reader.lineSequence()
//            .filter { it.isNotBlank() }
//            .map {
//                val fields = it.split(',', ignoreCase = false, limit = 16)
//                SolscanTransaction(
//                    toNotOptionalString(fields[0]),
//                    toNotOptionalString(fields[1]),
//                    toNotOptionalString(fields[2]).toLong(),
//                    toNotOptionalString(fields[4]),
//                    toOptionalString(fields[5]),
//                    toOptionalString(fields[6]),
//                    toOptionalString(fields[7]),
//                    toOptionalString(fields[8]),
//                    toOptionalString(fields[9]),
//                    toOptionalString(fields[10]),
//                    toNotOptionalString(fields[11]),
//                    toNotOptionalString(fields[12]),
//                    toOptionalString(fields[13]),
//                    toOptionalString(fields[14]),
//                    toOptionalString(fields[15])
//                )
//            }.toList()
//    }
//
//    private fun toNotOptionalString(value: String) = value.trim().removeSurrounding("\"")
//    private fun toOptionalString(value: String): String? = value.trim().removeSurrounding("\"").ifEmpty { null }

    companion object {
        private const val TAG = "SOLANA_SYNC"  // 统一标签：与 TransactionSyncer 保持一致
        const val maxTransactionsLimit = 50
        const val maxPagesSynced = 20
    }

}

data class SolscanTransaction(
    val hash: String,
    val blockTime: Long,
    val fee: String? = null,
    val tokenAccountAddress: String? = null,
    val splBalanceChange: String? = null,
    val mintAccountAddress: String? = null,
    val solTransferSource: String? = null,
    val solTransferDestination: String? = null,
    val solAmount: Long? = null
)
