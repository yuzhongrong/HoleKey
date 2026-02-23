package io.horizontalsystems.dexscreener

import io.horizontalsystems.dexscreener.models.DexScreenerTokenResponse
import io.reactivex.Single
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DexScreenerApi {

    @GET("latest/dex/tokens/{tokenAddresses}")
    fun getTokensLatest(
        @Path("tokenAddresses") tokenAddresses: String
    ): Single<DexScreenerTokenResponse>

    @GET("latest/dex/search")
    fun search(
        @Query("q") query: String
    ): Single<DexScreenerTokenResponse>

    @GET("latest/dex/pairs/{chainId}/{pairId}")
    fun getPair(
        @Path("chainId") chainId: String,
        @Path("pairId") pairId: String
    ): Single<DexScreenerTokenResponse>
}
