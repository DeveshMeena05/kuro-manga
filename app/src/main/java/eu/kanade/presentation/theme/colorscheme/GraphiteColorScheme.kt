package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Colors for the Graphite theme: Pure monochrome. Nothing but glass.
 */
internal object GraphiteColorScheme : BaseColorScheme() {
    override val darkScheme =
        darkColorScheme(
            primary = Color(0xFFEDEDED),
            onPrimary = Color(0xFF0A0A0B),
            primaryContainer = Color(0xFF4E4E4F),
            onPrimaryContainer = Color(0xFFEDEDED),
            inversePrimary = Color(0xFF1A1A1C),
            secondary = Color(0xFFA8A8AB), // Unread badge
            onSecondary = Color(0xFF0A0A0B), // Unread badge text
            secondaryContainer = Color(0xFF363638), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFFA8A8AB), // Navigation bar selector icon
            tertiary = Color(0xFF8E8E93), // Downloaded badge
            onTertiary = Color(0xFF0A0A0B), // Downloaded badge text
            tertiaryContainer = Color(0xFF2F2F31),
            onTertiaryContainer = Color(0xFF96969A),
            background = Color(0xFF0A0A0B),
            onBackground = Color(0xFFF0F0F1),
            surface = Color(0xFF0A0A0B),
            onSurface = Color(0xFFF0F0F1),
            surfaceVariant = Color(0xFF1A1A1B), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFFBDBDBE),
            surfaceTint = Color(0xFFEDEDED),
            inverseSurface = Color(0xFFE2E2E2),
            inverseOnSurface = Color(0xFF0A0A0B),
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6),
            outline = Color(0xFF7D7D7E),
            outlineVariant = Color(0xFF333334),
            surfaceContainerLowest = Color(0xFF060607),
            surfaceContainerLow = Color(0xFF131314),
            surfaceContainer = Color(0xFF1A1A1B),
            surfaceContainerHigh = Color(0xFF212122),
            surfaceContainerHighest = Color(0xFF2A2A2B), // Navigation bar background
        )

    override val lightScheme =
        lightColorScheme(
            primary = Color(0xFF1A1A1C),
            onPrimary = Color(0xFFFFFFFF),
            primaryContainer = Color(0xFFD1D1D2),
            onPrimaryContainer = Color(0xFF1A1A1C),
            inversePrimary = Color(0xFFEDEDED),
            secondary = Color(0xFF5C5C61), // Unread badge
            onSecondary = Color(0xFFFFFFFF), // Unread badge text
            secondaryContainer = Color(0xFFDEDEDF), // Navigation bar selector pill & progress indicator (remaining)
            onSecondaryContainer = Color(0xFF5C5C61), // Navigation bar selector icon
            tertiary = Color(0xFF76767C), // Downloaded badge
            onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
            tertiaryContainer = Color(0xFFE1E1E2),
            onTertiaryContainer = Color(0xFF626267),
            background = Color(0xFFF4F4F5),
            onBackground = Color(0xFF111113),
            surface = Color(0xFFF4F4F5),
            onSurface = Color(0xFF111113),
            surfaceVariant = Color(0xFFEBEBEC), // Navigation bar background (ThemePrefWidget)
            onSurfaceVariant = Color(0xFF434345),
            surfaceTint = Color(0xFF1A1A1C),
            inverseSurface = Color(0xFF0E0E10),
            inverseOnSurface = Color(0xFFF4F4F5),
            error = Color(0xFFBA1A1A),
            onError = Color(0xFFFFFFFF),
            errorContainer = Color(0xFFFFDAD6),
            onErrorContainer = Color(0xFF410002),
            outline = Color(0xFF828284),
            outlineVariant = Color(0xFFD0D0D1),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceContainerLow = Color(0xFFFAFAFA),
            surfaceContainer = Color(0xFFEBEBEC),
            surfaceContainerHigh = Color(0xFFE4E4E5),
            surfaceContainerHighest = Color(0xFFDDDDDE), // Navigation bar background
        )
}
