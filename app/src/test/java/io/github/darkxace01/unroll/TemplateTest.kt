package io.github.darkxace01.unroll

import io.github.darkxace01.unroll.data.ProjectJson
import io.github.darkxace01.unroll.model.ColorRole
import io.github.darkxace01.unroll.model.MAX_SLIDES
import io.github.darkxace01.unroll.model.NewPhoto
import io.github.darkxace01.unroll.model.PhotoItem
import io.github.darkxace01.unroll.model.Ratio
import io.github.darkxace01.unroll.model.StickerItem
import io.github.darkxace01.unroll.model.Stickers
import io.github.darkxace01.unroll.model.Templates
import io.github.darkxace01.unroll.model.TextItem
import io.github.darkxace01.unroll.model.Themes
import io.github.darkxace01.unroll.model.TripInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class TemplateTest {
    private var n = 0
    private fun id() = "i${n++}"
    private fun photos(k: Int) = (0 until k).map { NewPhoto("content://p/$it", if (it % 3 == 0) 3000 else 4000, if (it % 3 == 0) 4000 else 3000) }
    private val info = TripInfo("Lisbon", "12–16 May", "Lisbon", 5)
    // Story templates join the gallery once their photos are bundled; their layouts are checked from day one.
    private val every = (Templates.everything + io.github.darkxace01.unroll.model.Stories.all).distinctBy { it.id }

    @Test fun oneTemplatePerStoryAndIdsAreUnique() {
        val ts = Templates.everything
        assertEquals(ts.size, ts.map { it.id }.toSet().size)
        assertEquals(io.github.darkxace01.unroll.model.Stories.ready.size, ts.size)
        // Every template shows its own shoot: no two share one.
        assertEquals(ts.size, ts.mapNotNull { it.shoot }.toSet().size)
        assertEquals(every.size, every.map { it.id }.toSet().size)
    }

    @Test fun noPhotoIsInTwoTemplates() {
        val credits = File("src/main/assets/samples/credits.json").readText()
        val sources = Regex("\"source\": \"([^\"?]+)").findAll(credits).map { it.groupValues[1] }.toList()
        assertEquals(sources.groupBy { it }.filterValues { it.size > 1 }.keys.toString(), sources.size, sources.toSet().size)
        // And every template's shoot is bundled.
        for (t in Templates.everything) assertTrue("${t.id}: no photos for ${t.shoot}", credits.contains("\"shoot\": \"${t.shoot}\""))
    }

    @Test fun everyTemplateStretchesToAnyNumberOfPhotos() {
        for (t in every) for (k in listOf(0, 1, 3, 8, 25)) {
            val p = Templates.build(t, photos(k), info, "p", "x", 0, ::id)
            assertTrue("${t.id} with $k: ${p.slides} slides", p.slides in 1..MAX_SLIDES)
            val placed = p.items.filterIsInstance<PhotoItem>()
            // A twin (the blurred copy behind a photo) is the same photo, not another one.
            val filled = placed.filterNot { it.isEmpty || io.github.darkxace01.unroll.model.isTwin(it.id) }
            // Every photo is used unless the carousel hit the 20-slide limit.
            if (p.slides < MAX_SLIDES) assertEquals("${t.id} with $k", k, filled.size)
            if (k == 0) assertTrue("${t.id} has slots", placed.isNotEmpty() && placed.all { it.isEmpty })
            assertEquals("${t.id}: unique ids", p.items.size, p.items.map { it.id }.toSet().size)
            // Nothing lands off the canvas.
            for (it in p.items) {
                val b = it.frame.bounds()
                assertTrue("${t.id} ${it.id} at ${b}", b.cx >= -10f && b.cx <= p.width + 10f && b.cy >= -10f && b.cy <= p.height + 10f)
            }
        }
    }

    @Test fun tokensAreFilledIn() {
        for (t in every) {
            val p = Templates.build(t, photos(4), info, "p", "x", 0, ::id)
            for (txt in p.items.filterIsInstance<TextItem>()) assertFalse("${t.id}: ${txt.text}", txt.text.contains('{'))
            for (st in p.items.filterIsInstance<StickerItem>()) assertFalse("${t.id}: ${st.text}", st.text.orEmpty().contains('{'))
        }
    }

    @Test fun everyStickerATemplateUsesExists() {
        for (t in every) {
            val p = Templates.build(t, photos(6), info, "p", "x", 0, ::id)
            for (st in p.items.filterIsInstance<StickerItem>()) assertNotNull("${t.id}: ${st.sticker}", Stickers.byId(st.sticker))
        }
    }

    @Test fun everyTemplateWorksInEveryFormat() {
        for (t in every) for (r in Ratio.entries) {
            val p = Templates.build(t, photos(5), info, "p", "x", 0, ::id, ratio = r)
            assertEquals(r, p.ratio)
            assertTrue(t.id, p.items.isNotEmpty())
        }
    }

    @Test fun searchFindsTemplates() {
        assertTrue(Templates.everything.any { it.matches("beach") })
        assertTrue(Templates.everything.any { it.matches("paris") })
        assertTrue(Templates.everything.none { it.matches("zzzz") })
    }

    @Test fun everyTemplateSurvivesSaving() {
        for (t in every) {
            val p = Templates.build(t, photos(5), info, "p", "x", 0, ::id)
            assertEquals(t.id, ProjectJson.decode(ProjectJson.encode(p)), p)
        }
    }

    @Test fun switchingThemeRecoloursRoleItems() {
        val t = io.github.darkxace01.unroll.model.Stories.all.first { it.layout == "journal" }
        val p = Templates.build(t, photos(3), info, "p", "x", 0, ::id)
        val text = p.items.filterIsInstance<TextItem>().first { it.colorRole == ColorRole.Ink }
        assertEquals(t.theme.ink, p.color(text.color, text.colorRole))
        val q = p.copy(theme = Themes.Midnight)
        assertEquals(Themes.Midnight.ink, q.color(text.color, text.colorRole))
        assertEquals(Themes.Midnight.head, q.font(text.font, text.fontRole).takeIf { text.fontRole == io.github.darkxace01.unroll.model.FontRole.Head } ?: Themes.Midnight.head)
    }

    @Test fun slotsListsEmptyOnes() {
        val p = Templates.build(io.github.darkxace01.unroll.model.Stories.all.first(), emptyList(), info, "p", "x", 0, ::id)
        assertEquals(p.items.filterIsInstance<PhotoItem>().count { !io.github.darkxace01.unroll.model.isTwin(it.id) }, p.slots().size)
    }
}
