package eu.kanade.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import eu.kanade.domain.ui.model.AppTheme
import eu.kanade.domain.ui.model.CornerStyle
import mihon.app.di.appGraph
import tachiyomi.presentation.core.components.LocalPerformanceMode
import tachiyomi.presentation.core.theme.LocalStyleTokens
import tachiyomi.presentation.core.theme.StyleTokens
import tachiyomi.presentation.core.util.collectAsState

@Composable
fun TachiyomiTheme(
    appTheme: AppTheme? = null,
    amoled: Boolean? = null,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val uiPreferences = remember { context.appGraph.uiPreferences }
    val performanceMode by uiPreferences.performanceMode.collectAsState()
    val savedAppTheme by uiPreferences.appTheme.collectAsState()
    val savedAmoled by uiPreferences.themeDarkAmoled.collectAsState()
    val accentColor by uiPreferences.themeAccentColor.collectAsState()
    val cornerStyle by uiPreferences.themeCornerStyle.collectAsState()
    val glassStrength by uiPreferences.themeGlassStrength.collectAsState()
    val fontSize by uiPreferences.appFontSize.collectAsState()
    val density = LocalDensity.current

    BaseTachiyomiTheme(
        appTheme = appTheme ?: savedAppTheme,
        isAmoled = amoled ?: savedAmoled,
        accentColor = accentColor,
        cornerStyle = cornerStyle,
        glassStrength = glassStrength,
    ) {
        CompositionLocalProvider(
            LocalPerformanceMode provides performanceMode,
            LocalDensity provides Density(density = density.density, fontScale = density.fontScale * (fontSize / 100f)),
            content = content,
        )
    }
}

@Composable
fun TachiyomiPreviewTheme(
    appTheme: AppTheme = AppTheme.IOS,
    isAmoled: Boolean = false,
    content: @Composable () -> Unit,
) = BaseTachiyomiTheme(
    appTheme = appTheme,
    isAmoled = isAmoled,
    accentColor = 0,
    cornerStyle = CornerStyle.DEFAULT,
    glassStrength = 100,
    content = content,
)

@Composable
private fun BaseTachiyomiTheme(
    appTheme: AppTheme,
    isAmoled: Boolean,
    accentColor: Int,
    cornerStyle: CornerStyle,
    glassStrength: Int,
    content: @Composable () -> Unit,
) {
    val isDark = isSystemInDarkTheme()
    val style = appTheme.style
    val colorScheme = remember(style, accentColor, isDark, isAmoled) {
        buildColorScheme(style, accentColor, isDark, isAmoled)
    }
    val tokens = remember(style, cornerStyle, glassStrength) {
        StyleTokens(style = style, cornerScale = cornerStyle.scale, glassStrength = glassStrength / 100f)
    }
    val shapes = remember(cornerStyle) {
        val scale = cornerStyle.scale
        Shapes(
            extraSmall = RoundedCornerShape(4.dp * scale),
            small = RoundedCornerShape(8.dp * scale),
            medium = RoundedCornerShape(12.dp * scale),
            large = RoundedCornerShape(16.dp * scale),
            extraLarge = RoundedCornerShape(28.dp * scale),
        )
    }
    CompositionLocalProvider(LocalStyleTokens provides tokens) {
        MaterialExpressiveTheme(
            colorScheme = colorScheme,
            shapes = shapes,
            content = content,
        )
    }
}
