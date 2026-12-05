package io.github.darkxace01.unroll.ui

import android.os.Build
import android.provider.MediaStore
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.util.Locale

/** Material, dressed in [Design]: paper, ink, serif titles, and the pencil red for the main action. Follows the system's dark mode. */
@Composable
fun UnrollTheme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (dark) darkColorScheme(
        primary = Design.Night.Pencil,
        onPrimary = Color.White,
        secondary = Design.Night.Ink,
        onSecondary = Design.Night.Paper,
        background = Design.Night.Paper,
        surface = Design.Night.Paper,
        onBackground = Design.Night.Ink,
        onSurface = Design.Night.Ink,
        onSurfaceVariant = Design.Night.Muted,
        surfaceVariant = Design.Night.Sunk,
        surfaceContainerLowest = Design.Night.Card,
        surfaceContainerLow = Design.Night.Card,
        surfaceContainer = Color(0xFF1A1A1A),
        surfaceContainerHigh = Color(0xFF1F1F1F),
        surfaceContainerHighest = Color(0xFF2A2A2A),
        surfaceTint = Color.Transparent,
        primaryContainer = Design.Night.Sunk,
        onPrimaryContainer = Design.Night.Ink,
        secondaryContainer = Design.Night.Sunk,
        onSecondaryContainer = Design.Night.Ink,
        tertiaryContainer = Design.Night.PencilWash,
        onTertiaryContainer = Design.Night.Ink,
        outline = Color(0xFF4A4A48),
        outlineVariant = Design.Night.Hairline,
    ) else lightColorScheme(
        primary = Design.Pencil,
        onPrimary = Color.White,
        secondary = Design.Ink,
        onSecondary = Color.White,
        background = Design.Paper,
        surface = Design.Paper,
        onBackground = Design.Ink,
        onSurface = Design.Ink,
        onSurfaceVariant = Design.Muted,
        // Every container neutral and warm, so menus, sheets and chips never pick up Material's lavender.
        surfaceVariant = Design.Sunk,
        surfaceContainerLowest = Design.Card,
        surfaceContainerLow = Design.Card,
        surfaceContainer = Color(0xFFFBFAF8),
        surfaceContainerHigh = Color(0xFFFBFAF8),
        surfaceContainerHighest = Color(0xFFEFEDE8),
        surfaceTint = Color.Transparent,
        primaryContainer = Design.Sunk,
        onPrimaryContainer = Design.Ink,
        secondaryContainer = Design.Sunk,
        onSecondaryContainer = Design.Ink,
        tertiaryContainer = Design.PencilWash,
        onTertiaryContainer = Design.Ink,
        outline = Color(0xFFC9C7C1),
        outlineVariant = Design.Hairline,
    )
    MaterialTheme(colorScheme = colors, typography = Design.typography) {
        // Text outside a Surface takes the ink of the current look (Compose's default is black, unreadable at night).
        androidx.compose.runtime.CompositionLocalProvider(androidx.compose.material3.LocalContentColor provides colors.onBackground, content = content)
    }
}

/** A thin edge that shows on both paper and night: swatches, tiles, chips. */
@Composable
fun edge(alpha: Float = 0.2f): Color = MaterialTheme.colorScheme.onSurface.copy(alpha = alpha)

/** Colours offered everywhere a colour is picked. */
val Swatches: List<Long> = listOf(
    0xFFFFFFFF, 0xFFF4F3EF, 0xFFE8E2D6, 0xFFD9CBB0, 0xFFB08D6A, 0xFF6B4F3A,
    0xFF1D1E22, 0xFF55575F, 0xFFA3A5AB, 0xFFD4432A, 0xFFE8875C, 0xFFF2B33D,
    0xFF8DB580, 0xFF3F7D58, 0xFF7FB7C9, 0xFF2F6FED, 0xFF1B2142, 0xFFB78FD6,
    0xFFF1B7C3, 0xFF000000,
)

@Composable
fun ColorRow(selected: Long?, onPick: (Long) -> Unit, modifier: Modifier = Modifier, colors: List<Long> = Swatches) {
    Row(modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        colors.forEach { c ->
            Box(
                Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color(c.toInt()))
                    .border(if (c == selected) 3.dp else 1.dp, if (c == selected) Color(0xFF2F6FED) else edge(), CircleShape)
                    .clickable { onPick(c) },
            )
        }
    }
}

@Composable
fun SliderRow(label: String, value: Float, range: ClosedFloatingPointRange<Float>, onChange: (Float) -> Unit, onDone: () -> Unit = {}, format: (Float) -> String = { pct(it, range) }) {
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            Text(format(value), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Slider(value = value, onValueChange = onChange, valueRange = range, onValueChangeFinished = onDone)
    }
}

private fun pct(v: Float, range: ClosedFloatingPointRange<Float>): String =
    if (range.start < 0f) String.format(Locale.US, "%+d", (v * 100).toInt()) else "${(v * 100 / range.endInclusive.coerceAtLeast(0.0001f)).toInt()}"

@Composable
fun <T> ChipRow(options: List<T>, selected: T?, label: (T) -> String, onPick: (T) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { o -> FilterChip(selected = o == selected, onClick = { onPick(o) }, label = { Text(label(o)) }) }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(text, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 12.dp, bottom = 6.dp))
}

@Composable
fun Gap(w: Int = 8) = Box(Modifier.width(w.dp))

/** How many photos the system picker may return at once. */
fun maxPick(): Int = if (Build.VERSION.SDK_INT >= 33) minOf(60, MediaStore.getPickImagesMaxLimit()) else 60
