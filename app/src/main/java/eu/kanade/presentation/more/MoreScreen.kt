package eu.kanade.presentation.more

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import eu.kanade.tachiyomi.ui.more.DownloadQueueState
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.automirroredrounded.Help
import mihon.icons.materialsymbols.automirroredrounded.Label
import mihon.icons.materialsymbols.rounded.CloudOff
import mihon.icons.materialsymbols.rounded.Download
import mihon.icons.materialsymbols.rounded.Eyeglasses2
import mihon.icons.materialsymbols.rounded.Info
import mihon.icons.materialsymbols.rounded.QueryStats
import mihon.icons.materialsymbols.rounded.Settings
import mihon.icons.materialsymbols.rounded.Storage
import mihon.icons.materialsymbols.roundedfilled.VolunteerActivism
import tachiyomi.core.common.Constants
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.ScrollbarLazyColumn
import tachiyomi.presentation.core.components.material.Scaffold
import tachiyomi.presentation.core.i18n.pluralStringResource
import tachiyomi.presentation.core.i18n.stringResource

@Composable
fun MoreScreen(
    downloadQueueStateProvider: () -> DownloadQueueState,
    downloadedOnly: Boolean,
    onDownloadedOnlyChange: (Boolean) -> Unit,
    incognitoMode: Boolean,
    onIncognitoModeChange: (Boolean) -> Unit,
    onClickDownloadQueue: () -> Unit,
    onClickCategories: () -> Unit,
    onClickStats: () -> Unit,
    onClickDataAndStorage: () -> Unit,
    onClickSettings: () -> Unit,
    onClickCustomizeNavigation: () -> Unit,
    onClickSupport: () -> Unit,
    onClickAbout: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    val pausedLabel = stringResource(MR.strings.paused)

    Scaffold { contentPadding ->
        ScrollbarLazyColumn(contentPadding = contentPadding) {
            item {
                Text(
                    text = stringResource(MR.strings.label_more),
                    modifier = Modifier.padding(start = 32.dp, end = 16.dp, top = 24.dp, bottom = 8.dp),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                )
            }

            item {
                IosGroup {
                    IosSwitchRow(
                        title = stringResource(MR.strings.label_downloaded_only),
                        subtitle = stringResource(MR.strings.downloaded_only_summary),
                        icon = MaterialSymbols.Rounded.CloudOff,
                        tint = IosBlue,
                        checked = downloadedOnly,
                        onCheckedChange = onDownloadedOnlyChange,
                    )
                    IosSwitchRow(
                        title = stringResource(MR.strings.pref_incognito_mode),
                        subtitle = stringResource(MR.strings.pref_incognito_mode_summary),
                        icon = MaterialSymbols.Rounded.Eyeglasses2,
                        tint = IosGray,
                        checked = incognitoMode,
                        onCheckedChange = onIncognitoModeChange,
                        divider = false,
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
            item {
                IosGroup {
                    val queue = downloadQueueStateProvider()
                    IosRow(
                        title = stringResource(MR.strings.label_download_queue),
                        subtitle = when (queue) {
                            DownloadQueueState.Stopped -> null
                            is DownloadQueueState.Paused -> {
                                if (queue.pending == 0) {
                                    pausedLabel
                                } else {
                                    "$pausedLabel • " +
                                        pluralStringResource(
                                            MR.plurals.download_queue_summary,
                                            count = queue.pending,
                                            queue.pending,
                                        )
                                }
                            }
                            is DownloadQueueState.Downloading -> pluralStringResource(
                                MR.plurals.download_queue_summary,
                                count = queue.pending,
                                queue.pending,
                            )
                        },
                        icon = MaterialSymbols.Rounded.Download,
                        tint = IosGreen,
                        onClick = onClickDownloadQueue,
                    )
                    IosRow(
                        title = stringResource(MR.strings.categories),
                        icon = MaterialSymbols.AutoMirroredRounded.Label,
                        tint = IosOrange,
                        onClick = onClickCategories,
                    )
                    IosRow(
                        title = stringResource(MR.strings.label_stats),
                        icon = MaterialSymbols.Rounded.QueryStats,
                        tint = IosPurple,
                        onClick = onClickStats,
                    )
                    IosRow(
                        title = stringResource(MR.strings.label_data_storage),
                        icon = MaterialSymbols.Rounded.Storage,
                        tint = IosTeal,
                        onClick = onClickDataAndStorage,
                        divider = false,
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
            item {
                IosGroup {
                    IosRow(
                        title = "Customize navigation",
                        subtitle = "Reorder tabs, hide tabs, and move the bar",
                        icon = MaterialSymbols.Rounded.Settings,
                        tint = IosIndigo,
                        onClick = onClickCustomizeNavigation,
                    )
                    IosRow(
                        title = stringResource(MR.strings.label_settings),
                        icon = MaterialSymbols.Rounded.Settings,
                        tint = IosGray,
                        onClick = onClickSettings,
                        divider = false,
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
            item {
                IosGroup {
                    IosRow(
                        title = stringResource(MR.strings.label_support_us),
                        icon = MaterialSymbols.RoundedFilled.VolunteerActivism,
                        tint = IosPink,
                        onClick = onClickSupport,
                    )
                    IosRow(
                        title = stringResource(MR.strings.pref_category_about),
                        icon = MaterialSymbols.Rounded.Info,
                        tint = IosBlue,
                        onClick = onClickAbout,
                    )
                    IosRow(
                        title = stringResource(MR.strings.label_help),
                        icon = MaterialSymbols.AutoMirroredRounded.Help,
                        tint = IosGreen,
                        onClick = { uriHandler.openUri(Constants.URL_HELP) },
                        divider = false,
                    )
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}
