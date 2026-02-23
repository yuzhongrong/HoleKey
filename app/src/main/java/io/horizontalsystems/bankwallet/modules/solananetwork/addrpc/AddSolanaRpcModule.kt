package io.horizontalsystems.bankwallet.modules.solananetwork.addrpc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import io.horizontalsystems.bankwallet.core.App

object AddSolanaRpcModule {

    class Factory : ViewModelProvider.Factory {

        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AddSolanaRpcViewModel(App.solanaRpcSourceManager) as T
        }
    }

}
