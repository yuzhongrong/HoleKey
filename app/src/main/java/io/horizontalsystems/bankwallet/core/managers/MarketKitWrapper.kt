package io.horizontalsystems.bankwallet.core.managers

import android.content.Context
import io.horizontalsystems.bankwallet.core.App
import io.horizontalsystems.bankwallet.core.InvalidAuthTokenException
import io.horizontalsystems.bankwallet.core.NoAuthTokenException
import io.horizontalsystems.bankwallet.core.customCoinPrefix
import io.horizontalsystems.bankwallet.core.customCoinUid
import io.horizontalsystems.dexscreener.DexScreenerService
import io.horizontalsystems.marketkit.MarketKit
import io.horizontalsystems.marketkit.SyncInfo
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.marketkit.models.CoinPrice
import io.horizontalsystems.marketkit.models.HsPeriodType
import io.horizontalsystems.marketkit.models.HsPointTimePeriod
import io.horizontalsystems.marketkit.models.HsTimePeriod
import io.horizontalsystems.marketkit.models.MarketInfo
import io.horizontalsystems.marketkit.models.NftTopCollection
import io.horizontalsystems.marketkit.models.Stock
import io.horizontalsystems.marketkit.models.TokenQuery
import io.horizontalsystems.marketkit.models.Vault
import io.horizontalsystems.subscriptions.core.UserSubscriptionManager
import io.reactivex.Observable
import io.reactivex.Single
import java.math.BigDecimal
import retrofit2.HttpException
import retrofit2.Response

