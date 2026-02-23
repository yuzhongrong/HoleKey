package io.horizontalsystems.bankwallet.core.managers

import io.horizontalsystems.bankwallet.core.providers.AppConfigProvider
import io.horizontalsystems.bankwallet.entities.AppUpdateInfo
import io.horizontalsystems.core.ISystemInfoManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppUpdateManager(
    private val appConfigProvider: AppConfigProvider,
    private val systemInfoManager: ISystemInfoManager
) {
    private val api: AppUpdateApi by lazy {
        APIClient.retrofit("https://raw.githubusercontent.com", 30)
            .create(AppUpdateApi::class.java)
    }

    private val _updateState = MutableStateFlow<UpdateState>(UpdateState.Idle)
    val updateState: StateFlow<UpdateState> = _updateState.asStateFlow()

    private var cachedUpdateInfo: AppUpdateInfo? = null

    val updateInfo: AppUpdateInfo?
        get() = cachedUpdateInfo

    suspend fun checkForUpdate(): UpdateState {
        _updateState.value = UpdateState.Checking
        
        return try {
            val updateInfoUrl = appConfigProvider.appUpdateInfoUrl
            val updateInfo = api.getAppUpdateInfo(updateInfoUrl)
            cachedUpdateInfo = updateInfo
            
            val currentVersionCode = appConfigProvider.appBuild
            val hasUpdate = updateInfo.versionCode > currentVersionCode
            
            val state = if (hasUpdate) {
                UpdateState.UpdateAvailable(updateInfo)
            } else {
                UpdateState.NoUpdate
            }
            
            _updateState.value = state
            state
        } catch (e: Exception) {
            _updateState.value = UpdateState.Error(e.message ?: "Unknown error")
            UpdateState.Error(e.message ?: "Unknown error")
        }
    }

    fun reset() {
        _updateState.value = UpdateState.Idle
        cachedUpdateInfo = null
    }

    sealed class UpdateState {
        object Idle : UpdateState()
        object Checking : UpdateState()
        object NoUpdate : UpdateState()
        data class UpdateAvailable(val updateInfo: AppUpdateInfo) : UpdateState()
        data class Error(val message: String) : UpdateState()
    }
}
