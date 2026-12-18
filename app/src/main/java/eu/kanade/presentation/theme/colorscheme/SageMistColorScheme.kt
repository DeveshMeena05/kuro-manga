package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Sage Mist theme: Muted green, calm and quiet.
 */
internal object SageMistColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFFA8D5B5),
            onPrimary = Color(0xFF0F2418),
            primaryContainer = Color(0xFF394A3F),
            onPrimaryContainer = Color(0xFFA8D5B5),
            inversePrimary = Color(0xFF3A7351),
            secondary = Color(0xFFB6C7B0), // Unread badge
            onSecondary = Color(0xFF0F2418), // Unread badge text
            secondaryContainer = Color(0xFF3A433A), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFFB6C7B0), // Navigation bar selector icon
            tertiary = Color(0xFFD9CBA0), // Downloaded badge
            onTertiary = Color(0xFF0F2418), // Downloaded badge text
            tertiaryContainer = Color(0xFF444435),
            onTertiaryContainer = Color(0xFFD9CBA0),
            background = Color(0xFF0A0F0C),
            onBackground = Color(0xFFEEF4EF),
            surface = Color(0xFF0A0F0C),
            onSurface = Color(0xFFEEF4EF),
            surfaceVariant = Color(0xFF1A1F1C), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFBCC2BD),
            surfaceTint = Color(0xFFA8D5B5),
            inverseSurface = Color(0xFFE2E2E2),
            inverseOnSurface = Color(0xFF0A0F0C),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF7C827E),
            outlineVariant = Color(0xFF333835),
            surfaceContainerLowest = Color(0xFF060A08),
            surfaceContainerLow = Color(0xFF131815),
            surfaceContainer = Color(0xFF1A1F1C),
            surfaceContainerHigh = Color(0xFF212623),
            surfaceContainerHighest = Color(0xFF2A2F2C), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFF3A7351),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD8E3DC),
            onPrimaryContainer = Color(0xFF376C4C),
            inversePrimary = Color(0xFFA8D5B5),
            secondary = Color(0xFF5F6F58), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFDFE2DE), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF586651), // Navigation bar selector icon
            tertiary = Color(0xFF7D6E29), // Downloaded badge
            onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
            tertiaryContainer = Color(0xFFE2DFD0),
            onTertiaryContainer = Color(0xFF6E6024),
            background = Color(0xFFF3F7F2),
            onBackground = Color(0xFF101712),
            surface = Color(0xFFF3F7F2),
            onSurface = Color(0xFF101712),
            surfaceVariant = Color(0xFFEAEEE9), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF424843),
            surfaceTint = Color(0xFF3A7351),
            inverseSurface = Color(0xFF0E140F),
            inverseOnSurface = Color(0xFFF3F7F2),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF828782),
            outlineVariant = Color(0xFFCFD3CE),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFFAFBF9),
            surfaceContainer = Color(0xFFEAEEE9),
            surfaceContainerHigh = Color(0xFFE3E7E2),
            surfaceContainerHighest = Color(0xFFDCE1DC), // Navigation bar background
        )
}
