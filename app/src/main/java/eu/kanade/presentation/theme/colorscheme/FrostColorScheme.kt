package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Frost theme: Cool graphite and soft iOS blue. The default.
 */
internal object FrostColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFF7DB4FF),
            onPrimary = Color(0xFF0B0D12),
            primaryContainer = Color(0xFF2D3F59),
            onPrimaryContainer = Color(0xFF7DB4FF),
            inversePrimary = Color(0xFF0A63D8),
            secondary = Color(0xFF9AA7C0), // Unread badge
            onSecondary = Color(0xFF0B0D12), // Unread badge text
            secondaryContainer = Color(0xFF333843), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF9AA7C0), // Navigation bar selector icon
            tertiary = Color(0xFF7FD6C8), // Downloaded badge
            onTertiary = Color(0xFF0B0D12), // Downloaded badge text
            tertiaryContainer = Color(0xFF2B4545),
            onTertiaryContainer = Color(0xFF7FD6C8),
            background = Color(0xFF0B0D12),
            onBackground = Color(0xFFF2F4F8),
            surface = Color(0xFF0B0D12),
            onSurface = Color(0xFFF2F4F8),
            surfaceVariant = Color(0xFF1B1D22), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFBFC1C5),
            surfaceTint = Color(0xFF7DB4FF),
            inverseSurface = Color(0xFFE2E2E3),
            inverseOnSurface = Color(0xFF0B0D12),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF7E8085),
            outlineVariant = Color(0xFF35373B),
            surfaceContainerLowest = Color(0xFF07080C),
            surfaceContainerLow = Color(0xFF14161B),
            surfaceContainer = Color(0xFF1B1D22),
            surfaceContainerHigh = Color(0xFF222429),
            surfaceContainerHighest = Color(0xFF2B2D32), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFF0A63D8),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFCEE0F7),
            onPrimaryContainer = Color(0xFF095CC9),
            inversePrimary = Color(0xFF7DB4FF),
            secondary = Color(0xFF5B6577), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFDEE0E4), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF596374), // Navigation bar selector icon
            tertiary = Color(0xFF0B8F80), // Downloaded badge
            onTertiary = Color(0xFF0E1116), // Downloaded badge text
            tertiaryContainer = Color(0xFFC9E6E3),
            onTertiaryContainer = Color(0xFF086E62),
            background = Color(0xFFF3F5F9),
            onBackground = Color(0xFF0E1116),
            surface = Color(0xFFF3F5F9),
            onSurface = Color(0xFF0E1116),
            surfaceVariant = Color(0xFFEAECF0), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF404348),
            surfaceTint = Color(0xFF0A63D8),
            inverseSurface = Color(0xFF0C0E13),
            inverseOnSurface = Color(0xFFF3F5F9),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF808388),
            outlineVariant = Color(0xFFCED1D5),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFFAFAFC),
            surfaceContainer = Color(0xFFEAECF0),
            surfaceContainerHigh = Color(0xFFE3E5E9),
            surfaceContainerHighest = Color(0xFFDCDEE2), // Navigation bar background
        )
}
