package io.horizontalsystems.bankwallet.modules.settings.about

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.horizontalsystems.bankwallet.R
import io.horizontalsystems.bankwallet.core.ITermsManager
import io.horizontalsystems.bankwallet.core.managers.AppUpdateManager
import io.horizontalsystems.bankwallet.core.providers.AppConfigProvider
import io.horizontalsystems.bankwallet.core.providers.Translator
import io.horizontalsystems.core.ISystemInfoManager
import kotlinx.coroutines.launch

class AboutViewModel(
    private val appConfigProvider: AppConfigProvider,
    private val termsManager: ITermsManager,
    private val systemInfoManager: ISystemInfoManager,
    private val appUpdateManager: AppUpdateManager
) : ViewModel() {

    val githubLink = appConfigProvider.appGithubLink
    val appWebPageLink = appConfigProvider.appWebPageLink
    val appVersion: String
        get() {
            var appVersion = systemInfoManager.appVersion
            if (Translator.getString(R.string.is_release) == "false") {
                appVersion += " (${appConfigProvider.appBuild})"
            }

            return appVersion
        }

    var termsShowAlert by mutableStateOf(!termsManager.allTermsAccepted)
        private set

    var updateState by mutableStateOf<AppUpdateManager.UpdateState>(AppUpdateManager.UpdateState.Idle)
        private set

    var downloadProgress by mutableStateOf<Long?>(null)
        private set

    init {
        viewModelScope.launch {
            termsManager.termsAcceptedSharedFlow.collect {
                termsShowAlert = !it
            }
        }
        viewModelScope.launch {
            appUpdateManager.updateState.collect { state ->
                updateState = state
            }
        }
    }

    fun checkForUpdate() {
        viewModelScope.launch {
            appUpdateManager.checkForUpdate()
        }
    }

    fun downloadUpdate(context: Context): Long? {
        val updateInfo = appUpdateManager.updateInfo ?: return null
        val downloadUrl = updateInfo.downloadUrl
        
        return try {
            val downloadManager = context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            val request = DownloadManager.Request(Uri.parse(downloadUrl))
                .setTitle("HoleKey Wallet ${updateInfo.version}")
                .setDescription("Downloading update...")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                .setDestinationInExternalFilesDir(context, Environment.DIRECTORY_DOWNLOADS, "holekey-wallet-${updateInfo.version}.apk")
                .setAllowedOverMetered(true)
                .setAllowedOverRoaming(true)
            
            downloadManager.enqueue(request)
        } catch (e: Exception) {
            null
        }
    }

}
