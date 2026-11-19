package io.github.darkxace01.unroll.templates

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.darkxace01.unroll.model.Template
import io.github.darkxace01.unroll.model.Templates
import io.github.darkxace01.unroll.ui.Design
import kotlinx.coroutines.delay

/** The templates shown off first, on Home and at the top of the gallery: whole stories, best first. */
object Featured {
    private val ids = listOf(
        "st-journal-paris", "st-letter-city_couple", "st-recap-autumn", "st-journal-van_couple", "st-timeline-dayinlife",
        "st-letter-winter_magic", "st-letter-rome", "st-feature-beach", "st-files-van_solo", "st-corners-van_couple",
        "st-files-tokyo", "st-letter-winter", "st-corners-paris", "st-scrap-rome", "st-clean-beach",
        // Until every story's photos are in, the photo-first shoots fill in.
        "pf-torn-van_couple", "pf-blur-winter_magic", "pf-editorial-city_couple", "pf-clip-van_solo", "pf-mono-wedding_dance",
        "pf-pano-van_couple", "pf-prints-city_couple",
    )
    val hero: List<Template> by lazy { ids.mapNotNull { Templates.byId(it) }.take(7) }
}

private val glide = CubicBezierEasing(0.45f, 0f, 0.4f, 1f)

/**
 * A whole carousel at a glance: the template's slides side by side, gliding slowly from the first to
 * the last so you see it flow across the cuts, then on to the next one. Swipe to skip, tap to open.
 */
@Composable
fun Showcase(list: List<Template>, onPick: (Template) -> Unit, modifier: Modifier = Modifier, height: Dp = 300.dp) {
    if (list.isEmpty()) return
    val pager = rememberPagerState { list.size }
    Column(modifier) {
        HorizontalPager(pager, Modifier.fillMaxWidth().height(height), pageSpacing = 12.dp, contentPadding = PaddingValues(0.dp)) { page ->
            val t = list[page]
            val pan = remember(t.id) { Animatable(0f) }
            val current = pager.currentPage == page && !pager.isScrollInProgress
            LaunchedEffect(current) {
                if (!current) return@LaunchedEffect
                delay(700)
                pan.animateTo(1f, tween(((1f - pan.value) * 9000).toInt().coerceAtLeast(1), easing = glide))
                delay(900)
                pager.animateScrollToPage((page + 1) % list.size)
                pan.snapTo(0f)
            }
            BoxWithConstraints(Modifier.fillMaxSize().clip(RoundedCornerShape(18.dp)).clickable { onPick(t) }) {
                val shown = minOf(6, Previews.slides(t))
                val stripW = maxHeight * (t.ratio.slideW.toFloat() / t.ratio.slideH) * shown
                val travel = (stripW - maxWidth).coerceAtLeast(0.dp)
                Box(
                    Modifier.wrapContentWidth(Alignment.Start, unbounded = true).requiredWidth(stripW).fillMaxHeight()
                        .graphicsLayer { translationX = -travel.toPx() * pan.value },
                ) {
                    SlideImage(t, t.theme, t.ratio, 0, shown, Modifier.fillMaxSize())
                    // Faint hairlines where Instagram cuts, so it reads as one post of several slides.
                    Canvas(Modifier.fillMaxSize()) {
                        for (k in 1 until shown) {
                            val x = size.width * k / shown
                            drawLine(Color(0x55FFFFFF), Offset(x, 0f), Offset(x, size.height), 1.dp.toPx())
                        }
                    }
                }
            }
        }
        val t = list[pager.currentPage.coerceIn(0, list.lastIndex)]
        Row(Modifier.fillMaxWidth().padding(top = 12.dp, start = 2.dp, end = 2.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(t.name.substringBefore(" · "), style = MaterialTheme.typography.headlineSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(
                    "${t.name.substringAfter(" · ", "").lowercase().ifEmpty { t.category.label.lowercase() }} · ${Previews.slides(t)} slides · ${t.sample} photos",
                    style = Design.fact, color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Dots(list.size, pager.currentPage, light = false)
        }
    }
}
