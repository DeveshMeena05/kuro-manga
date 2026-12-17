package tachiyomi.presentation.core.components

import android.os.Build
import android.view.WindowManager
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogWindowProvider
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassOptics
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.OpticalSizeValue
import dev.chrisbanes.haze.glass.hazeGlass
import tachiyomi.presentation.core.theme.LocalStyleTokens

/**
 * The blur source of the closest [tachiyomi.presentation.core.components.material.Scaffold]. Bars inside the
 * Scaffold sample it to draw real glass over the scrolling content. Null outside a Scaffold.
 */
val LocalGlassHazeState = staticCompositionLocalOf<HazeState?> { null }

/** Blur-only glass: no refraction or depth pass, which keeps scrolling and page transitions at full frame rate. */
private val LightGlassOptics = GlassOptics(
    refractionStrength = 0f,
    refractionDisplacement = 0.dp,
    depth = OpticalSizeValue.Fixed(0f),
    blurRadius = OpticalSizeValue.Fixed(18.dp),
    refractionDetailIntensity = 0f,
)

fun cheapGlassStyle(tint: Color, shape: RoundedCornerShape): GlassStyle = GlassStyle.regular.then {
    optics(LightGlassOptics)
    specularIntensity(0f)
    tint(tint)
    shape(shape)
}

val GlassCardShape: Shape = RoundedCornerShape(24.dp)
val GlassDialogShape: Shape = RoundedCornerShape(32.dp)

@Composable
fun glassFillColor(): Color {
    val colorScheme = MaterialTheme.colorScheme
    val strength = LocalStyleTokens.current.glassStrength
    return if (colorScheme.background.luminance() < 0.5f) {
        colorScheme.onSurface.copy(alpha = (0.07f * strength).coerceIn(0.02f, 0.2f))
    } else {
        Color.White.copy(alpha = (0.40f + 0.22f * strength).coerceIn(0.4f, 0.92f))
    }
}

/** Soft hairline that is a little brighter at the top, like light catching the edge of glass. */
@Composable
fun glassEdgeBrush(): Brush {
    val onSurface = MaterialTheme.colorScheme.onSurface
    return remember(onSurface) {
        Brush.verticalGradient(listOf(onSurface.copy(alpha = 0.16f), onSurface.copy(alpha = 0.05f)))
    }
}

/** A frosted, rounded glass panel. Use for cards and sections that sit on the ambient backdrop. */
@Composable
fun Modifier.glassSurface(shape: Shape = GlassCardShape): Modifier {
    val fill = glassFillColor()
    val edge = glassEdgeBrush()
    return this
        .clip(shape)
        .background(fill)
        .border(width = 0.5.dp, brush = edge, shape = shape)
}

/**
 * One row of a grouped glass list. The first row gets rounded top corners, the last one rounded bottom
 * corners, and a lone row is rounded all around, so consecutive rows read as a single card.
 */
@Composable
fun Modifier.glassGroupItem(index: Int, count: Int): Modifier {
    return glassSurface(groupedShape(isFirst = index == 0, isLast = index == count - 1))
}

@Composable
private fun groupedShape(isFirst: Boolean, isLast: Boolean): Shape {
    val radius = LocalStyleTokens.current.cardRadius
    return RoundedCornerShape(
        topStart = if (isFirst) radius else 0.dp,
        topEnd = if (isFirst) radius else 0.dp,
        bottomStart = if (isLast) radius else 0.dp,
        bottomEnd = if (isLast) radius else 0.dp,
    )
}

/**
 * One row of a card-like list that is built from separate lazy items. Rows between a group's first and last
 * item are square, so neighbors read as one card, and every row but the last gets a hairline divider.
 */
@Composable
fun Modifier.glassListRow(
    isFirst: Boolean,
    isLast: Boolean,
    dividerInset: Dp = 16.dp,
): Modifier {
    val divider = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
    return this
        .padding(horizontal = 16.dp)
        .glassSurface(groupedShape(isFirst, isLast))
        .drawWithContent {
            drawContent()
            if (isLast) return@drawWithContent
            val inset = dividerInset.toPx()
            drawLine(
                color = divider,
                start = Offset(inset, size.height),
                end = Offset(size.width, size.height),
                strokeWidth = 0.5.dp.toPx(),
            )
        }
}

/** A glass card for a block of related rows. */
@Composable
fun GlassSection(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .glassSurface(),
        content = content,
    )
}

/**
 * Glass for a full-width bar (top app bar). Samples [LocalGlassHazeState] when there is one, and falls back to a
 * translucent surface otherwise.
 */
@Composable
fun Modifier.glassBar(): Modifier {
    val hazeState = LocalGlassHazeState.current
    val surface = MaterialTheme.colorScheme.surface
    val line = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
    val strength = LocalStyleTokens.current.glassStrength

    val glass = if (hazeState != null && !LocalPerformanceMode.current) {
        val style = remember(surface, strength) {
            cheapGlassStyle(surface.copy(alpha = (0.40f * strength).coerceIn(0.15f, 0.85f)), RoundedCornerShape(0.dp))
        }
        this.hazeGlass(input = HazeInput.Sources(hazeState), style = style)
    } else {
        this.background(surface.copy(alpha = 0.92f))
    }

    return glass.drawWithContent {
        drawContent()
        drawLine(
            color = line,
            start = Offset(0f, size.height),
            end = Offset(size.width, size.height),
            strokeWidth = 1f,
        )
    }
}

/**
 * Screen background: the theme color plus two very soft pools of the theme's accent colors. It gives the glass
 * something to refract. It is skipped on pure black (AMOLED) so black stays black.
 */
@Composable
fun Modifier.glassBackdrop(base: Color): Modifier {
    val colorScheme = MaterialTheme.colorScheme
    val accentA = colorScheme.primary
    val accentB = colorScheme.tertiary
    val strength = if (base.luminance() < 0.5f) 0.16f else 0.12f

    val backdrop = this.background(base)
    if (base == Color.Black) return backdrop

    return backdrop.drawBehind {
        drawRect(
            Brush.radialGradient(
                colors = listOf(accentA.copy(alpha = strength), Color.Transparent),
                center = Offset(size.width * 0.15f, size.height * 0.05f),
                radius = size.maxDimension * 0.75f,
            ),
        )
        drawRect(
            Brush.radialGradient(
                colors = listOf(accentB.copy(alpha = strength * 0.8f), Color.Transparent),
                center = Offset(size.width * 0.95f, size.height * 0.60f),
                radius = size.maxDimension * 0.70f,
            ),
        )
    }
}

/**
 * Blurs and dims whatever is behind a dialog window (Android 12+). Emits no UI. Call it from inside dialog
 * content; it does nothing outside a dialog window.
 */
@Composable
fun GlassDialogWindowEffect(
    blurRadius: Dp = 28.dp,
    dimAmount: Float = 0.32f,
) {
    val view = LocalView.current
    val blurRadiusPx = with(LocalDensity.current) { blurRadius.roundToPx() }

    SideEffect {
        val window = ((view as? DialogWindowProvider) ?: (view.parent as? DialogWindowProvider))?.window
            ?: return@SideEffect
        window.setDimAmount(dimAmount)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            window.addFlags(WindowManager.LayoutParams.FLAG_BLUR_BEHIND)
            window.attributes = window.attributes.also { it.blurBehindRadius = blurRadiusPx }
        }
    }
}
