package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Aurora theme: Teal and violet light over deep night.
 */
internal object AuroraColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFF5EEAD4),
            onPrimary = Color(0xFF06201C),
            primaryContainer = Color(0xFF22504E),
            onPrimaryContainer = Color(0xFF5EEAD4),
            inversePrimary = Color(0xFF0F766E),
            secondary = Color(0xFFA78BFA), // Unread badge
            onSecondary = Color(0xFF06201C), // Unread badge text
            secondaryContainer = Color(0xFF353154), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFFAB90FA), // Navigation bar selector icon
            tertiary = Color(0xFFF0ABFC), // Downloaded badge
            onTertiary = Color(0xFF06201C), // Downloaded badge text
            tertiaryContainer = Color(0xFF493A55),
            onTertiaryContainer = Color(0xFFF0ABFC),
            background = Color(0xFF080E14),
            onBackground = Color(0xFFEAF4F4),
            surface = Color(0xFF080E14),
            onSurface = Color(0xFFEAF4F4),
            surfaceVariant = Color(0xFF181E24), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFB8C1C3),
            surfaceTint = Color(0xFF5EEAD4),
            inverseSurface = Color(0xFFE1E2E3),
            inverseOnSurface = Color(0xFF080E14),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF798184),
            outlineVariant = Color(0xFF31373C),
            surfaceContainerLowest = Color(0xFF05090D),
            surfaceContainerLow = Color(0xFF11171D),
            surfaceContainer = Color(0xFF181E24),
            surfaceContainerHigh = Color(0xFF1F252A),
            surfaceContainerHighest = Color(0xFF282E33), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFF0F766E),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFCFE4E2),
            onPrimaryContainer = Color(0xFF0E6D66),
            inversePrimary = Color(0xFF5EEAD4),
            secondary = Color(0xFF6D4FE0), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFE2DCF9), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF6646DE), // Navigation bar selector icon
            tertiary = Color(0xFFB01FC4), // Downloaded badge
            onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
            tertiaryContainer = Color(0xFFEECEF2),
            onTertiaryContainer = Color(0xFF9C1CAE),
            background = Color(0xFFF1F7F7),
            onBackground = Color(0xFF0C1718),
            surface = Color(0xFFF1F7F7),
            onSurface = Color(0xFF0C1718),
            surfaceVariant = Color(0xFFE8EEEE), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF3E4849),
            surfaceTint = Color(0xFF0F766E),
            inverseSurface = Color(0xFF0A1414),
            inverseOnSurface = Color(0xFFF1F7F7),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF7E8788),
            outlineVariant = Color(0xFFCCD3D3),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFF9FBFB),
            surfaceContainer = Color(0xFFE8EEEE),
            surfaceContainerHigh = Color(0xFFE1E7E7),
            surfaceContainerHighest = Color(0xFFDAE1E1), // Navigation bar background
        )
}
