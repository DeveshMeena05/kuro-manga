package eu.kanade.presentation.manga.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import tachiyomi.presentation.core.components.rememberShimmerProgress
import tachiyomi.presentation.core.components.shimmer

/** Placeholder shown while a comic/manhwa loads; the real screen fades in over it. */
@Composable
fun MangaSkeleton(modifier: Modifier = Modifier) {
    val progress = rememberShimmerProgress()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Bone(progress, Modifier.width(110.dp).height(160.dp), 12.dp)
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Bone(progress, Modifier.fillMaxWidth().height(24.dp))
                Bone(progress, Modifier.fillMaxWidth(0.6f).height(16.dp))
                Bone(progress, Modifier.fillMaxWidth(0.4f).height(16.dp))
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            repeat(3) { Bone(progress, Modifier.size(56.dp), 28.dp) }
        }
        Bone(progress, Modifier.fillMaxWidth().height(14.dp))
        Bone(progress, Modifier.fillMaxWidth(0.85f).height(14.dp))
        Spacer(Modifier.height(4.dp))
        repeat(6) { Bone(progress, Modifier.fillMaxWidth().height(48.dp), 10.dp) }
    }
}

@Composable
private fun Bone(progress: State<Float>, modifier: Modifier, radius: Dp = 6.dp) {
    Box(modifier.clip(RoundedCornerShape(radius)).shimmer(progress))
}
