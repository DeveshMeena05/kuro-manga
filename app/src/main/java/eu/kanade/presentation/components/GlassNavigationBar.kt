package eu.kanade.presentation.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInParent
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.hazeGlass
import kotlinx.coroutines.launch
import tachiyomi.presentation.core.components.LocalPerformanceMode
import tachiyomi.presentation.core.components.cheapGlassStyle
import tachiyomi.presentation.core.theme.LocalStyleTokens

private val GlassNavigationBarHeight = 64.dp
private val GlassNavigationBarMargin = 12.dp
private val PillInsetX = 2.dp
private val PillInsetY = 6.dp

/** Space the floating bar covers at the bottom of the screen, above the system navigation bar. */
val GlassNavigationBarInset: Dp = GlassNavigationBarHeight + GlassNavigationBarMargin * 2

/** Cell bounds of the selected item, reported by the item and consumed by the bar's gliding pill. */
@Stable
private class PillTarget {
    var left by mutableFloatStateOf(-1f)
    var width by mutableFloatStateOf(0f)
}

private val LocalPillTarget = compositionLocalOf<PillTarget?> { null }

/**
 * Floating capsule tab bar. [hazeState] must be the state of the `hazeSource` that wraps the content behind it.
 * A single pill glides between the selected items.
 */
@Composable
fun GlassNavigationBar(
    hazeState: HazeState,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    val perf = LocalPerformanceMode.current
    val surface = MaterialTheme.colorScheme.surface
    val pillColor = if (LocalStyleTokens.current.isOneUi) {
        MaterialTheme.colorScheme.primary.copy(alpha = 0.20f)
    } else {
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.10f)
    }
    val hazeStyle = remember(surface) { cheapGlassStyle(surface.copy(alpha = 0.38f), CircleShape) }
    val edge = remember {
        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.35f), Color.White.copy(alpha = 0.06f)))
    }

    val target = remember { PillTarget() }
    val pillLeft = remember { Animatable(0f) }
    val pillWidth = remember { Animatable(0f) }
    LaunchedEffect(target.left, target.width, perf) {
        if (target.left < 0f) return@LaunchedEffect
        val firstPlacement = pillWidth.value == 0f
        if (perf || firstPlacement) {
            pillLeft.snapTo(target.left)
            pillWidth.snapTo(target.width)
        } else {
            val glide = spring<Float>(dampingRatio = 0.8f, stiffness = 700f)
            launch { pillLeft.animateTo(target.left, glide) }
            launch { pillWidth.animateTo(target.width, glide) }
        }
    }

    val surfaceModifier = if (perf) {
        Modifier.clip(CircleShape).background(surface.copy(alpha = 0.94f))
    } else {
        Modifier
            .clip(CircleShape)
            .hazeGlass(input = HazeInput.Sources(hazeState), style = hazeStyle)
    }

    CompositionLocalProvider(LocalPillTarget provides target) {
        Row(
            modifier = modifier
                .height(GlassNavigationBarHeight)
                .border(width = 0.5.dp, brush = edge, shape = CircleShape)
                .then(surfaceModifier)
                .padding(horizontal = 6.dp)
                .drawBehind {
                    val w = pillWidth.value
                    if (w <= 0f) return@drawBehind
                    val insetX = PillInsetX.toPx()
                    val insetY = PillInsetY.toPx()
                    val h = size.height - insetY * 2
                    drawRoundRect(
                        color = pillColor,
                        topLeft = Offset(pillLeft.value + insetX, insetY),
                        size = Size(w - insetX * 2, h),
                        cornerRadius = CornerRadius(h / 2f),
                    )
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly,
            content = content,
        )
    }
}

@Composable
fun RowScope.GlassNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    badge: (@Composable () -> Unit)? = null,
) {
    val perf = LocalPerformanceMode.current
    val pill = LocalPillTarget.current
    val onSurface = MaterialTheme.colorScheme.onSurface
    val emphasis = animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = if (perf) snap() else tween(180),
        label = "glassNavItemEmphasis",
    )
    val scope = rememberCoroutineScope()
    val cell = remember { FloatArray(2) }
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed && !perf) 0.90f else 1f,
        animationSpec = spring(dampingRatio = 0.5f, stiffness = Spring.StiffnessMedium),
        label = "glassNavItemPress",
    )

    Column(
        modifier = modifier
            .weight(1f)
            .fillMaxHeight()
            .onGloballyPositioned {
                cell[0] = it.positionInParent().x
                cell[1] = it.size.width.toFloat()
                if (selected && pill != null) {
                    if (pill.left != cell[0]) pill.left = cell[0]
                    if (pill.width != cell[1]) pill.width = cell[1]
                }
            }
            .padding(vertical = PillInsetY, horizontal = PillInsetX)
            .clip(CircleShape)
            .selectable(
                selected = selected,
                interactionSource = interaction,
                indication = null,
                role = Role.Tab,
                onClick = {
                    // Start the pill glide right away, then hand the heavy page switch to a later frame.
                    if (!selected && pill != null && cell[1] > 0f) {
                        pill.left = cell[0]
                        pill.width = cell[1]
                    }
                    scope.launch {
                        if (!perf) repeat(2) { withFrameNanos { } }
                        onClick()
                    }
                },
            )
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
                alpha = 0.55f + 0.45f * emphasis.value
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        CompositionLocalProvider(LocalContentColor provides onSurface) {
            if (badge != null) {
                BadgedBox(badge = { badge() }, content = { icon() })
            } else {
                icon()
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
