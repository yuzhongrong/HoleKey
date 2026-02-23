package io.horizontalsystems.dexscreener.models

import com.google.gson.annotations.SerializedName

data class DexScreenerTokenResponse(
    val schemaVersion: String?,
    val pairs: List<DexPair>?
)

data class DexPair(
    val chainId: String,
    val dexId: String,
    val url: String,
    val pairAddress: String,
    val baseToken: DexToken,
    val quoteToken: DexToken,
    val priceNative: String,
    val priceUsd: String?,
    val txns: DexTransactions?,
    val volume: DexVolume?,
    val priceChange: DexPriceChange?,
    val liquidity: DexLiquidity?,
    val fdv: Long?,
    val marketCap: Long?,
    val pairCreatedAt: Long?,
    val info: DexPairInfo?
)

data class DexToken(
    val address: String,
    val name: String,
    val symbol: String
)

data class DexTransactions(
    val m5: DexTxnGroup?,
    val h1: DexTxnGroup?,
    val h6: DexTxnGroup?,
    val h24: DexTxnGroup?
)

data class DexTxnGroup(
    val buys: Int,
    val sells: Int
)

data class DexVolume(
    val m5: Double?,
    val h1: Double?,
    val h6: Double?,
    val h24: Double?
)

data class DexPriceChange(
    val m5: Double?,
    val h1: Double?,
    val h6: Double?,
    val h24: Double?
)

data class DexLiquidity(
    val usd: Double?,
    val base: Double?,
    val quote: Double?
)

data class DexPairInfo(
    val imageUrl: String?,
    val websites: List<DexLink>?,
    val socials: List<DexLink>?
)

data class DexLink(
    val label: String?,
    val type: String?,
    val url: String
)
