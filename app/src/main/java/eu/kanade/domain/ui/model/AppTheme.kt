package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

enum class AppTheme(val titleRes: StringResource?) {
    FROST(MR.strings.theme_frost),
    AURORA(MR.strings.theme_aurora),
    ROSE_QUARTZ(MR.strings.theme_rosequartz),
    MIDNIGHT_INK(MR.strings.theme_midnightink),
    SAGE_MIST(MR.strings.theme_sagemist),
    GRAPHITE(MR.strings.theme_graphite),
    MONET(MR.strings.theme_monet),

    // Deprecated, kept so saved preferences and backups still load. They fall back to Frost.
    DEFAULT(null),
    CATPPUCCIN(null),
    GREEN_APPLE(null),
    LAVENDER(null),
    MIDNIGHT_DUSK(null),
    NORD(null),
    STRAWBERRY_DAIQUIRI(null),
    TAKO(null),
    TEALTURQUOISE(null),
    TIDAL_WAVE(null),
    YINYANG(null),
    YOTSUBA(null),
    TOKYONIGHT(null),
    MONOCHROME(null),
    DARK_BLUE(null),
    HOT_PINK(null),
    BLUE(null),
}
