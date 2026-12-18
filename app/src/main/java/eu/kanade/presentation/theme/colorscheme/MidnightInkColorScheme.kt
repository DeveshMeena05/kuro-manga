package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Midnight Ink theme: Deep indigo with periwinkle accents.
 */
internal object MidnightInkColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFF9DB0FF),
            onPrimary = Color(0xFF0A1030),
            primaryContainer = Color(0xFF343C5F),
            onPrimaryContainer = Color(0xFF9DB0FF),
            inversePrimary = Color(0xFF3947C9),
            secondary = Color(0xFF8FA0D6), // Unread badge
            onSecondary = Color(0xFF0A1030), // Unread badge text
            secondaryContainer = Color(0xFF2D344F), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF8FA0D6), // Navigation bar selector icon
            tertiary = Color(0xFFC4A8FF), // Downloaded badge
            onTertiary = Color(0xFF0A1030), // Downloaded badge text
            tertiaryContainer = Color(0xFF3C365A),
            onTertiaryContainer = Color(0xFFC4A8FF),
            background = Color(0xFF070A1A),
            onBackground = Color(0xFFECEFFC),
            surface = Color(0xFF070A1A),
            onSurface = Color(0xFFECEFFC),
            surfaceVariant = Color(0xFF171A2A), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFBABDCA),
            surfaceTint = Color(0xFF9DB0FF),
            inverseSurface = Color(0xFFE1E2E4),
            inverseOnSurface = Color(0xFF070A1A),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF7A7C8B),
            outlineVariant = Color(0xFF303343),
            surfaceContainerLowest = Color(0xFF050611),
            surfaceContainerLow = Color(0xFF101323),
            surfaceContainer = Color(0xFF171A2A),
            surfaceContainerHigh = Color(0xFF1E2131),
            surfaceContainerHighest = Color(0xFF272A3A), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFF3947C9),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD7DAF4),
            onPrimaryContainer = Color(0xFF3947C9),
            inversePrimary = Color(0xFF9DB0FF),
            secondary = Color(0xFF525C9C), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFDCDEEB), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF525C9C), // Navigation bar selector icon
            tertiary = Color(0xFF7340CF), // Downloaded badge
            onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
            tertiaryContainer = Color(0xFFE0D5F4),
            onTertiaryContainer = Color(0xFF703CCE),
            background = Color(0xFFF1F3FC),
            onBackground = Color(0xFF0B0E24),
            surface = Color(0xFFF1F3FC),
            onSurface = Color(0xFF0B0E24),
            surfaceVariant = Color(0xFFE8EAF3), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF3E4054),
            surfaceTint = Color(0xFF3947C9),
            inverseSurface = Color(0xFF090C1F),
            inverseOnSurface = Color(0xFFF1F3FC),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF7E8090),
            outlineVariant = Color(0xFFCCCED9),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF9FAFE),
            surfaceContainer = Color(0xFFE8EAF3),
            surfaceContainerHigh = Color(0xFFE1E3ED),
            surfaceContainerHighest = Color(0xFFDADCE6), // Navigation bar background
        )
}
