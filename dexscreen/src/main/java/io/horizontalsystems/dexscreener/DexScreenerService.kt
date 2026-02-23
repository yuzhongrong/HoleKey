package io.horizontalsystems.dexscreener

import io.horizontalsystems.dexscreener.models.DexPair
import io.reactivex.Single
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.math.BigDecimal
import java.util.concurrent.TimeUnit

data class TokenPriceData(
    val priceUsd: String,
    val priceChange24h: Double? = null
)

class DexScreenerService {

    private val api: DexScreenerApi

    init {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BASIC
        }

        val httpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(10, TimeUnit.SECONDS) // 连接超时 10s
            .readTimeout(10, TimeUnit.SECONDS)    // 读取超时 10s
            .writeTimeout(10, TimeUnit.SECONDS)   // 写入超时 10s
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.dexscreener.com/")
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .addConverterFactory(GsonConverterFactory.create())
            .client(httpClient)
            .build()

        api = retrofit.create(DexScreenerApi::class.java)
    }

    /**
     * Get token information by chainId and token address.
     * chainId: 'solana', 'ethereum', 'bsc', etc.
     */
    fun getTokenInfo(chainId: String, tokenAddress: String): Single<List<DexPair>> {
        return api.getTokensLatest(tokenAddress)
            .map { response ->
                // 过滤出匹配的链
                response.pairs?.filter { it.chainId == chainId } ?: emptyList()
            }
    }

    /**
     * Batch get prices for multiple tokens on the same chain.
     */
    fun getPrices(chainId: String, tokenAddresses: List<String>): Single<Map<String, String>> {
        if (tokenAddresses.isEmpty()) return Single.just(emptyMap())
        
        val addresses = tokenAddresses.joinToString(",")
        return api.getTokensLatest(addresses)
            .map { response ->
                // 过滤出匹配的链，并构建地址到价格的映射
                // 注意：EVM链地址不区分大小写，需要转为小写进行匹配
                response.pairs
                    ?.filter { it.chainId == chainId }
                    ?.associate { 
                        it.baseToken.address.lowercase() to (it.priceUsd ?: "0")
                    } ?: emptyMap()
            }
            .onErrorReturn { error ->
                // DexScreener API 可能返回空数组或格式不一致，返回空 map
                println("[TokenPrice] DexScreener getPrices error: ${error.message}")
                emptyMap()
            }
    }

    /**
     * Batch get prices and 24h change for multiple tokens on the same chain.
     */
    fun getPricesWithChange(chainId: String, tokenAddresses: List<String>): Single<Map<String, TokenPriceData>> {
        if (tokenAddresses.isEmpty()) return Single.just(emptyMap())
        
        val addresses = tokenAddresses.joinToString(",")
        return api.getTokensLatest(addresses)
            .map { response ->
                response.pairs
                    ?.filter { it.chainId == chainId }
                    ?.associate { 
                        it.baseToken.address.lowercase() to TokenPriceData(
                            priceUsd = it.priceUsd ?: "0",
                            priceChange24h = it.priceChange?.h24
                        )
                    } ?: emptyMap()
            }
            .onErrorReturn { error ->
                println("[TokenPrice] DexScreener getPricesWithChange error: ${error.message}")
                emptyMap()
            }
    }

    /**
     * Search for pairs by name, symbol or address.
     */
    fun search(query: String): Single<List<DexPair>> {
        return api.search(query)
            .map { response ->
                response.pairs ?: emptyList()
            }
    }

    /**
     * Get a specific pair by chainId and pairId.
     */
    fun getPair(chainId: String, pairId: String): Single<DexPair> {
        return api.getPair(chainId, pairId)
            .map { response ->
                response.pairs?.firstOrNull() ?: throw NoSuchElementException("Pair not found")
            }
    }
}
