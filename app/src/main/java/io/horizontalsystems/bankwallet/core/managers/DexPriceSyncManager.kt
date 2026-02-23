package io.horizontalsystems.bankwallet.core.managers

import io.horizontalsystems.bankwallet.core.storage.TokenPriceDao
import io.horizontalsystems.bankwallet.entities.TokenPriceRecord
import io.horizontalsystems.bankwallet.entities.Wallet
import io.horizontalsystems.dexscreener.DexScreenerService
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.marketkit.models.CoinPrice
import io.horizontalsystems.marketkit.models.TokenType
import io.reactivex.Observable
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers
import io.reactivex.subjects.PublishSubject
import java.math.BigDecimal
import java.util.concurrent.TimeUnit

class DexPriceSyncManager(
    private val dexScreenerService: DexScreenerService,
    private val tokenPriceDao: TokenPriceDao
) {
    val priceUpdateSubject = PublishSubject.create<Unit>()

    private var currentWallets: List<Wallet> = emptyList()
    private val disposables = CompositeDisposable()

    // BlockchainType → DexScreener chainId
    private fun blockchainTypeToDexChainId(blockchainType: BlockchainType): String? = when (blockchainType) {
        BlockchainType.Ethereum -> "ethereum"
        BlockchainType.BinanceSmartChain -> "bsc"
        BlockchainType.Solana -> "solana"
        BlockchainType.Polygon -> "polygon"
        BlockchainType.Base -> "base"
        BlockchainType.ArbitrumOne -> "arbitrum"
        BlockchainType.Optimism -> "optimism"
        BlockchainType.Avalanche -> "avalanche"
        BlockchainType.Fantom -> "fantom"
        BlockchainType.Gnosis -> "gnosischain"
        BlockchainType.Bitcoin -> "ethereum"        // via WBTC on Ethereum
        BlockchainType.Litecoin -> "ethereum"       // via LTCETH proxy
        else -> null
    }

    // Native token → wrapped address on DEX
    private fun nativeWrappedAddress(blockchainType: BlockchainType): String? = when (blockchainType) {
        BlockchainType.Ethereum -> "0xC02aaA39b223FE8D0A0e5C4F27eAD9083C756Cc2"       // WETH
        BlockchainType.BinanceSmartChain -> "0xbb4CdB9CBd36B01bD1cBaEBF2De08d9173bc095c" // WBNB
        BlockchainType.Solana -> "So11111111111111111111111111111111111111112"             // WSOL
        BlockchainType.Polygon -> "0x0d500B1d8E8eF31E21C99d1Db9A6444d3ADf1270"           // WMATIC
        BlockchainType.Avalanche -> "0xB31f66AA3C1e785363F0875A1B74E27b85FD66c7"         // WAVAX
        BlockchainType.ArbitrumOne -> "0x82aF49447D8a07e3bd95BD0d56f35241523fBab1"       // WETH on Arb
        BlockchainType.Optimism -> "0x4200000000000000000000000000000000000006"           // WETH on OP
        BlockchainType.Base -> "0x4200000000000000000000000000000000000006"               // WETH on Base
        BlockchainType.Fantom -> "0x21be370D5312f44cB42ce377BC9b8a0cEF1A4C83"            // WFTM
        BlockchainType.Gnosis -> "0xe91D153E0b41518A2Ce8Dd3D7944Fa863463a97d"            // WXDAI
        BlockchainType.Bitcoin -> "0x2260FAC5E5542a773Aa44fBCfeDf7C193bc2C599"           // WBTC on Ethereum
        else -> null
    }

    // Wallet → (chainId, address) for DexScreener query
    private data class DexQuery(val coinUid: String, val chainId: String, val address: String, val isNative: Boolean = false)

    private fun walletToDexQuery(wallet: Wallet): DexQuery? {
        val blockchainType = wallet.token.blockchainType
        val chainId = blockchainTypeToDexChainId(blockchainType)
        if (chainId == null) {
            println("[TokenPrice] Skipping ${wallet.coin.code}: blockchain ${blockchainType} not supported")
            return null
        }
        return when (val type = wallet.token.type) {
            is TokenType.Eip20 -> DexQuery(wallet.coin.uid, chainId, type.address)
            is TokenType.Spl -> DexQuery(wallet.coin.uid, chainId, type.address)
            is TokenType.Native, is TokenType.Derived -> {
                val wrapped = nativeWrappedAddress(blockchainType)
                if (wrapped == null) {
                    println("[TokenPrice] Skipping ${wallet.coin.code}: no wrapped address for ${blockchainType}")
                    return null
                }
                DexQuery(wallet.coin.uid, chainId, wrapped, isNative = true)
            }
            else -> {
                println("[TokenPrice] Skipping ${wallet.coin.code}: token type ${type} not supported")
                null
            }
        }
    }

    private fun isNativeQuery(query: DexQuery) = query.isNative

    fun insertDefaultPrice(coinUid: String, currencyCode: String = "USD") {
        val existing = tokenPriceDao.getPrice(coinUid, currencyCode)
        if (existing == null) {
            tokenPriceDao.insert(
                TokenPriceRecord(
                    coinUid = coinUid,
                    currencyCode = currencyCode,
                    value = "0",
                    diff24h = null,
                    timestamp = System.currentTimeMillis() / 1000
                )
            )
            println("[TokenPrice] Inserted default price for $coinUid")
        }
    }

    fun setWalletsAndSync(wallets: List<Wallet>) {
        currentWallets = wallets

        // Insert default prices for new wallets
        wallets.forEach { wallet ->
            insertDefaultPrice(wallet.coin.uid)
        }

        sync()
    }

    fun sync() {
        val wallets = currentWallets
        if (wallets.isEmpty()) return

        println("[TokenPrice] Syncing ${wallets.size} wallets: ${wallets.map { "${it.coin.code} (${it.token.blockchainType})" }}")

        // Build DexQuery list from wallets
        val queries = wallets.mapNotNull { walletToDexQuery(it) }
        if (queries.isEmpty()) {
            println("[TokenPrice] No queryable tokens found")
            return
        }

        // Map: lowercase address → coinUid (for result lookup)
        val addressToCoinUid = mutableMapOf<String, String>()
        // Group by chainId
        val tokensByChain = mutableMapOf<String, MutableList<String>>()

        queries.forEach { query ->
            val lowerAddress = query.address.lowercase()
            addressToCoinUid[lowerAddress] = query.coinUid
            tokensByChain.getOrPut(query.chainId) { mutableListOf() }.add(query.address)
        }

        println("[TokenPrice] Starting DexScreener sync: ${tokensByChain.keys}")

        // Batch by chain, max 30 addresses per request (DexScreener API limit).
        // Native wrapped tokens (WSOL/WETH/etc.) are queried separately so their
        // massive pair count doesn't crowd out small tokens in the response.
        val nativeAddresses = queries.filter { isNativeQuery(it) }.map { it.address }.toSet()

        val observables = tokensByChain.flatMap { (chainId, addresses) ->
            // Split native and non-native addresses into separate batches
            val native = addresses.filter { nativeAddresses.contains(it) }
            val nonNative = addresses.filter { !nativeAddresses.contains(it) }

            val batches = mutableListOf<List<String>>()
            if (native.isNotEmpty()) batches.add(native)
            nonNative.chunked(30).forEach { batches.add(it) }

            batches.map { batch ->
                dexScreenerService.getPricesWithChange(chainId, batch)
                    .toObservable()
                    .retryWhen { errors ->
                        errors.zipWith(Observable.range(1, 2)) { _, i -> i }
                            .flatMap { i ->
                                println("[TokenPrice] Retrying batch for $chainId (attempt $i)...")
                                Observable.timer(i * 1L, TimeUnit.SECONDS)
                            }
                    }
                    .onErrorReturn {
                        println("[TokenPrice] Batch failed for $chainId: ${it.message}")
                        emptyMap()
                    }
                    .subscribeOn(Schedulers.io())
            }
        }

        disposables.add(
            Observable.zip(observables) { it }
                .timeout(15, TimeUnit.SECONDS)
                .subscribe({ allPricesMaps ->
                    val combinedPrices = mutableMapOf<String, io.horizontalsystems.dexscreener.TokenPriceData>()
                    @Suppress("UNCHECKED_CAST")
                    (allPricesMaps as Array<*>).forEach {
                        (it as? Map<String, io.horizontalsystems.dexscreener.TokenPriceData>)?.let { map ->
                            combinedPrices.putAll(map)
                        }
                    }

                    println("[TokenPrice] Combined prices from DexScreener: ${combinedPrices.size} tokens")

                    val now = System.currentTimeMillis() / 1000
                    val records = mutableListOf<TokenPriceRecord>()

                    addressToCoinUid.forEach { (lowerAddress, coinUid) ->
                        val priceData = combinedPrices[lowerAddress]
                        if (priceData != null) {
                            records.add(
                                TokenPriceRecord(
                                    coinUid = coinUid,
                                    currencyCode = "USD",
                                    value = priceData.priceUsd,
                                    diff24h = priceData.priceChange24h?.toString(),
                                    timestamp = now
                                )
                            )
                            println("[TokenPrice] Price for $coinUid: ${priceData.priceUsd} USD, 24h: ${priceData.priceChange24h}%")
                        } else {
                            println("[TokenPrice] No price found for $coinUid (address: $lowerAddress)")
                        }
                    }

                    if (records.isNotEmpty()) {
                        tokenPriceDao.insertAll(records)
                    }

                    priceUpdateSubject.onNext(Unit)
                    println("[TokenPrice] Sync completed: ${records.size}/${addressToCoinUid.size} tokens updated")
                }, { error ->
                    println("[TokenPrice] Sync failed: ${error.message}")
                })
        )
    }

    fun coinPrice(coinUid: String, currencyCode: String): CoinPrice? {
        val record = tokenPriceDao.getPrice(coinUid, currencyCode) ?: return null
        return recordToCoinPrice(record)
    }

    fun coinPriceMap(coinUids: List<String>, currencyCode: String): Map<String, CoinPrice> {
        if (coinUids.isEmpty()) return emptyMap()
        return tokenPriceDao.getPrices(coinUids, currencyCode)
            .associate { it.coinUid to recordToCoinPrice(it) }
    }

    private fun recordToCoinPrice(record: TokenPriceRecord): CoinPrice {
        val value = try { BigDecimal(record.value) } catch (_: Exception) { BigDecimal.ZERO }
        val diff = record.diff24h?.let {
            try { BigDecimal(it) } catch (_: Exception) { null }
        }
        return CoinPrice(
            record.coinUid,
            record.currencyCode,
            value,
            diff,
            diff,
            record.timestamp
        )
    }
}
