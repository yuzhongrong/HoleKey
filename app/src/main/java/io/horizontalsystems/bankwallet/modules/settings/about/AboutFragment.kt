package io.horizontalsystems.bankwallet.modules.settings.about

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.ui.draw.clip
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import io.horizontalsystems.bankwallet.R
import io.horizontalsystems.bankwallet.core.BaseComposeFragment
import io.horizontalsystems.bankwallet.core.composablePage
import io.horizontalsystems.bankwallet.core.composablePopup
import io.horizontalsystems.bankwallet.core.managers.AppUpdateManager
import io.horizontalsystems.bankwallet.core.stats.StatEvent
import io.horizontalsystems.bankwallet.core.stats.StatPage
import io.horizontalsystems.bankwallet.core.stats.stat
import io.horizontalsystems.bankwallet.modules.releasenotes.ReleaseNotesScreen
import io.horizontalsystems.bankwallet.modules.settings.appstatus.AppStatusScreen
import io.horizontalsystems.bankwallet.modules.settings.main.HsSettingCell
import io.horizontalsystems.bankwallet.modules.settings.terms.TermsScreen
import io.horizontalsystems.bankwallet.ui.compose.ComposeAppTheme
import io.horizontalsystems.bankwallet.ui.compose.components.ButtonPrimaryTransparent
import io.horizontalsystems.bankwallet.ui.compose.components.ButtonPrimaryYellow
import io.horizontalsystems.bankwallet.ui.compose.components.CellUniversalLawrenceSection
import io.horizontalsystems.bankwallet.ui.compose.components.RowUniversal
import io.horizontalsystems.bankwallet.ui.compose.components.TextImportantWarning
import io.horizontalsystems.bankwallet.ui.compose.components.VSpacer
import io.horizontalsystems.bankwallet.ui.compose.components.body_jacob
import io.horizontalsystems.bankwallet.ui.compose.components.body_leah
import io.horizontalsystems.bankwallet.ui.compose.components.caption_grey
import io.horizontalsystems.bankwallet.ui.compose.components.subhead1_grey
import io.horizontalsystems.bankwallet.ui.compose.components.subhead2_grey
import io.horizontalsystems.bankwallet.ui.helpers.LinkHelper
import io.horizontalsystems.bankwallet.uiv3.components.HSScaffold

class AboutFragment : BaseComposeFragment() {

    @Composable
    override fun GetContent(navController: NavController) {
        AboutNavHost(navController)
    }

}

private const val AboutPage = "about"
private const val ReleaseNotesPage = "release_notes"
private const val AppStatusPage = "app_status"
private const val TermsPage = "terms"

@Composable
private fun AboutNavHost(fragmentNavController: NavController) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AboutPage,
    ) {
        composable(AboutPage) {
            AboutScreen(
                navController,
                { fragmentNavController.popBackStack() }
            )
        }
        composablePage(ReleaseNotesPage) {
            ReleaseNotesScreen(false, { navController.popBackStack() })
        }
        composablePage(AppStatusPage) { AppStatusScreen(navController) }
        composablePopup(TermsPage) { TermsScreen(navController) }
    }
}

@Composable
private fun AboutScreen(
    navController: NavController,
    onBackPress: () -> Unit,
    aboutViewModel: AboutViewModel = viewModel(factory = AboutModule.Factory()),
) {
    HSScaffold(
        title = stringResource(R.string.SettingsAboutApp_Title),
        onBack = onBackPress,
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            VSpacer(12.dp)
            SettingSections(aboutViewModel, navController)
            VSpacer(36.dp)
        }
    }
}

