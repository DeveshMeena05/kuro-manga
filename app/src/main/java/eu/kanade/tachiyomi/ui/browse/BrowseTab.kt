package eu.kanade.tachiyomi.ui.browse

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.result.ResultEffect
import dev.zacsweers.metrox.viewmodel.metroViewModel
import eu.kanade.presentation.components.TabbedScreen
import eu.kanade.tachiyomi.ui.browse.extension.ExtensionsViewModel
import eu.kanade.tachiyomi.ui.browse.extension.extensionsTab
import eu.kanade.tachiyomi.ui.browse.migration.sources.migrateSourceTab
import eu.kanade.tachiyomi.ui.browse.source.sourcesTab
import eu.kanade.tachiyomi.ui.home.TopLevelRoute
import eu.kanade.tachiyomi.ui.main.MainActivity
import eu.kanade.tachiyomi.ui.webview.WebViewActivity
import mihon.core.navigation.GlobalSearchRoute
import mihon.core.navigation.LocalNavigator
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Public
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.material.AlertDialog

@Composable
fun BrowseTab() {
    val context = LocalContext.current
    val navigator = LocalNavigator.current
    var showWebsiteDialog by remember { mutableStateOf(false) }
    var websiteAddress by remember { mutableStateOf("") }
    var websiteAddressInvalid by remember { mutableStateOf(false) }

    // Hoisted for extensions tab's search bar
    val extensionsViewModel = metroViewModel<ExtensionsViewModel>()
    val extensionsSearchQuery by extensionsViewModel.searchQuery.collectAsStateWithLifecycle()

    val tabs = listOf(
        sourcesTab(),
        extensionsTab(extensionsViewModel),
        migrateSourceTab(),
    )

    val state = rememberPagerState { tabs.size }

    Box(Modifier.fillMaxSize()) {
        TabbedScreen(
            titleRes = MR.strings.browse,
            tabs = tabs,
            state = state,
            searchQuery = extensionsSearchQuery,
            onChangeSearchQuery = extensionsViewModel::search,
        )
        FloatingActionButton(
            onClick = { showWebsiteDialog = true },
            modifier = Modifier.align(androidx.compose.ui.Alignment.BottomEnd).padding(20.dp),
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.86f),
        ) {
            Icon(MaterialSymbols.Rounded.Public, contentDescription = "Open website")
        }
    }

    if (showWebsiteDialog) {
        AlertDialog(
            onDismissRequest = { showWebsiteDialog = false },
            title = { Text("Open a website") },
            text = {
                Column {
                    Text(
                        "Open a manga website inside Mihon's browser. This lets you complete normal website verification when supported.",
                    )
                    OutlinedTextField(
                        value = websiteAddress,
                        onValueChange = {
                            websiteAddress = it
                            websiteAddressInvalid = false
                        },
                        label = { Text("Website address") },
                        placeholder = { Text("https://example.com") },
                        isError = websiteAddressInvalid,
                        supportingText = if (websiteAddressInvalid) {
                            { Text("Enter a valid website address") }
                        } else {
                            null
                        },
                        singleLine = true,
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val raw = websiteAddress.trim()
                    val url = if (raw.startsWith("https://") || raw.startsWith("http://")) raw else "https://$raw"
                    val uri = runCatching { android.net.Uri.parse(url) }.getOrNull()
                    if (uri?.host != null && (uri.scheme == "http" || uri.scheme == "https")) {
                        context.startActivity(WebViewActivity.newIntent(context, uri.toString(), null, uri.host))
                        websiteAddress = ""
                        websiteAddressInvalid = false
                        showWebsiteDialog = false
                    } else {
                        websiteAddressInvalid = true
                    }
                }) { Text("Open") }
            },
            dismissButton = {
                TextButton(onClick = { showWebsiteDialog = false }) { Text("Cancel") }
            },
        )
    }

    LaunchedEffect(Unit) {
        (context as? MainActivity)?.ready = true
    }

    ResultEffect<BrowseShowExtensionsEvent> {
        state.scrollToPage(1)
    }

    ResultEffect<Unit>(resultKey = TopLevelRoute.Browse.reselectEventKey) {
        navigator.push(GlobalSearchRoute())
    }
}

data object BrowseShowExtensionsEvent
