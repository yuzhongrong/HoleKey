package io.horizontalsystems.bankwallet.modules.multiswap.providers

import android.util.Base64
import io.horizontalsystems.bankwallet.R
import io.horizontalsystems.bankwallet.core.HSCaution
import io.horizontalsystems.bankwallet.core.managers.APIClient
import io.horizontalsystems.bankwallet.core.App
import io.horizontalsystems.bankwallet.modules.multiswap.ISwapFinalQuote
import io.horizontalsystems.bankwallet.modules.multiswap.ISwapQuote
import io.horizontalsystems.bankwallet.modules.multiswap.SwapFinalQuoteThorChain
import io.horizontalsystems.bankwallet.modules.multiswap.SwapQuoteThorChain
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.SendTransactionData
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.SendTransactionSettings
import io.horizontalsystems.bankwallet.modules.multiswap.settings.SwapSettingRecipient
import io.horizontalsystems.bankwallet.modules.multiswap.settings.SwapSettingSlippage
import io.horizontalsystems.bankwallet.modules.multiswap.ui.DataFieldRecipient
import io.horizontalsystems.bankwallet.modules.multiswap.ui.DataFieldRecipientExtended
import io.horizontalsystems.bankwallet.modules.multiswap.ui.DataFieldSlippage
import io.horizontalsystems.bankwallet.ui.compose.TranslatableString
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.marketkit.models.Token
import io.horizontalsystems.marketkit.models.TokenType
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import java.math.BigDecimal
import java.util.concurrent.ConcurrentHashMap

object JupiterProvider : IMultiSwapProvider {
    override val id = "jupiter"
    override val title = "Jupiter"
    override val icon = R.drawable.jupiter
    override val priority = 90  // High priority for Solana

    private val TAG = "JupiterProvider"
    
    // Mutex for preventing concurrent requests that could lead to cancellation
    private val fetchFinalQuoteMutex = Mutex()
    private val fetchQuoteMutex = Mutex()
    
    // Request deduplication: key = "inputMint:outputMint:amount", value = pending result
    private val pendingFinalQuotes = ConcurrentHashMap<String, ISwapFinalQuote?>()
    private val pendingQuotes = ConcurrentHashMap<String, ISwapQuote?>()
    
    // Ultra Swap API endpoint (官方推荐)
    private const val ULTRA_SWAP_BASE_URL = "https://api.jup.ag/ultra/v1/"
    
    // 注意: 从 AppConfigProvider 读取 Jupiter Ultra API Key
    private val jupiterAPI = APIClient
        .build(
            ULTRA_SWAP_BASE_URL,
            mapOf("x-api-key" to App.appConfigProvider.jupiterUltraApiKey)
        )
        .create(JupiterAPI::class.java)

    // Wrapped SOL address (native SOL in Jupiter API)
    private const val WRAPPED_SOL = "So11111111111111111111111111111111111111112"

    override suspend fun start() {
        android.util.Log.d(TAG, "=== JupiterProvider started ===")
        android.util.Log.d(TAG, "Using Ultra Swap API: $ULTRA_SWAP_BASE_URL")
        
        try {
            android.util.Log.d(TAG, "Testing Ultra Swap API connectivity...")
            // 使用 /order 端点测试连接
            val testResponse = jupiterAPI.getOrder(
                inputMint = WRAPPED_SOL,
                outputMint = "EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v",  // USDC
                amount = "1000000000",  // 1 SOL
                taker = null,
                referralAccount = null,
                referralFee = null,
            )
            android.util.Log.d(TAG, "✅ Ultra Swap API test successful!")
            android.util.Log.d(TAG, "Response: outAmount=${testResponse.outAmount}")
        } catch (e: Exception) {
            android.util.Log.e(TAG, "❌ Ultra Swap API test FAILED!", e)
            android.util.Log.e(TAG, "Error: ${e.message}")
        }
    }

    override fun supports(blockchainType: BlockchainType): Boolean {
        val isSupported = blockchainType == BlockchainType.Solana
        android.util.Log.d(TAG, "supports($blockchainType) = $isSupported")
        return isSupported
    }
    
