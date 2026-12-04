package io.github.darkxace01.unroll.home

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import io.github.darkxace01.unroll.templates.Featured
import io.github.darkxace01.unroll.templates.Showcase
import io.github.darkxace01.unroll.ui.Design
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.github.darkxace01.unroll.app
import io.github.darkxace01.unroll.data.NewProject
import io.github.darkxace01.unroll.model.Project
import io.github.darkxace01.unroll.ui.maxPick
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HomeScreen(onOpen: (String) -> Unit, onSettings: () -> Unit, onTemplates: (String?) -> Unit) {
    val app = LocalContext.current.app
    val scope = rememberCoroutineScope()
    val projects by app.store.projects.collectAsStateWithLifecycle()
    var busy by remember { mutableStateOf(false) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.PickMultipleVisualMedia(maxPick())) { uris ->
        if (uris.isNotEmpty()) scope.launch {
            busy = true
            val p = NewProject.create(app, uris)
            busy = false
            onOpen(p.id)
        }
    }

    LazyVerticalGrid(
        GridCells.Fixed(2),
        Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding().navigationBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column {
                Row(Modifier.fillMaxWidth().padding(top = 10.dp, start = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("Unroll", style = MaterialTheme.typography.displayMedium, modifier = Modifier.weight(1f))
                    IconButton(onClick = onSettings) { Icon(Icons.Outlined.Settings, "Settings") }
                }
                Text(
                    "Photos that flow from one slide to the next.",
                    style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 2.dp, bottom = 18.dp),
                )
                Showcase(Featured.hero, onPick = { onTemplates(it.id) }, height = 300.dp)
                Button(
                    onClick = { pick.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }, enabled = !busy,
                    shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().padding(top = 22.dp).height(56.dp),
                ) { Text(if (busy) "Laying out…" else "New carousel from photos", style = MaterialTheme.typography.titleMedium) }
                Row(Modifier.padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = { onTemplates(null) }, shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).height(48.dp)) { Text("Templates", maxLines = 1) }
                    OutlinedButton(onClick = { scope.launch { onOpen(NewProject.blank(app).id) } }, shape = RoundedCornerShape(16.dp), modifier = Modifier.weight(1f).height(48.dp)) { Text("Blank", maxLines = 1) }
                }
                if (projects.isEmpty()) {
                    Text(
                        "Pick photos from a trip, a day out, anything. Unroll lays them across slides that flow into each other when you swipe. Free, no watermark.",
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 22.dp, start = 2.dp),
                    )
                } else {
                    Row(Modifier.padding(top = 30.dp, start = 2.dp), verticalAlignment = Alignment.Bottom) {
                        Text("Your carousels", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.weight(1f))
                        Text("${projects.size}", style = Design.fact, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(bottom = 4.dp))
                    }
                }
            }
        }
        items(projects, key = { it.id }) { p ->
            var menu by remember { mutableStateOf(false) }
            Column(Modifier.combinedClickable(onClick = { onOpen(p.id) }, onLongClick = { menu = true })) {
                Thumb(p)
                Text(p.name, maxLines = 1, overflow = TextOverflow.Ellipsis, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(top = 8.dp, start = 2.dp))
                Text("${p.slides} slides · ${p.ratio.label}", style = Design.fact, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(start = 2.dp, top = 2.dp))
                DropdownMenu(menu, { menu = false }) {
                    DropdownMenuItem({ Text("Duplicate") }, onClick = { menu = false; scope.launch { app.store.duplicate(p.id) } })
                    DropdownMenuItem({ Text("Delete") }, onClick = { menu = false; scope.launch { app.store.delete(p.id) } })
                }
            }
        }
    }
}

/** The first slide, small. Re-rendered when the project changes. */
@Composable
private fun Thumb(p: Project) {
    val app = LocalContext.current.app
    val bmp by produceState<Bitmap?>(null, p.updated) { value = runCatching { app.exporter.renderSlide(p, 0, 0.3f) }.getOrNull() }
    Box(Modifier.fillMaxWidth().aspectRatio(p.slideW.toFloat() / p.slideH).shadow(2.dp, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp)).background(MaterialTheme.colorScheme.surfaceVariant)) {
        bmp?.let { Image(it.asImageBitmap(), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop) }
    }
}
