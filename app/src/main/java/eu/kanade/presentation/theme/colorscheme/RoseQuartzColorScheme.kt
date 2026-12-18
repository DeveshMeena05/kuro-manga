package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Rose Quartz theme: Soft blush glass with warm highlights.
 */
internal object RoseQuartzColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFFF4A6C0),
            onPrimary = Color(0xFF2A0F1B),
            primaryContainer = Color(0xFF563A43),
            onPrimaryContainer = Color(0xFFF4A6C0),
            inversePrimary = Color(0xFFB0335F),
            secondary = Color(0xFFD9B4C4), // Unread badge
            onSecondary = Color(0xFF2A0F1B), // Unread badge text
            secondaryContainer = Color(0xFF4A3A41), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFFD9B4C4), // Navigation bar selector icon
            tertiary = Color(0xFFF2C6A0), // Downloaded badge
            onTertiary = Color(0xFF2A0F1B), // Downloaded badge text
            tertiaryContainer = Color(0xFF513F37),
            onTertiaryContainer = Color(0xFFF2C6A0),
            background = Color(0xFF120B0E),
            onBackground = Color(0xFFF8EEF1),
            surface = Color(0xFF120B0E),
            onSurface = Color(0xFFF8EEF1),
            surfaceVariant = Color(0xFF221B1E), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFC5BCBF),
            surfaceTint = Color(0xFFF4A6C0),
            inverseSurface = Color(0xFFE3E2E2),
            inverseOnSurface = Color(0xFF120B0E),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF857C80),
            outlineVariant = Color(0xFF3B3437),
            surfaceContainerLowest = Color(0xFF0C0709),
            surfaceContainerLow = Color(0xFF1B1417),
            surfaceContainer = Color(0xFF221B1E),
            surfaceContainerHigh = Color(0xFF292225),
            surfaceContainerHighest = Color(0xFF322B2E), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFFB0335F),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFEFD6DF),
            onPrimaryContainer = Color(0xFFAC325D),
            inversePrimary = Color(0xFFF4A6C0),
            secondary = Color(0xFF85566A), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFE7DDE1), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF825468), // Navigation bar selector icon
            tertiary = Color(0xFFA95C26), // Downloaded badge
            onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
            tertiaryContainer = Color(0xFFECDBCF),
            onTertiaryContainer = Color(0xFF945121),
            background = Color(0xFFFBF4F6),
            onBackground = Color(0xFF1B0F13),
            surface = Color(0xFFFBF4F6),
            onSurface = Color(0xFF1B0F13),
            surfaceVariant = Color(0xFFF2EBED), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF4C4145),
            surfaceTint = Color(0xFFB0335F),
            inverseSurface = Color(0xFF170D10),
            inverseOnSurface = Color(0xFFFBF4F6),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF8B8284),
            outlineVariant = Color(0xFFD7CFD2),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFFDFAFB),
            surfaceContainer = Color(0xFFF2EBED),
            surfaceContainerHigh = Color(0xFFEBE4E6),
            surfaceContainerHighest = Color(0xFFE5DDDF), // Navigation bar background
        )
}