@Composable
private fun SettingSections(
    viewModel: AboutViewModel,
    navController: NavController
) {

    val context = LocalContext.current
    var showUpdateDialog by remember { mutableStateOf(false) }

    CellUniversalLawrenceSection(
        listOf {
            AppVersionCell(
                appVersion = viewModel.appVersion,
                updateState = viewModel.updateState,
                onClick = {
                    viewModel.checkForUpdate()
                }
            )
        }
    )

    // Show update status section if checking or has update
    when (val state = viewModel.updateState) {
        is AppUpdateManager.UpdateState.Checking -> {
            VSpacer(12.dp)
            caption_grey(
                text = stringResource(R.string.SettingsAboutApp_CheckingForUpdate),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        is AppUpdateManager.UpdateState.UpdateAvailable -> {
            VSpacer(12.dp)
            CellUniversalLawrenceSection(
                listOf {
                    RowUniversal(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        onClick = {
                            showUpdateDialog = true
                        }
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            body_jacob(
                                text = stringResource(R.string.SettingsAboutApp_NewVersionAvailable, state.updateInfo.version)
                            )
                            subhead2_grey(
                                text = stringResource(R.string.SettingsAboutApp_TapToDownload),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            )
        }
        is AppUpdateManager.UpdateState.NoUpdate -> {
            VSpacer(12.dp)
            caption_grey(
                text = stringResource(R.string.SettingsAboutApp_UpToDate),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        is AppUpdateManager.UpdateState.Error -> {
            VSpacer(12.dp)
            caption_grey(
                text = stringResource(R.string.SettingsAboutApp_UpdateCheckError, state.message),
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        else -> {}
    }

    Spacer(Modifier.height(32.dp))

    CellUniversalLawrenceSection(
        listOf({
            HsSettingCell(
                R.string.Settings_AppStatus,
                R.drawable.ic_app_status,
                onClick = {
                    navController.navigate(AppStatusPage)

                    stat(page = StatPage.AboutApp, event = StatEvent.Open(StatPage.AppStatus))
                }
            )
        }, {
            HsSettingCell(
                R.string.Settings_Terms,
                R.drawable.ic_terms_20,
                showAlert = viewModel.termsShowAlert,
                onClick = {
                    navController.navigate(TermsPage)

                    stat(page = StatPage.AboutApp, event = StatEvent.Open(StatPage.Terms))
                }
            )
        })
    )

    Spacer(Modifier.height(32.dp))

    CellUniversalLawrenceSection(
        listOf({
            HsSettingCell(
                R.string.SettingsAboutApp_Github,
                R.drawable.ic_github_20,
                onClick = {
                    LinkHelper.openLinkInAppBrowser(context, viewModel.githubLink)

                    stat(page = StatPage.AboutApp, event = StatEvent.Open(StatPage.ExternalGithub))
                }
            )
        }, {
            HsSettingCell(
                R.string.SettingsAboutApp_Site,
                R.drawable.ic_globe,
                onClick = {
                    LinkHelper.openLinkInAppBrowser(context, viewModel.appWebPageLink)

                    stat(page = StatPage.AboutApp, event = StatEvent.Open(StatPage.ExternalWebsite))
                }
            )
        })
    )

    VSpacer(32.dp)

    // Update download dialog
    if (showUpdateDialog) {
        val updateInfo = (viewModel.updateState as? AppUpdateManager.UpdateState.UpdateAvailable)?.updateInfo
        if (updateInfo != null) {
            UpdateDialog(
                version = updateInfo.version,
                releaseNotes = updateInfo.releaseNotes ?: "",
                onDownload = {
                    viewModel.downloadUpdate(context)
                    showUpdateDialog = false
                },
                onDismiss = {
                    showUpdateDialog = false
                }
            )
        }
    }
}

@Composable
private fun AppVersionCell(
    appVersion: String,
    updateState: AppUpdateManager.UpdateState,
    onClick: () -> Unit
) {
    RowUniversal(
        modifier = Modifier.padding(horizontal = 16.dp),
        onClick = onClick
    ) {
        body_leah(
            text = stringResource(R.string.SettingsAboutApp_AppVersion),
            maxLines = 1,
            modifier = Modifier.weight(1f)
        )
        subhead1_grey(
            text = appVersion,
            maxLines = 1,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
    }
}

@Composable
private fun UpdateDialog(
    version: String,
    releaseNotes: String,
    onDownload: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(ComposeAppTheme.colors.lawrence)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.SettingsAboutApp_UpdateAvailable),
                    style = ComposeAppTheme.typography.headline2,
                    color = ComposeAppTheme.colors.leah
                )
                VSpacer(12.dp)
                TextImportantWarning(
                    text = stringResource(R.string.SettingsAboutApp_UpdateDescription, version, releaseNotes)
                )
            }
            VSpacer(12.dp)
            ButtonPrimaryYellow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                title = stringResource(R.string.Button_Download),
                onClick = onDownload
            )
            VSpacer(12.dp)
            ButtonPrimaryTransparent(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                title = stringResource(R.string.Button_Cancel),
                onClick = onDismiss
            )
            VSpacer(24.dp)
        }
    }
}
