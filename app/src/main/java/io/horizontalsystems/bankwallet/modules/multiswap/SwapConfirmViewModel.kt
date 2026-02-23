package io.horizontalsystems.bankwallet.modules.multiswap

import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import io.horizontalsystems.bankwallet.core.App
import io.horizontalsystems.bankwallet.core.HSCaution
import io.horizontalsystems.bankwallet.core.ViewModelUiState
import io.horizontalsystems.bankwallet.core.ethereum.CautionViewItem
import io.horizontalsystems.bankwallet.core.managers.CurrencyManager
import io.horizontalsystems.bankwallet.core.stats.StatEvent
import io.horizontalsystems.bankwallet.core.stats.StatPage
import io.horizontalsystems.bankwallet.core.stats.stat
import io.horizontalsystems.bankwallet.entities.Currency
import io.horizontalsystems.bankwallet.entities.CurrencyValue
import io.horizontalsystems.bankwallet.modules.multiswap.providers.IMultiSwapProvider
import io.horizontalsystems.bankwallet.modules.multiswap.providers.JupiterProvider
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.AbstractSendTransactionService
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.FeeType
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.SendTransactionServiceFactory
import io.horizontalsystems.bankwallet.modules.multiswap.sendtransaction.SendTransactionSettings
import io.horizontalsystems.bankwallet.modules.multiswap.ui.DataField
import io.horizontalsystems.bankwallet.modules.send.SendModule
import io.horizontalsystems.marketkit.models.Token
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.math.BigDecimal
import kotlin.coroutines.cancellation.CancellationException

