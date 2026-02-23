package io.horizontalsystems.bankwallet.modules.solananetwork.addrpc

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import io.horizontalsystems.bankwallet.R
import io.horizontalsystems.bankwallet.core.Caution
import io.horizontalsystems.bankwallet.core.managers.SolanaRpcSourceManager
import io.horizontalsystems.bankwallet.core.providers.Translator
import io.horizontalsystems.bankwallet.core.stats.StatEvent
import io.horizontalsystems.bankwallet.core.stats.StatPage
import io.horizontalsystems.bankwallet.core.stats.stat
import java.net.MalformedURLException
import java.net.URL

class AddSolanaRpcViewModel(
    private val solanaRpcSourceManager: SolanaRpcSourceManager
) : ViewModel() {

    private var name = ""
    private var rpcUrl = ""
    private var auth: String? = null
    private var nameCaution: Caution? = null
    private var rpcUrlCaution: Caution? = null

    var viewState by mutableStateOf(AddSolanaRpcViewState())
        private set

    fun onEnterName(enteredName: String) {
        nameCaution = null
        name = enteredName.trim()
        syncState()
    }

    fun onEnterRpcUrl(enteredUrl: String) {
        rpcUrlCaution = null
        rpcUrl = enteredUrl.trim()
        syncState()
    }

    fun onEnterBasicAuth(basicAuth: String) {
        auth = basicAuth.trim().ifBlank { null }
    }

    fun onScreenClose() {
        viewState = AddSolanaRpcViewState()
    }

    fun onAddClick() {
        // 验证名称
        if (name.isBlank()) {
            nameCaution = Caution(Translator.getString(R.string.AddSolanaRpc_Error_EmptyName), Caution.Type.Error)
            syncState()
            return
        }

        // 验证 RPC URL
        val httpUrl: String
        val websocketUrl: String
        
        try {
            val uri = URL(rpcUrl)
            val hasRequiredProtocol = listOf("https", "wss").contains(uri.protocol)
            if (!hasRequiredProtocol) {
                throw MalformedURLException()
            }
            
            // 根据输入的协议生成 HTTP 和 WebSocket URL
            httpUrl = if (uri.protocol == "wss") {
                rpcUrl.replaceFirst("wss://", "https://")
            } else {
                rpcUrl
            }
            
            websocketUrl = if (uri.protocol == "https") {
                rpcUrl.replaceFirst("https://", "wss://")
            } else {
                rpcUrl
            }
        } catch (e: Throwable) {
            rpcUrlCaution = Caution(Translator.getString(R.string.AddEvmSyncSource_Error_InvalidUrl), Caution.Type.Error)
            syncState()
            return
        }

        // 检查是否已存在同名的 RPC
        val existingSources = solanaRpcSourceManager.allRpcSources
        if (existingSources.any { it.name == name }) {
            nameCaution = Caution(Translator.getString(R.string.AddSolanaRpc_Warning_NameExists), Caution.Type.Warning)
            syncState()
            return
        }

        // 添加自定义 RPC
        val success = solanaRpcSourceManager.addCustomRpcSource(
            name = name,
            httpUrl = httpUrl,
            websocketUrl = websocketUrl,
            syncInterval = 15000L
        )

        if (success) {
            viewState = AddSolanaRpcViewState(closeScreen = true)

            stat(
                page = StatPage.BlockchainSettingsEvm,
                event = StatEvent.AddEvmSource("solana")
            )
        } else {
            nameCaution = Caution(Translator.getString(R.string.AddSolanaRpc_Error_AddFailed), Caution.Type.Error)
            syncState()
        }
    }

    private fun syncState() {
        viewState = AddSolanaRpcViewState(
            nameCaution = nameCaution,
            rpcUrlCaution = rpcUrlCaution
        )
    }
}

data class AddSolanaRpcViewState(
    val nameCaution: Caution? = null,
    val rpcUrlCaution: Caution? = null,
    val closeScreen: Boolean = false
)
