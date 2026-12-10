package eu.kanade.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass

private val GlassNavigationBarHeight = 64.dp
private val GlassNavigationBarMargin = 12.dp

/** Space the floating bar covers at the bottom of the screen, above the system navigation bar. */
val GlassNavigationBarInset: Dp = GlassNavigationBarHeight + GlassNavigationBarMargin * 2

/**
 * Floating capsule tab bar. [hazeState] must be the state of the `hazeSource` that wraps the content behind it.
 */
@Composable
fun GlassNavigationBar(
    hazeState: HazeState,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    val surface = MaterialTheme.colorScheme.surface
    val glassStyle = remember(surface) {
        GlassStyle.regular.then {
            tint(surface.copy(alpha = 0.30f))
            shape(CircleShape)
        }
    }
    val edge = remember {
        Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.35f), Color.White.copy(alpha = 0.06f)))
    }

    Row(
        modifier = modifier
            .height(GlassNavigationBarHeight)
            .border(width = 0.5.dp, brush = edge, shape = CircleShape)
            .hazeGlass(
                input = HazeInput.Sources(hazeState),
                style = glassStyle,
            )
            .padding(horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly,
        content = content,
    )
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
    val onSurface = MaterialTheme.colorScheme.onSurface
    val contentColor by animateColorAsState(
        targetValue = if (selected) onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
        label = "glassNavItemContent",
    )
    val pillColor by animateColorAsState(
        targetValue = if (selected) onSurface.copy(alpha = 0.10f) else Color.Transparent,
        label = "glassNavItemPill",
    )

    Column(
        modifier = modifier
            .weight(1f)
            .fillMaxHeight()
            .padding(vertical = 6.dp, horizontal = 2.dp)
            .clip(CircleShape)
            .background(pillColor)
            .selectable(selected = selected, onClick = onClick, role = Role.Tab),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        CompositionLocalProvider(LocalContentColor provides contentColor) {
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