class SwapConfirmViewModel(
    private val swapProvider: IMultiSwapProvider,
    private val swapQuote: ISwapQuote,
    private val swapSettings: Map<String, Any?>,
    private val currencyManager: CurrencyManager,
    private val fiatServiceIn: FiatService,
    private val fiatServiceOut: FiatService,
    private val fiatServiceOutMin: FiatService,
    val sendTransactionService: AbstractSendTransactionService,
    private val timerService: TimerService,
    private val priceImpactService: PriceImpactService
) : ViewModelUiState<SwapConfirmUiState>() {
    private var sendTransactionSettings: SendTransactionSettings? = null
    private val currency = currencyManager.baseCurrency
    private val tokenIn = swapQuote.tokenIn
    private val tokenOut = swapQuote.tokenOut
    private val amountIn = swapQuote.amountIn
    private var fiatAmountIn: BigDecimal? = null

    private var fiatAmountOut: BigDecimal? = null
    private var fiatAmountOutMin: BigDecimal? = null

    private var mevProtectionEnabled = false
    private var loading = true
    private var timerState = timerService.stateFlow.value
    private var sendTransactionState = sendTransactionService.stateFlow.value
    private var priceImpactState = priceImpactService.stateFlow.value

    private var amountOut: BigDecimal? = null
    private var amountOutMin: BigDecimal? = null
    private var quoteFields: List<DataField> = listOf()
    private var cautionViewItems: List<CautionViewItem> = listOf()
    private var fetchFinalQuoteJob: Job? = null
    private val mevProtectionAvailable = sendTransactionService.mevProtectionAvailable

    init {
        fiatServiceIn.setCurrency(currency)
        fiatServiceIn.setToken(tokenIn)
        fiatServiceIn.setAmount(amountIn)

        fiatServiceOut.setCurrency(currency)
        fiatServiceOut.setToken(tokenOut)
        fiatServiceOut.setAmount(amountOut)

        fiatServiceOutMin.setCurrency(currency)
        fiatServiceOutMin.setToken(tokenOut)
        fiatServiceOutMin.setAmount(amountOutMin)

        viewModelScope.launch {
            fiatServiceIn.stateFlow.collect {
                fiatAmountIn = it.fiatAmount
                emitState()
            }
        }

        viewModelScope.launch {
            fiatServiceOut.stateFlow.collect {
                fiatAmountOut = it.fiatAmount
                emitState()
            }
        }

        viewModelScope.launch {
            fiatServiceOutMin.stateFlow.collect {
                fiatAmountOutMin = it.fiatAmount
                emitState()
            }
        }

        viewModelScope.launch {
            sendTransactionService.sendTransactionSettingsFlow.collect {
                sendTransactionSettings = it

                fetchFinalQuote()
            }
        }

        viewModelScope.launch {
            sendTransactionService.stateFlow.collect { transactionState ->
                sendTransactionState = transactionState

                loading = transactionState.loading

                emitState()

                if (sendTransactionState.sendable) {
                    timerService.start(10)
                }
            }
        }

        viewModelScope.launch {
            timerService.stateFlow.collect {
                timerState = it

                emitState()
            }
        }

        viewModelScope.launch {
            priceImpactService.stateFlow.collect {
                handleUpdatedPriceImpactState(it)
            }
        }

        sendTransactionService.start(viewModelScope)

        fetchFinalQuote()
    }

    private fun handleUpdatedPriceImpactState(priceImpactState: PriceImpactService.State) {
        this.priceImpactState = priceImpactState

        emitState()
    }

    override fun createState(): SwapConfirmUiState {
        var cautions = sendTransactionState.cautions

        if (cautions.isEmpty()) {
            priceImpactState.priceImpactCaution?.let { hsCaution ->
                cautions = listOf(hsCaution.toCautionViewItem())
            }

            cautions += cautionViewItems
        }

        return SwapConfirmUiState(
            expiresIn = timerState.remaining,
            expired = timerState.timeout,
            loading = loading,
            tokenIn = tokenIn,
            tokenOut = tokenOut,
            amountIn = amountIn,
            amountOut = amountOut,
            amountOutMin = amountOutMin,
            fiatAmountIn = fiatAmountIn,
            fiatAmountOut = fiatAmountOut,
            fiatAmountOutMin = fiatAmountOutMin,
            currency = currency,
            networkFee = sendTransactionState.networkFee,
            extraFees = sendTransactionState.extraFees,
            cautions = cautions,
            validQuote = sendTransactionState.sendable,
            priceImpact = priceImpactState.priceImpact,
            priceImpactLevel = priceImpactState.priceImpactLevel,
            quoteFields = quoteFields,
            transactionFields = sendTransactionState.fields,
            hasSettings = sendTransactionService.hasSettings,
            mevProtectionAvailable = mevProtectionAvailable,
            mevProtectionEnabled = mevProtectionEnabled,
        )
    }

    override fun onCleared() {
        timerService.stop()
    }

    fun refresh() {
        loading = true
        emitState()

        sendTransactionService.refreshUuid()
        fetchFinalQuote()

        stat(page = StatPage.SwapConfirmation, event = StatEvent.Refresh)
    }

    private fun fetchFinalQuote() {
        fetchFinalQuoteJob?.cancel()
        fetchFinalQuoteJob = viewModelScope.launch(Dispatchers.Default) {
            try {
                android.util.Log.d("SwapConfirmViewModel", "==================== fetchFinalQuote START ====================")
                android.util.Log.d("SwapConfirmViewModel", "tokenIn: ${tokenIn.coin.code}, tokenOut: ${tokenOut.coin.code}")
                android.util.Log.d("SwapConfirmViewModel", "amountIn: $amountIn")
                android.util.Log.d("SwapConfirmViewModel", "swapProvider: ${swapProvider.title}")
                android.util.Log.d("SwapConfirmViewModel", "Calling swapProvider.fetchFinalQuote()...")
                
                val finalQuote = swapProvider.fetchFinalQuote(tokenIn, tokenOut, amountIn, swapSettings, sendTransactionSettings, swapQuote)

                ensureActive()

                android.util.Log.d("SwapConfirmViewModel", "✅ fetchFinalQuote completed successfully")
                android.util.Log.d("SwapConfirmViewModel", "amountOut: ${finalQuote.amountOut}")
                android.util.Log.d("SwapConfirmViewModel", "amountOutMin: ${finalQuote.amountOutMin}")
                android.util.Log.d("SwapConfirmViewModel", "Setting transaction data...")
                
                amountOut = finalQuote.amountOut
                amountOutMin = finalQuote.amountOutMin
                quoteFields = finalQuote.fields
                cautionViewItems = finalQuote.cautions.map(HSCaution::toCautionViewItem)
                emitState()

                fiatServiceOut.setAmount(amountOut)
                fiatServiceOutMin.setAmount(amountOutMin)
                sendTransactionService.setSendTransactionData(finalQuote.sendTransactionData)

                priceImpactService.setPriceImpact(finalQuote.priceImpact, swapProvider.title)
                
                android.util.Log.d("SwapConfirmViewModel", "==================== fetchFinalQuote SUCCESS ====================")
            } catch (e: CancellationException) {
                android.util.Log.w("SwapConfirmViewModel", "fetchFinalQuote cancelled")
            } catch (t: Throwable) {
                android.util.Log.e("SwapConfirmViewModel", "==================== fetchFinalQuote ERROR ====================", t)
                android.util.Log.e("SwapConfirmViewModel", "❌ Exception type: ${t::class.java.name}")
                android.util.Log.e("SwapConfirmViewModel", "❌ Exception message: ${t.message}")
                android.util.Log.e("SwapConfirmViewModel", "❌ Exception cause: ${t.cause?.message}")
                android.util.Log.e("SwapConfirmViewModel", "Stack trace:")
                t.stackTrace?.take(10)?.forEach {
                    android.util.Log.e("SwapConfirmViewModel", "  at $it")
                }
            }
        }
    }

    suspend fun swap() = withContext(Dispatchers.Default) {
        android.util.Log.d("SwapConfirmViewModel", "==================== swap() CALLED ====================")
        android.util.Log.d("SwapConfirmViewModel", "tokenIn: ${tokenIn.coin.code}, tokenOut: ${tokenOut.coin.code}")
        android.util.Log.d("SwapConfirmViewModel", "amountIn: $amountIn")
        android.util.Log.d("SwapConfirmViewModel", "amountOut: $amountOut")
        android.util.Log.d("SwapConfirmViewModel", "sendTransactionService.sendable: ${sendTransactionState.sendable}")
        
        // Clear Jupiter cache and re-fetch fresh quote before sending to avoid blockhash expiration
        if (swapProvider.id == "jupiter") {
            try {
                android.util.Log.d("SwapConfirmViewModel", "[Blockhash] Clearing Jupiter cache and fetching fresh quote...")
                (swapProvider as? JupiterProvider)?.clearCache()
                
                // Re-fetch final quote with fresh blockhash
                val freshFinalQuote = swapProvider.fetchFinalQuote(tokenIn, tokenOut, amountIn, swapSettings, sendTransactionSettings, swapQuote)
                
                android.util.Log.d("SwapConfirmViewModel", "[Blockhash] ✅ Fresh quote obtained, updating transaction data...")
                sendTransactionService.setSendTransactionData(freshFinalQuote.sendTransactionData)
            } catch (e: Exception) {
                android.util.Log.e("SwapConfirmViewModel", "[Blockhash] ❌ Failed to refresh quote: ${e.message}", e)
                throw e
            }
        }
        
        android.util.Log.d("SwapConfirmViewModel", "Calling sendTransactionService.sendTransaction(mevProtectionEnabled=$mevProtectionEnabled)...")
        
        try {
            stat(page = StatPage.SwapConfirmation, event = StatEvent.Send)

            val result = sendTransactionService.sendTransaction(mevProtectionEnabled)
            
            android.util.Log.d("SwapConfirmViewModel", "✅ swap() SUCCESS")
            android.util.Log.d("SwapConfirmViewModel", "Transaction result: $result")
            result
        } catch (e: Exception) {
            android.util.Log.e("SwapConfirmViewModel", "==================== swap() FAILED ====================", e)
            android.util.Log.e("SwapConfirmViewModel", "❌ Exception type: ${e::class.java.name}")
            android.util.Log.e("SwapConfirmViewModel", "❌ Exception message: ${e.message}")
            e.stackTrace?.take(10)?.forEach {
                android.util.Log.e("SwapConfirmViewModel", "  at $it")
            }
            throw e
        }
    }

    fun toggleMevProtection(enabled: Boolean) {
        mevProtectionEnabled = enabled

        emitState()
    }

    companion object {
        fun init(quote: SwapProviderQuote, settings: Map<String, Any?>): CreationExtras.() -> SwapConfirmViewModel = {
            val sendTransactionService = SendTransactionServiceFactory.create(quote.tokenIn)

            SwapConfirmViewModel(
                quote.provider,
                quote.swapQuote,
                settings,
                App.currencyManager,
                FiatService(App.marketKit),
                FiatService(App.marketKit),
                FiatService(App.marketKit),
                sendTransactionService,
                TimerService(),
                PriceImpactService()
            )
        }
    }
}


