package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.theme.AppStyle

enum class AppTheme(
    val titleRes: StringResource?,
) {
    IOS(MR.strings.theme_ios),
    ONE_UI(MR.strings.theme_one_ui),

    // Deprecated, kept so saved preferences and backups still load. They fall back to iOS.
    FROST(null),
    AURORA(null),
    ROSE_QUARTZ(null),
    MIDNIGHT_INK(null),
    SAGE_MIST(null),
    GRAPHITE(null),
    MONET(null),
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
    ;

    val style: AppStyle get() = if (this == ONE_UI) AppStyle.ONE_UI else AppStyle.IOS
}