class MarketKitWrapper(
        context: Context,
        hsApiBaseUrl: String,
        hsApiKey: String,
) {
    val userSubscriptionManager = UserSubscriptionManager
    private val dexScreenerService by lazy { DexScreenerService() }

    private val marketKit: MarketKit by lazy {
        MarketKit.getInstance(
                context = context,
                hsApiBaseUrl = hsApiBaseUrl,
                hsApiKey = hsApiKey,
        )
    }

    private fun <T> requestWithAuthToken(f: (String) -> Single<T>) =
            userSubscriptionManager.authToken?.let { authToken ->
                f.invoke(authToken).onErrorResumeNext { error ->
                    if (error is HttpException && (error.code() == 401 || error.code() == 403)) {
                        userSubscriptionManager.authToken = null

                        Single.error(InvalidAuthTokenException())
                    } else {
                        Single.error(error)
                    }
                }
            }
                    ?: run { Single.error(NoAuthTokenException()) }

    // Coins

    val fullCoinsUpdatedObservable: Observable<Unit>
        get() = marketKit.fullCoinsUpdatedObservable

    fun topFullCoins(limit: Int = 20) = marketKit.topFullCoins(limit)

    fun fullCoins(filter: String, limit: Int = 20) = marketKit.fullCoins(filter, limit)

    fun fullCoins(coinUids: List<String>) = marketKit.fullCoins(coinUids)

    fun fullCoinsByCoinCode(coinCodes: List<String>) = marketKit.fullCoinsByCoinCodes(coinCodes)

    fun allCoins() = marketKit.allCoins()

    fun token(query: TokenQuery): io.horizontalsystems.marketkit.models.Token? {
        val token = marketKit.token(query)
        if (token == null) {
            println("[AddToken] MarketKit: token not found for query ${query.id}")
        }
        return token
    }

    fun tokens(queries: List<TokenQuery>) = marketKit.tokens(queries)

    fun tokens(reference: String): List<io.horizontalsystems.marketkit.models.Token> {
        val tokens = marketKit.tokens(reference)
        if (tokens.isNotEmpty()) return tokens

        // 如果 MarketKit 没查到，说明是新出来的 Meme 币或自定义币，使用 DexScreener 兜底搜索
        println(
                "[AddToken] DexScreener: No tokens found in MarketKit for $reference, trying DexScreener"
        )
        return try {
            val searchPairs = dexScreenerService.search(reference).blockingGet()
            println("[AddToken] DexScreener: search returned ${searchPairs.size} pairs")

            // 如果 search 没搜到，再尝试直接按地址搜几个主链
            val allPairs =
                    if (searchPairs.isEmpty()) {
                        println(
                                "[AddToken] DexScreener: search returned empty, trying direct chain queries"
                        )
                        val chainsToTry = listOf("ethereum", "bsc", "solana", "polygon", "base")
                        chainsToTry.flatMap { chain ->
                            try {
                                val pairs =
                                        dexScreenerService
                                                .getTokenInfo(chain, reference)
                                                .blockingGet()
                                println(
                                        "[AddToken] DexScreener: $chain returned ${pairs.size} pairs"
                                )
                                pairs
                            } catch (e: Throwable) {
                                println("[AddToken] DexScreener: $chain query failed: ${e.message}")
                                emptyList()
                            }
                        }
                    } else {
                        searchPairs
                    }
            println("[AddToken] DexScreener: total ${allPairs.size} pairs to process")

            allPairs
                    .map { pair ->
                        println(
                                "[AddToken] DexScreener: processing pair on ${pair.chainId}: ${pair.baseToken.symbol}"
                        )
                        val imageUrl = pair.info?.imageUrl
                        println("[AddToken] DexScreener: token image URL: ${imageUrl ?: "none"}")

                        val blockchainTypeUid =
                                when (pair.chainId) {
                                    "ethereum" -> "ethereum"
                                    "bsc" -> "binance-smart-chain"
                                    "solana" -> "solana"
                                    "polygon" -> "polygon-pos"
                                    "base" -> "base"
                                    "arbitrum" -> "arbitrum-one"
                                    "optimism" -> "optimism"
                                    "avalanche" -> "avalanche"
                                    else -> pair.chainId
                                }
                        val blockchainType = BlockchainType.fromUid(blockchainTypeUid)
                        if (blockchainType is BlockchainType.Unsupported) {
                            println(
                                    "[AddToken] DexScreener: unsupported blockchain type: $blockchainTypeUid"
                            )
                            return@map null
                        }

                        val tokenType =
                                when (blockchainType) {
                                    BlockchainType.Ethereum,
                                    BlockchainType.BinanceSmartChain,
                                    BlockchainType.Polygon,
                                    BlockchainType.Avalanche,
                                    BlockchainType.Optimism,
                                    BlockchainType.ArbitrumOne,
                                    BlockchainType.Gnosis,
                                    BlockchainType.Fantom,
                                    BlockchainType.Base ->
                                            io.horizontalsystems.marketkit.models.TokenType.Eip20(
                                                    pair.baseToken.address
                                            )
                                    BlockchainType.Solana ->
                                            io.horizontalsystems.marketkit.models.TokenType.Spl(
                                                    pair.baseToken.address
                                            )
                                    BlockchainType.Tron ->
                                            io.horizontalsystems.marketkit.models.TokenType.Eip20(
                                                    pair.baseToken.address
                                            )
                                    else -> return@map null
                                }

                        val tokenQuery = TokenQuery(blockchainType, tokenType)
                        io.horizontalsystems.marketkit.models.Token(
                                coin =
                                        io.horizontalsystems.marketkit.models.Coin(
                                                uid = tokenQuery.customCoinUid,
                                                name = pair.baseToken.name,
                                                code = pair.baseToken.symbol,
                                                image = imageUrl // 添加图片 URL
                                        ),
                                blockchain = marketKit.blockchain(blockchainTypeUid)
                                                ?: return@map null,
                                type = tokenType,
                                decimals =
                                        if (blockchainType == BlockchainType.Solana) 9
                                        else 18 // Solana 常用 9，EVM 常用 18
                        )
                    }
                    .filterNotNull()
        } catch (e: Throwable) {
            println("[AddToken] DexScreener: fallback failed: ${e.message}")
            e.printStackTrace()
            emptyList()
        }
    }

    fun tokens(blockchainType: BlockchainType, filter: String, limit: Int = 20) =
            marketKit.tokens(blockchainType, filter, limit)

    fun allBlockchains() = marketKit.allBlockchains()

    fun blockchains(uids: List<String>) = marketKit.blockchains(uids)

    fun blockchain(uid: String) = marketKit.blockchain(uid)

    fun marketInfosSingle(top: Int, currencyCode: String, defi: Boolean) =
            marketKit.marketInfosSingle(top, currencyCode, defi)

    fun categoriesSingle() = marketKit.categoriesSingle()

    fun advancedMarketInfosSingle(top: Int = 250, currencyCode: String) =
            marketKit.advancedMarketInfosSingle(top, currencyCode)

    fun marketInfosSingle(coinUids: List<String>, currencyCode: String): Single<List<MarketInfo>> =
            marketKit.marketInfosSingle(coinUids.removeCustomCoins(), currencyCode)

    fun marketInfosSingle(categoryUid: String, currencyCode: String) =
            marketKit.marketInfosSingle(categoryUid, currencyCode)

    fun marketInfoOverviewSingle(
            coinUid: String,
            currencyCode: String,
            language: String,
            roiUids: List<String>,
            roiPeriods: List<HsTimePeriod>
    ) = marketKit.marketInfoOverviewSingle(coinUid, currencyCode, language, roiUids, roiPeriods)

    fun analyticsSingle(coinUid: String, currencyCode: String) = requestWithAuthToken {
        marketKit.analyticsSingle(it, coinUid, currencyCode)
    }

    fun analyticsPreviewSingle(coinUid: String, addresses: List<String>) =
            marketKit.analyticsPreviewSingle(coinUid, addresses)

    fun marketInfoTvlSingle(coinUid: String, currencyCode: String, timePeriod: HsTimePeriod) =
            marketKit.marketInfoTvlSingle(coinUid, currencyCode, timePeriod)

    fun marketInfoGlobalTvlSingle(chain: String, currencyCode: String, timePeriod: HsTimePeriod) =
            marketKit.marketInfoGlobalTvlSingle(chain, currencyCode, timePeriod)

    fun defiMarketInfosSingle(currencyCode: String) = marketKit.defiMarketInfosSingle(currencyCode)

    // Categories

    fun coinCategoriesSingle(currencyCode: String) = marketKit.coinCategoriesSingle(currencyCode)

    fun coinCategoryMarketPointsSingle(
            categoryUid: String,
            interval: HsTimePeriod,
            currencyCode: String
    ) = marketKit.coinCategoryMarketPointsSingle(categoryUid, interval, currencyCode)

    fun sync() = marketKit.sync()

    // Helpers

    private val String.isCustomCoin: Boolean
        get() = startsWith(TokenQuery.customCoinPrefix)

    private fun List<String>.removeCustomCoins(): List<String> = filterNot { it.isCustomCoin }

    // Coin Prices

    fun refreshCoinPrices(currencyCode: String) {
        App.dexPriceSyncManager.sync()
    }

    fun coinPrice(coinUid: String, currencyCode: String): CoinPrice? {
        return App.dexPriceSyncManager.coinPrice(coinUid, currencyCode)
    }

    fun coinPriceMap(coinUids: List<String>, currencyCode: String): Map<String, CoinPrice> {
        return App.dexPriceSyncManager.coinPriceMap(coinUids, currencyCode)
    }

    fun coinPriceObservable(
            tag: String,
            coinUid: String,
            currencyCode: String
    ): Observable<CoinPrice> =
            App.dexPriceSyncManager.priceUpdateSubject.startWith(Unit).flatMap {
                val price = App.dexPriceSyncManager.coinPrice(coinUid, currencyCode)
                if (price != null) Observable.just(price) else Observable.empty()
            }

    fun coinPriceMapObservable(
            tag: String,
            coinUids: List<String>,
            currencyCode: String
    ): Observable<Map<String, CoinPrice>> {
        return App.dexPriceSyncManager.priceUpdateSubject.startWith(Unit).map {
            App.dexPriceSyncManager.coinPriceMap(coinUids, currencyCode)
        }
    }

    // Coin Historical Price

    fun coinHistoricalPriceSingle(
            coinUid: String,
            currencyCode: String,
            timestamp: Long
    ): Single<BigDecimal> =
            if (coinUid.isCustomCoin) Single.never()
            else marketKit.coinHistoricalPriceSingle(coinUid, currencyCode, timestamp)

    fun coinHistoricalPrice(coinUid: String, currencyCode: String, timestamp: Long) =
            if (coinUid.isCustomCoin) null
            else marketKit.coinHistoricalPrice(coinUid, currencyCode, timestamp)

    // Posts

    fun postsSingle() = marketKit.postsSingle()

    // Market Tickers

    fun marketTickersSingle(coinUid: String, currencyCode: String) =
            marketKit.marketTickersSingle(coinUid, currencyCode)

    // Details

    fun tokenHoldersSingle(coinUid: String, blockchainUid: String) = requestWithAuthToken {
        marketKit.tokenHoldersSingle(it, coinUid, blockchainUid)
    }

    fun treasuriesSingle(coinUid: String, currencyCode: String) =
            marketKit.treasuriesSingle(coinUid, currencyCode)

    fun investmentsSingle(coinUid: String) = marketKit.investmentsSingle(coinUid)

    fun coinReportsSingle(coinUid: String) = marketKit.coinReportsSingle(coinUid)

    // Pro Details

    fun cexVolumesSingle(coinUid: String, currencyCode: String, timePeriod: HsTimePeriod) =
            marketKit.cexVolumesSingle(coinUid, currencyCode, timePeriod)

    fun dexLiquiditySingle(coinUid: String, currencyCode: String, timePeriod: HsTimePeriod) =
            requestWithAuthToken {
                marketKit.dexLiquiditySingle(it, coinUid, currencyCode, timePeriod)
            }

    fun dexVolumesSingle(coinUid: String, currencyCode: String, timePeriod: HsTimePeriod) =
            requestWithAuthToken {
                marketKit.dexVolumesSingle(it, coinUid, currencyCode, timePeriod)
            }

    fun transactionDataSingle(coinUid: String, timePeriod: HsTimePeriod, platform: String?) =
            requestWithAuthToken {
                marketKit.transactionDataSingle(it, coinUid, timePeriod, platform)
            }

    fun activeAddressesSingle(coinUid: String, timePeriod: HsTimePeriod) = requestWithAuthToken {
        marketKit.activeAddressesSingle(it, coinUid, timePeriod)
    }

    fun cexVolumeRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.cexVolumeRanksSingle(it, currencyCode)
    }

    fun dexVolumeRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.dexVolumeRanksSingle(it, currencyCode)
    }

    fun dexLiquidityRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.dexLiquidityRanksSingle(it, currencyCode)
    }

    fun activeAddressRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.activeAddressRanksSingle(it, currencyCode)
    }

    fun transactionCountsRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.transactionCountsRanksSingle(it, currencyCode)
    }

    fun revenueRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.revenueRanksSingle(it, currencyCode)
    }

    fun feeRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.feeRanksSingle(it, currencyCode)
    }

    fun holdersRanksSingle(currencyCode: String) = requestWithAuthToken {
        marketKit.holderRanksSingle(it, currencyCode)
    }

    // Overview

    fun marketOverviewSingle(currencyCode: String) = marketKit.marketOverviewSingle(currencyCode)

    fun marketGlobalSingle(currencyCode: String) = marketKit.marketGlobalSingle(currencyCode)

    fun topPairsSingle(currencyCode: String, page: Int, limit: Int) =
            marketKit.topPairsSingle(currencyCode, page, limit)

    fun topMoversSingle(currencyCode: String) = marketKit.topMoversSingle(currencyCode)

    fun topCoinsMarketInfosSingle(top: Int, currencyCode: String) =
            marketKit.topCoinsMarketInfosSingle(top, currencyCode)

    // Chart Info

    fun chartStartTimeSingle(coinUid: String) = marketKit.chartStartTimeSingle(coinUid)

    fun chartPointsSingle(coinUid: String, currencyCode: String, periodType: HsPeriodType) =
            marketKit.chartPointsSingle(coinUid, currencyCode, periodType)

    fun chartPointsSingle(
            coinUid: String,
            currencyCode: String,
            period: HsPointTimePeriod,
            pointCount: Int
    ) = marketKit.chartPointsSingle(coinUid, currencyCode, period, pointCount)

    // Global Market Info

    fun globalMarketPointsSingle(currencyCode: String, timePeriod: HsTimePeriod) =
            marketKit.globalMarketPointsSingle(currencyCode, timePeriod)

    fun topPlatformsSingle(currencyCode: String) = marketKit.topPlatformsSingle(currencyCode)

    fun topPlatformMarketCapStartTimeSingle(platform: String) =
            marketKit.topPlatformMarketCapStartTimeSingle(platform)

    fun topPlatformMarketCapPointsSingle(
            chain: String,
            currencyCode: String,
            periodType: HsPeriodType
    ) = marketKit.topPlatformMarketCapPointsSingle(chain, currencyCode, periodType)

    fun topPlatformCoinListSingle(chain: String, currencyCode: String) =
            marketKit.topPlatformMarketInfosSingle(chain, currencyCode)

    fun getCoinSignalsSingle(coinUids: List<String>) = marketKit.coinsSignalsSingle(coinUids)

    // NFT

    suspend fun nftCollections(): List<NftTopCollection> = marketKit.nftTopCollections()

    fun subscriptionsSingle(addresses: List<String>) = marketKit.subscriptionsSingle(addresses)

    fun authGetSignMessage(address: String) = marketKit.authGetSignMessage(address)

    fun authenticate(signature: String, address: String) =
            marketKit.authenticate(signature, address)

    // Misc

    fun syncInfo(): SyncInfo {
        return marketKit.syncInfo()
    }

    fun requestPersonalSupport(username: String): Single<Response<Void>> = requestWithAuthToken {
        marketKit.requestPersonalSupport(it, username)
    }

    fun requestVipSupport(subscriptionId: String): Single<Map<String, String>> =
            requestWithAuthToken {
                marketKit.requestVipSupport(it, subscriptionId)
            }

    fun getStocks(currencyCode: String): Single<List<Stock>> = marketKit.getStocks(currencyCode)

    // Stats

    fun sendStats(stats: String, appVersion: String, appId: String?): Single<Unit> {
        return marketKit.sendStats(stats, appVersion, appId)
    }

    // Etf

    fun etfs(category: String, currencyCode: String) = marketKit.etfSingle(category, currencyCode)

    fun etfPoints(category: String, currencyCode: String, period: String) =
            marketKit.etfPointSingle(category, currencyCode, period)

    // Vaults

    fun vaults(currencyCode: String): Single<List<Vault>> {
        return requestWithAuthToken { marketKit.vaultsSingle(currencyCode) }
    }

    fun vault(address: String, currencyCode: String, periodType: HsTimePeriod): Single<Vault> {
        return requestWithAuthToken { marketKit.vaultSingle(address, currencyCode, periodType) }
    }
}
