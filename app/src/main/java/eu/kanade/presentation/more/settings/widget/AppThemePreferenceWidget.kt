package eu.kanade.presentation.more.settings.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.presentation.theme.TachiyomiTheme
import tachiyomi.presentation.core.i18n.stringResource
import tachiyomi.presentation.core.theme.LocalStyleTokens
import tachiyomi.presentation.core.util.secondaryItemAlpha

private val ThemeChoices = listOf(AppTheme.IOS, AppTheme.ONE_UI)

@Composable
internal fun AppThemePreferenceWidget(
    value: AppTheme,
    amoled: Boolean,
    onItemClick: (AppTheme) -> Unit,
) {
    BasePreferenceWidget(
        subcomponent = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = PrefsHorizontalPadding),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ThemeChoices.forEach { appTheme ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        TachiyomiTheme(appTheme = appTheme, amoled = amoled) {
                            AppThemePreviewItem(
                                selected = value.style == appTheme.style,
                                onClick = { onItemClick(appTheme) },
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(appTheme.titleRes!!),
                            modifier = Modifier
                                .fillMaxWidth()
                                .secondaryItemAlpha(),
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        },
    )
}

/** A tiny screen drawn with the colors and shapes of the theme it sits in. */
@Composable
private fun AppThemePreviewItem(
    selected: Boolean,
    onClick: () -> Unit,
) {
    val tokens = LocalStyleTokens.current
    val colors = MaterialTheme.colorScheme
    val frame = RoundedCornerShape(18.dp)
    val rowShape = RoundedCornerShape(tokens.cardRadius / 2)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(3f / 4f)
            .clip(frame)
            .background(colors.background)
            .border(
                width = if (selected) 3.dp else 1.dp,
                color = if (selected) colors.primary else colors.outlineVariant,
                shape = frame,
            )
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.45f)
                .height(8.dp)
                .clip(CircleShape)
                .background(colors.onSurface.copy(alpha = 0.7f)),
        )
        repeat(3) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(24.dp)
                    .clip(rowShape)
                    .background(colors.surfaceContainer)
                    .padding(horizontal = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(11.dp)
                        .clip(if (tokens.isOneUi) CircleShape else RoundedCornerShape(3.dp))
                        .background(colors.primary),
                )
                Spacer(modifier = Modifier.width(6.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(5.dp)
                        .clip(CircleShape)
                        .background(colors.onSurface.copy(alpha = 0.25f)),
                )
            }
        }
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth(0.75f)
                .height(16.dp)
                .clip(CircleShape)
                .background(colors.surfaceContainerHighest),
            contentAlignment = Alignment.CenterStart,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.34f)
                    .height(12.dp)
                    .padding(horizontal = 2.dp)
                    .clip(CircleShape)
                    .background(colors.primary),
            )
        }
    }
}

@PreviewLightDark
@Composable
private fun AppThemesPreview() {
    val selected = remember { AppTheme.IOS }
    TachiyomiTheme(appTheme = selected) {
        AppThemePreferenceWidget(value = selected, amoled = false, onItemClick = {})
    }
}