    /**
     * Clear the request cache to force fetching fresh quotes.
     * Should be called before sending a transaction to ensure fresh blockhash.
     */
    fun clearCache() {
        android.util.Log.d(TAG, "[Cache] Clearing all cached quotes")
        pendingFinalQuotes.clear()
        pendingQuotes.clear()
    }

    override suspend fun fetchQuote(
        tokenIn: Token,
        tokenOut: Token,
        amountIn: BigDecimal,
        settings: Map<String, Any?>
    ): ISwapQuote {
        android.util.Log.d(TAG, "=== fetchQuote START (Ultra Swap) ===")
        android.util.Log.d(TAG, "tokenIn: ${tokenIn.coin.code} (${tokenIn.blockchainType})")
        android.util.Log.d(TAG, "tokenOut: ${tokenOut.coin.code} (${tokenOut.blockchainType})")
        android.util.Log.d(TAG, "amountIn: $amountIn")

        val settingRecipient = SwapSettingRecipient(settings, tokenOut)
        val settingSlippage = SwapSettingSlippage(settings, BigDecimal("1"))

        val inputMint = getTokenMintAddress(tokenIn)
        val outputMint = getTokenMintAddress(tokenOut)
        android.util.Log.d(TAG, "inputMint: $inputMint")
        android.util.Log.d(TAG, "outputMint: $outputMint")

        val amountLamports = amountIn.movePointRight(tokenIn.decimals).toBigInteger()
        android.util.Log.d(TAG, "amountLamports: $amountLamports")

        // slippageBps: 100 = 1%
        val slippageBps = settingSlippage.value.multiply(BigDecimal("100")).toInt()
        android.util.Log.d(TAG, "slippageBps: $slippageBps")

        // Get owner address (wallet address)
        val owner = SwapHelper.getReceiveAddressForToken(tokenIn)
        android.util.Log.d(TAG, "owner: $owner")

        // Deduplication: create a unique key for this request
        val requestKey = "$inputMint:$outputMint:$amountLamports"
        
        // Check if same request is already pending
        pendingQuotes[requestKey]?.let { cachedQuote ->
            android.util.Log.d(TAG, "[SWAP_QUOTE] ✅ Using cached result for duplicate request")
            return cachedQuote
        }

        // Use mutex to prevent concurrent requests that could lead to cancellation
        return fetchQuoteMutex.withLock {
            // Double-check after acquiring mutex
            pendingQuotes[requestKey]?.let { cachedQuote ->
                android.util.Log.d(TAG, "[SWAP_QUOTE] ✅ Using cached result (after mutex) for duplicate request")
                return cachedQuote
            }
            
            try {
                android.util.Log.d(TAG, "==================== [SWAP_QUOTE] JUPITER API CALL START ====================")
                android.util.Log.d(TAG, "[SWAP_QUOTE] API Endpoint: ${ULTRA_SWAP_BASE_URL}order")
                android.util.Log.d(TAG, "[SWAP_QUOTE] Request params:")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - inputMint: $inputMint")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - outputMint: $outputMint")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - amount: $amountLamports")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - taker: null (quote only)")
                android.util.Log.d(TAG, "[SWAP_QUOTE] Calling API...")
                
                val startTime = System.currentTimeMillis()
                val orderResponse = jupiterAPI.getOrder(
                    inputMint = inputMint,
                    outputMint = outputMint,
                    amount = amountLamports.toString(),
                    taker = null,
                    referralAccount = null,
                    referralFee = null,
                )
                val elapsed = System.currentTimeMillis() - startTime
                
                android.util.Log.d(TAG, "[SWAP_QUOTE] ✅ API call completed in ${elapsed}ms")
                android.util.Log.d(TAG, "[SWAP_QUOTE] Response fields:")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - inAmount: ${orderResponse.inAmount}")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - outAmount: ${orderResponse.outAmount}")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - slippageBps: ${orderResponse.slippageBps}")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - priceImpactPct: ${orderResponse.priceImpactPct}")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - transaction: ${if (orderResponse.transaction != null) "present (${orderResponse.transaction!!.length} chars)" else "null"}")
                android.util.Log.d(TAG, "[SWAP_QUOTE]   - requestId: ${orderResponse.requestId}")

                val amountOut = BigDecimal(orderResponse.outAmount)
                    .movePointLeft(tokenOut.decimals)
                    .stripTrailingZeros()
                android.util.Log.d(TAG, "amountOut: $amountOut")

                val priceImpact = orderResponse.priceImpactPct?.let { 
                    BigDecimal(it.toString()).abs()
                }

                val fields = buildList {
                    settingRecipient.value?.let {
                        add(DataFieldRecipient(it))
                    }
                    add(DataFieldSlippage(settingSlippage.value))
                }

                val result = SwapQuoteThorChain(
                    amountOut = amountOut,
                    priceImpact = priceImpact,
                    fields = fields,
                    settings = listOf(settingRecipient, settingSlippage),
                    tokenIn = tokenIn,
                    tokenOut = tokenOut,
                    amountIn = amountIn,
                    actionRequired = null,
                    cautions = buildCautions(priceImpact)
                )
                
                // Cache the result for deduplication
                pendingQuotes[requestKey] = result
                
                android.util.Log.d(TAG, "=== fetchQuote SUCCESS ===")
                result
            } catch (e: Exception) {
                android.util.Log.e(TAG, "==================== [SWAP_QUOTE] JUPITER API CALL FAILED ====================")
                android.util.Log.e(TAG, "[SWAP_QUOTE] ❌ Exception type: ${e::class.java.name}")
                android.util.Log.e(TAG, "[SWAP_QUOTE] ❌ Exception message: ${e.message}")
                android.util.Log.e(TAG, "[SWAP_QUOTE] ❌ Exception cause: ${e.cause?.message}")
                android.util.Log.e(TAG, "[SWAP_QUOTE] Stack trace:")
                e.stackTrace?.take(10)?.forEach {
                    android.util.Log.e(TAG, "[SWAP_QUOTE]   at $it")
                }
                
                // 检查常见错误类型
                when (e) {
                    is java.net.SocketTimeoutException -> {
                        android.util.Log.e(TAG, "[SWAP_QUOTE] ⚠️ Network timeout - Jupiter API response timeout")
                    }
                    is java.net.UnknownHostException -> {
                        android.util.Log.e(TAG, "[SWAP_QUOTE] ⚠️ DNS resolution failed or no internet")
                    }
                    is java.io.IOException -> {
                        android.util.Log.e(TAG, "[SWAP_QUOTE] ⚠️ Network I/O error")
                    }
                    is retrofit2.HttpException -> {
                        android.util.Log.e(TAG, "[SWAP_QUOTE] ⚠️ HTTP error code: ${e.code()}")
                        android.util.Log.e(TAG, "[SWAP_QUOTE] ⚠️ HTTP error body: ${e.response()?.errorBody()?.string()}")
                    }
                }
                
                // 失败时也要从缓存中移除
                pendingQuotes.remove(requestKey)
                
                throw e
            }
        }
    }

    override suspend fun fetchFinalQuote(
        tokenIn: Token,
        tokenOut: Token,
        amountIn: BigDecimal,
        swapSettings: Map<String, Any?>,
        sendTransactionSettings: SendTransactionSettings?,
        swapQuote: ISwapQuote,
    ): ISwapFinalQuote {
        android.util.Log.d(TAG, "==================== [SWAP_FINAL] JUPITER FINAL QUOTE START ====================")
        android.util.Log.d(TAG, "[SWAP_FINAL] tokenIn: ${tokenIn.coin.code}, tokenOut: ${tokenOut.coin.code}")
        check(swapQuote is SwapQuoteThorChain)

        val settingRecipient = SwapSettingRecipient(swapSettings, tokenOut)
        val settingSlippage = SwapSettingSlippage(swapSettings, BigDecimal("1"))

        val inputMint = getTokenMintAddress(tokenIn)
        val outputMint = getTokenMintAddress(tokenOut)
        val amountLamports = amountIn.movePointRight(tokenIn.decimals).toBigInteger()
        val slippageBps = settingSlippage.value.multiply(BigDecimal("100")).toInt()
        val owner = SwapHelper.getReceiveAddressForToken(tokenIn)

        // Deduplication: create a unique key for this request
        val requestKey = "$inputMint:$outputMint:$amountLamports:$owner"
        
        // Check if same request is already pending
        pendingFinalQuotes[requestKey]?.let { cachedQuote ->
            android.util.Log.d(TAG, "[SWAP_FINAL] ✅ Using cached result for duplicate request")
            return cachedQuote
        }

        android.util.Log.d(TAG, "[SWAP_FINAL] Request params:")
        android.util.Log.d(TAG, "[SWAP_FINAL]   - inputMint: $inputMint")
        android.util.Log.d(TAG, "[SWAP_FINAL]   - outputMint: $outputMint")
        android.util.Log.d(TAG, "[SWAP_FINAL]   - amount: $amountLamports")
        android.util.Log.d(TAG, "[SWAP_FINAL]   - taker: $owner")
        android.util.Log.d(TAG, "[SWAP_FINAL] Calling Jupiter API with taker address...")

        // Use mutex to prevent concurrent requests that could lead to cancellation
        return fetchFinalQuoteMutex.withLock {
            // Double-check after acquiring mutex
            pendingFinalQuotes[requestKey]?.let { cachedQuote ->
                android.util.Log.d(TAG, "[SWAP_FINAL] ✅ Using cached result (after mutex) for duplicate request")
                return cachedQuote
            }
            
            try {
                val startTime = System.currentTimeMillis()
                // Get order from Ultra Swap
                val orderResponse = jupiterAPI.getOrder(
                    inputMint = inputMint,
                    outputMint = outputMint,
                    amount = amountLamports.toString(),
                    taker = owner,
                    referralAccount = null,
                    referralFee = null,
                )
                val elapsed = System.currentTimeMillis() - startTime

                android.util.Log.d(TAG, "[SWAP_FINAL] ✅ API call completed in ${elapsed}ms")
                android.util.Log.d(TAG, "[SWAP_FINAL] Response fields:")
                android.util.Log.d(TAG, "[SWAP_FINAL]   - inAmount: ${orderResponse.inAmount}")
                android.util.Log.d(TAG, "[SWAP_FINAL]   - outAmount: ${orderResponse.outAmount}")
                android.util.Log.d(TAG, "[SWAP_FINAL]   - transaction: ${if (orderResponse.transaction != null) "present (${orderResponse.transaction!!.length} chars)" else "❌ NULL"}")
                android.util.Log.d(TAG, "[SWAP_FINAL]   - requestId: ${orderResponse.requestId ?: "null"}")
                
                val transactionBase64 = orderResponse.transaction
                    ?: throw IllegalStateException("Ultra order response has no transaction. Check taker/API key/permissions.")
                android.util.Log.d(TAG, "[SWAP_FINAL] Transaction (first 50 chars): ${transactionBase64.take(50)}...")

            val amountOut = BigDecimal(orderResponse.outAmount)
                .movePointLeft(tokenOut.decimals)
                .stripTrailingZeros()

            val slippage = settingSlippage.value
            val amountOutMin = amountOut.subtract(amountOut.multiply(slippage.movePointLeft(2)))

            val fields = buildList {
                settingRecipient.value?.let {
                    add(DataFieldRecipientExtended(it, tokenOut.blockchainType))
                }
                add(DataFieldSlippage(slippage))
            }

            val priceImpact = orderResponse.priceImpactPct?.let { 
                BigDecimal(it.toString()).abs()
            }

            val result = SwapFinalQuoteThorChain(
                tokenIn = tokenIn,
                tokenOut = tokenOut,
                amountIn = amountIn,
                amountOut = amountOut,
                amountOutMin = amountOutMin,
                sendTransactionData = SendTransactionData.Solana.WithRawTransaction(
                    Base64.decode(transactionBase64, Base64.DEFAULT)
                ),
                priceImpact = priceImpact,
                fields = fields,
                cautions = buildCautions(priceImpact)
            )
            
            // Cache the result for deduplication
            pendingFinalQuotes[requestKey] = result
            
            android.util.Log.d(TAG, "[SWAP_FINAL] ✅ fetchFinalQuote SUCCESS")
            result
            } catch (e: CancellationException) {
                android.util.Log.w(TAG, "[SWAP_FINAL] ❌ Job was cancelled: ${e.message}")
                // 当协程被取消时，从缓存中移除
                pendingFinalQuotes.remove(requestKey)
                // 当协程被取消时，直接抛出异常，不记录为错误
                throw e
            } catch (e: Exception) {
                android.util.Log.e(TAG, "==================== [SWAP_FINAL] JUPITER FINAL QUOTE FAILED ====================")
                android.util.Log.e(TAG, "[SWAP_FINAL] ❌ Exception type: ${e::class.java.name}")
                android.util.Log.e(TAG, "[SWAP_FINAL] ❌ Exception message: ${e.message}")
                android.util.Log.e(TAG, "[SWAP_FINAL] ❌ Exception cause: ${e.cause?.message}")
                android.util.Log.e(TAG, "[SWAP_FINAL] Stack trace:")
                e.stackTrace?.take(10)?.forEach {
                    android.util.Log.e(TAG, "[SWAP_FINAL]   at $it")
                }
                // 失败时也要从缓存中移除
                pendingFinalQuotes.remove(requestKey)
                throw e
            }
        }
    }

    private fun getTokenMintAddress(token: Token): String {
        val address = when (val tokenType = token.type) {
            TokenType.Native -> WRAPPED_SOL
            is TokenType.Spl -> tokenType.address
            else -> throw IllegalStateException("Unsupported tokenType: $tokenType")
        }
        android.util.Log.d(TAG, "getTokenMintAddress(${token.coin.code}) = $address (type: ${token.type})")
        return address
    }

    private fun buildCautions(priceImpact: BigDecimal?): MutableList<HSCaution> {
        val cautions = mutableListOf<HSCaution>()
        
        priceImpact?.let { impact ->
            when {
                impact > BigDecimal("5") -> {
                    cautions.add(
                        HSCaution(
                            s = TranslatableString.PlainString("Price impact is very high (${impact.setScale(2)}%). You may lose a significant amount."),
                            type = HSCaution.Type.Error
                        )
                    )
                }
                impact > BigDecimal("1") -> {
                    cautions.add(
                        HSCaution(
                            s = TranslatableString.PlainString("Price impact is high (${impact.setScale(2)}%)."),
                            type = HSCaution.Type.Warning
                        )
                    )
                }
            }
        }
        
        return cautions
    }
}

interface JupiterAPI {
    // Ultra Swap API - Get Order
    @GET("order")
    suspend fun getOrder(
        @Query("inputMint") inputMint: String,
        @Query("outputMint") outputMint: String,
        @Query("amount") amount: String,
        @Query("taker") taker: String? = null,
        @Query("referralAccount") referralAccount: String? = null,
        @Query("referralFee") referralFee: Int? = null,
    ): Response.Order

    // Ultra Swap API - Execute Order
    @POST("execute")
    suspend fun executeOrder(
        @Body request: Request.Execute
    ): Response.Execute

    object Request {
        data class Execute(
            val signedTransaction: String,
            val requestId: String,
        )
    }

    object Response {
        data class Order(
            val inAmount: String,
            val outAmount: String,
            val slippageBps: Int?,
            val priceImpactPct: Double?,
            val transaction: String?,   // may be null when taker is not provided
            val requestId: String?,
        )

        data class Execute(
            val signature: String?,
            val status: String,  // e.g. "Success" / "Failed"
            val error: String?,
        )
    }
}
