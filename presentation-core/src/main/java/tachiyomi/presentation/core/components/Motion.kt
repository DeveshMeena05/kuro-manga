package tachiyomi.presentation.core.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.max
import kotlin.math.sin

/** True when the user enabled Performance mode: motion collapses to instant changes and blur is skipped. */
val LocalPerformanceMode = staticCompositionLocalOf { false }

/** Toggle with a thumb that squashes while pressed and while travelling. */
@Composable
fun SquashSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    val perf = LocalPerformanceMode.current
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val progress = animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = if (perf) snap() else spring(dampingRatio = 0.55f, stiffness = 520f),
        label = "switchProgress",
    )
    val press = animateFloatAsState(
        targetValue = if (pressed && !perf) 1f else 0f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
        label = "switchPress",
    )

    val scheme = MaterialTheme.colorScheme
    val trackOn = scheme.primary
    val trackOff = scheme.surfaceContainerHighest
    val thumbOn = scheme.onPrimary
    val thumbOff = scheme.outline
    val outline = scheme.outline
    val alpha = if (enabled) 1f else 0.38f

    val toggle = if (onCheckedChange != null) {
        Modifier.toggleable(
            value = checked,
            enabled = enabled,
            role = Role.Switch,
            interactionSource = interaction,
            indication = null,
            onValueChange = onCheckedChange,
        )
    } else {
        Modifier
    }

    Canvas(modifier.size(52.dp, 32.dp).then(toggle)) {
        val p = progress.value
        val pc = p.coerceIn(0f, 1f)
        val squash = max(press.value, sin(PI * pc).toFloat())

        drawRoundRect(
            color = lerp(trackOff, trackOn, pc).copy(alpha = alpha),
            cornerRadius = CornerRadius(size.height / 2f),
        )
        if (pc < 1f) {
            drawRoundRect(
                color = outline.copy(alpha = (1f - pc) * alpha),
                cornerRadius = CornerRadius(size.height / 2f),
                style = Stroke(2.dp.toPx()),
            )
        }

        val d = lerp(16.dp.toPx(), 24.dp.toPx(), pc)
        val w = d + 10.dp.toPx() * squash
        val h = d - 3.dp.toPx() * squash
        val pad = lerp(8.dp.toPx(), 4.dp.toPx(), pc)
        val left = lerp(pad, size.width - 4.dp.toPx() - w, p)
        drawRoundRect(
            color = lerp(thumbOff, thumbOn, pc).copy(alpha = alpha),
            topLeft = Offset(left, (size.height - h) / 2f),
            size = Size(w, h),
            cornerRadius = CornerRadius(h / 2f),
        )
    }
}

private fun lerp(a: Float, b: Float, t: Float) = a + (b - a) * t

/** Content leans toward the finger and shrinks slightly while pressed, then springs back. */
@Composable
fun Modifier.magnetic(strength: Float = 10f): Modifier {
    if (LocalPerformanceMode.current) return this
    val offset = remember { Animatable(Offset.Zero, Offset.VectorConverter) }
    val scale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()
    val maxPx = with(LocalDensity.current) { strength.dp.toPx() }

    return this
        .pointerInput(maxPx) {
            awaitEachGesture {
                awaitFirstDown(requireUnconsumed = false)
                scope.launch { scale.animateTo(0.96f, spring(stiffness = Spring.StiffnessMedium)) }
                do {
                    val event = awaitPointerEvent(PointerEventPass.Initial)
                    val change = event.changes.firstOrNull() ?: break
                    val dx = ((change.position.x / size.width) - 0.5f).coerceIn(-0.5f, 0.5f) * 2f
                    val dy = ((change.position.y / size.height) - 0.5f).coerceIn(-0.5f, 0.5f) * 2f
                    scope.launch { offset.snapTo(Offset(dx * maxPx, dy * maxPx * 0.6f)) }
                } while (event.changes.any { it.pressed })
                scope.launch { offset.animateTo(Offset.Zero, spring(0.4f, 320f)) }
                scope.launch { scale.animateTo(1f, spring(0.45f, 400f)) }
            }
        }
        .graphicsLayer {
            translationX = offset.value.x
            translationY = offset.value.y
            scaleX = scale.value
            scaleY = scale.value
        }
}

/** Reveals the field from its trailing edge when it first appears (search expand). */
@Composable
fun Modifier.searchExpand(): Modifier {
    if (LocalPerformanceMode.current) return this
    val p = remember { Animatable(0f) }
    LaunchedEffect(Unit) { p.animateTo(1f, spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)) }
    return this.drawWithContent {
        val v = p.value
        if (v >= 1f) {
            drawContent()
        } else {
            clipRect(left = size.width * (1f - v.coerceIn(0f, 1f))) {
                this@drawWithContent.drawContent()
            }
        }
    }
}

/** One shared progress value for every placeholder in a skeleton. Static in Performance mode. */
@Composable
fun rememberShimmerProgress(): State<Float> {
    if (LocalPerformanceMode.current) {
        return remember {
            object : State<Float> {
                override val value = -1f
            }
        }
    }
    return rememberInfiniteTransition(label = "shimmer").animateFloat(
        initialValue = -0.6f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(tween(1100, easing = LinearEasing)),
        label = "shimmerProgress",
    )
}

@Composable
fun Modifier.shimmer(progress: State<Float>): Modifier {
    val base = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
    val highlight = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.16f)
    return this.drawBehind {
        val x = progress.value
        if (x == -1f) {
            drawRect(base)
        } else {
            val start = size.width * x
            drawRect(
                Brush.linearGradient(
                    colors = listOf(base, highlight, base),
                    start = Offset(start, 0f),
                    end = Offset(start + size.width * 0.6f, 0f),
                ),
            )
        }
    }
}
