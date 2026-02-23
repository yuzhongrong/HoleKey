package io.horizontalsystems.bankwallet.modules.addtoken

import io.horizontalsystems.bankwallet.core.App
import io.horizontalsystems.bankwallet.core.IAccountManager
import io.horizontalsystems.bankwallet.core.ICoinManager
import io.horizontalsystems.bankwallet.core.IWalletManager
import io.horizontalsystems.bankwallet.core.managers.MarketKitWrapper
import io.horizontalsystems.bankwallet.core.order
import io.horizontalsystems.bankwallet.core.stats.StatEvent
import io.horizontalsystems.bankwallet.core.stats.StatPage
import io.horizontalsystems.bankwallet.core.stats.stat
import io.horizontalsystems.bankwallet.entities.Wallet
import io.horizontalsystems.marketkit.models.Blockchain
import io.horizontalsystems.marketkit.models.BlockchainType
import io.horizontalsystems.marketkit.models.Token
import io.horizontalsystems.marketkit.models.TokenType

class AddTokenService(
        private val coinManager: ICoinManager,
        private val walletManager: IWalletManager,
        private val accountManager: IAccountManager,
        private val marketKit: MarketKitWrapper,
) {

    private val blockchainTypes =
            listOf(
                    BlockchainType.Ethereum,
                    BlockchainType.BinanceSmartChain,
                    BlockchainType.Tron,
                    BlockchainType.Ton,
                    BlockchainType.Polygon,
                    BlockchainType.Avalanche,
                    BlockchainType.Gnosis,
                    BlockchainType.Fantom,
                    BlockchainType.ArbitrumOne,
                    BlockchainType.Optimism,
                    BlockchainType.Base,
                    BlockchainType.ZkSync,
                    BlockchainType.Solana
            )

    val blockchains =
            marketKit.blockchains(blockchainTypes.map { it.uid }).sortedBy { it.type.order }

    val accountType = accountManager.activeAccount?.type

    suspend fun tokenInfo(blockchain: Blockchain, reference: String): TokenInfo? {
        println(
                "[AddToken] tokenInfo called for blockchain ${blockchain.name}, reference: $reference"
        )
        if (reference.isEmpty()) return null

        val blockchainService =
                when (blockchain.type) {
                    BlockchainType.Tron -> {
                        AddTronTokenBlockchainService.getInstance(blockchain)
                    }
                    BlockchainType.Ton -> {
                        AddTonTokenBlockchainService(blockchain)
                    }
                    BlockchainType.Solana -> {
                        AddSolanaTokenBlockchainService.getInstance(blockchain)
                    }
                    else -> AddEvmTokenBlockchainService.getInstance(blockchain)
                }

        if (!blockchainService.isValid(reference)) {
            println("[AddToken] reference is NOT valid")
            throw TokenError.InvalidReference
        }

        val tokenQuery = blockchainService.tokenQuery(reference)
        println("[AddToken] tokenQuery: ${tokenQuery.id}")
        val token = coinManager.getToken(tokenQuery)

        if (token != null && token.type !is TokenType.Unsupported) {
            println("[AddToken] token found in coinManager: ${token.coin.name}")
            // Check if token is already ENABLED by user (in activeWallets), not just in MarketKit
            val alreadyEnabled =
                    walletManager.activeWallets.any { it.token.tokenQuery == tokenQuery }
            return TokenInfo(token, alreadyEnabled)
        }

        println("[AddToken] token NOT found in coinManager, trying blockchainService.token")
        try {
            val customToken = blockchainService.token(reference)
            if (customToken.coin.name == "Unknown") {
                println(
                        "[AddToken] token found via blockchainService but name is Unknown, trying DexScreener for better info"
                )
                val fallbackToken =
                        marketKit.tokens(reference).find { it.blockchain.type == blockchain.type }
                if (fallbackToken != null) {
                    println(
                            "[AddToken] found better token info via DexScreener: ${fallbackToken.coin.name}"
                    )
                    // Use DexScreener's name/symbol but KEEP the decimals from blockchainService if
                    // they are correct
                    return TokenInfo(
                            Token(
                                    coin = fallbackToken.coin,
                                    blockchain = fallbackToken.blockchain,
                                    type = fallbackToken.type,
                                    decimals = customToken.decimals // Use the one from
                                    // RPC/BlockchainService
                                    ),
                            false
                    )
                } else {
                    // DexScreener 也查不到，说明这是无效地址或所有数据源都不可用
                    println(
                            "[AddToken] DexScreener also failed to find token, cannot add Unknown token"
                    )
                    throw TokenError.NotFound
                }
            }
            println("[AddToken] token found via blockchainService: ${customToken.coin.name}")
            return TokenInfo(customToken, false)
        } catch (e: Throwable) {
            println(
                    "[AddToken] blockchainService.token failed, trying DexScreener fallback: ${e.message}"
            )

            // DexScreener Fallback
            val fallbackToken =
                    marketKit.tokens(reference).find { it.blockchain.type == blockchain.type }
            if (fallbackToken != null) {
                println(
                        "[AddToken] token found via DexScreener fallback: ${fallbackToken.coin.name}"
                )
                return TokenInfo(fallbackToken, false)
            }

            println("[AddToken] DexScreener fallback also failed")
            throw TokenError.NotFound
        }
    }

    fun addToken(token: TokenInfo) {
        println(
                "[AddToken] Adding token: ${token.token.coin.name}, image: ${token.token.coin.image}"
        )
        val account = accountManager.activeAccount ?: return
        val wallet = Wallet(token.token, account)
        walletManager.save(listOf(wallet))

        // Insert default price $0.00 into Room
        App.dexPriceSyncManager.insertDefaultPrice(token.token.coin.uid)

        stat(page = StatPage.AddToken, event = StatEvent.AddToken(token.token))
    }

    sealed class TokenError : Exception() {
        object InvalidReference : TokenError()
        object NotFound : TokenError()
    }

    data class TokenInfo(
            val token: Token,
            val inCoinList: Boolean,
    )
}