data class SwapConfirmUiState(
    val expiresIn: Long?,
    val expired: Boolean,
    val loading: Boolean,
    val tokenIn: Token,
    val tokenOut: Token,
    val amountIn: BigDecimal,
    val amountOut: BigDecimal?,
    val amountOutMin: BigDecimal?,
    val fiatAmountIn: BigDecimal?,
    val fiatAmountOut: BigDecimal?,
    val fiatAmountOutMin: BigDecimal?,
    val currency: Currency,
    val networkFee: SendModule.AmountData?,
    val cautions: List<CautionViewItem>,
    val validQuote: Boolean,
    val priceImpact: BigDecimal?,
    val priceImpactLevel: PriceImpactLevel?,
    val quoteFields: List<DataField>,
    val transactionFields: List<DataField>,
    val extraFees: Map<FeeType, SendModule.AmountData>,
    val hasSettings: Boolean,
    val mevProtectionAvailable: Boolean,
    val mevProtectionEnabled: Boolean,
) {
    val totalFee by lazy {
        val networkFiatValue = networkFee?.secondary  ?: return@lazy null
        val networkFee = networkFiatValue.value
        val extraFeeValues = extraFees.mapNotNull { it.value.secondary?.value }
        if (extraFeeValues.isEmpty()) return@lazy null
        val totalValue = networkFee + extraFeeValues.sumOf { it }

        CurrencyValue(
            networkFiatValue.currencyValue.currency,
            totalValue
        )
    }
}
