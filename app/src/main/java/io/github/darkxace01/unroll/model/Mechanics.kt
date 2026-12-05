package io.github.darkxace01.unroll.model

import io.github.darkxace01.unroll.model.Stories.Story
import kotlin.math.atan2
import kotlin.math.ceil
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * The second family of story designs: carousels where the swipe itself is the trick (a washing line, a till
 * roll, a folded poster, a film strip running through every slide) and ones built from the photos' own
 * facts (a proof sheet marked up in grease pencil, the colours in each photo, a calendar, the numbers).
 * Each one is its own idea; no two are the same layout in another colour.
 *
 * Coordinates as in [TemplateBuilder]: x in slide widths, y as a fraction of the height.
 */
internal object Mechanics {

    val names = listOf(
        "line", "receipt", "fold", "contact", "chips", "closer", "arch", "tiles", "strip", "museum", "magazine",
        "album", "movie", "chat", "calendar", "numbers", "spiral", "countdown", "field", "menu", "bingo",
        "letters", "comic", "versus", "card", "zine", "rings",
    )

    val tags = mapOf(
        "line" to "clothesline washing line string pegs prints hanging seamless",
        "receipt" to "receipt till roll mono typewriter list total seamless",
        "fold" to "folded poster map guide fold-out numbered spots",
        "contact" to "contact sheet proof film negatives grease pencil picks photographer",
        "chips" to "colour palette paint chips swatches hex colours",
        "closer" to "zoom detail loupe closer magnify look closer",
        "arch" to "arch window cut-out paper frame minimal",
        "tiles" to "tiles grid split cut pieces puzzle editorial",
        "strip" to "film strip 35mm negative diagonal seamless",
        "museum" to "museum gallery exhibition frames wall placard art",
        "magazine" to "magazine cover issue contents editorial feature",
        "album" to "album vinyl record tracklist music cover",
        "movie" to "movie film cinema subtitles letterbox credits",
        "chat" to "chat messages texting bubbles conversation phone",
        "calendar" to "calendar month days dates planner",
        "numbers" to "in numbers stats recap count days photos",
        "spiral" to "notebook spiral lined paper sticky note handwritten",
        "countdown" to "top ranking countdown list numbers favourite",
        "field" to "field guide plates specimen botanical figures",
        "menu" to "menu tasting courses plates food dinner",
        "bingo" to "bingo card checklist squares game",
        "letters" to "letters alphabet giant type word spell photo inside typography",
        "comic" to "comic book strip panels speech bubbles fun cartoon pow",
        "versus" to "this or that versus poll quiz choose comments game",
        "card" to "trading card collectible stats series checklist game",
        "zine" to "zine cut and paste ransom note photocopy punk diy riso",
        "rings" to "circle ring round text type minimal portrait",
    )

    private const val PENCIL = 0xFFE5553AL
    private const val FILM_EDGE = 0xFFE8A33DL

    fun theme(st: Story, d: String): Theme? = when (d) {
        "line" -> Theme("Washing line", tint(st.soft, 0.55f), 0xFFFFFFFF, 0xFF2A2724, st.strong, 0xFF8A847C, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "receipt" -> Theme("Till roll", deep(st.strong), 0xFFF8F6F0, 0xFF1E1E1E, st.strong, 0xFF7A7A7A, FontKey.Mono, FontKey.Mono, FontKey.Hand)
        "fold" -> Theme("Fold-out", 0xFFF3EFE6, 0xFFF3EFE6, 0xFF1D1C1A, st.strong, 0xFF8A857C, FontKey.Condensed, FontKey.Grotesk, FontKey.Hand)
        "contact" -> Theme("Proof sheet", 0xFFF4F2EE, 0xFFFFFFFF, 0xFF141414, PENCIL, 0xFF8C8A86, FontKey.Grotesk, FontKey.Mono, FontKey.Marker)
        "chips" -> Theme("Paint chips", 0xFFEDEAE4, 0xFFFFFFFF, 0xFF1C1C1C, st.strong, 0xFF8E8A84, FontKey.Magazine, FontKey.Mono, FontKey.Hand)
        "closer" -> Theme("Loupe", 0xFF101010, 0xFFFFFFFF, 0xFFFFFFFF, PENCIL, 0xFFBDBDBD, FontKey.Condensed, FontKey.Mono, FontKey.Marker)
        "arch" -> Theme("Arch", tint(st.soft, 0.25f), 0xFFF1ECE3, 0xFF221F1C, st.strong, 0xFF8C847A, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "tiles" -> Theme("Tiles", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF151515, st.strong, 0xFF8E8E8E, FontKey.Magazine, FontKey.Mono, FontKey.Hand)
        "strip" -> Theme("Film strip", 0xFFE9E7E3, 0xFFFFFFFF, 0xFF141414, st.strong, 0xFF8A8782, FontKey.Condensed, FontKey.Mono, FontKey.Hand)
        "museum" -> Theme("Gallery wall", 0xFFE6E2DC, 0xFFFFFFFF, 0xFF1F1E1C, st.strong, 0xFF8B877F, FontKey.Elegant, FontKey.Grotesk, FontKey.ElegantItalic)
        "magazine" -> Theme("Issue", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF141414, st.strong, 0xFF8E8E8E, FontKey.Magazine, FontKey.Serif, FontKey.ElegantItalic)
        "album" -> Theme("Record", 0xFF161514, 0xFFF2EFEA, 0xFFF2EFEA, st.strong, 0xFF8D8A85, FontKey.Grotesk, FontKey.Grotesk, FontKey.Hand)
        "movie" -> Theme("Picture house", 0xFF0E0E0E, 0xFFF5F2EB, 0xFFF5F2EB, 0xFFF2D04B, 0xFF8A8780, FontKey.Elegant, FontKey.Serif, FontKey.ElegantItalic)
        "chat" -> Theme("Messages", 0xFFF4F4F2, 0xFFFFFFFF, 0xFF1C1C1E, st.strong, 0xFF8E8E93, FontKey.Grotesk, FontKey.Sans, FontKey.Hand)
        "calendar" -> Theme("Month planner", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF161616, st.strong, 0xFF9A9A9A, FontKey.Condensed, FontKey.Grotesk, FontKey.Hand)
        "numbers" -> Theme("Big numbers", tint(st.soft, 0.3f), 0xFFFFFFFF, 0xFF151515, st.strong, 0xFF6E6A63, FontKey.Condensed, FontKey.Grotesk, FontKey.Hand)
        "spiral" -> Theme("Notebook", 0xFFFDFCF8, 0xFFFDFCF8, 0xFF2B3A67, st.strong, 0xFFB9B6AE, FontKey.Hand, FontKey.Hand, FontKey.Hand)
        "countdown" -> Theme("Top ten", 0xFFF1EEE8, 0xFFFFFFFF, 0xFF141414, st.strong, 0xFF8E8A84, FontKey.Condensed, FontKey.Grotesk, FontKey.Hand)
        "field" -> Theme("Field guide", 0xFFF0EBDD, 0xFFFFFFFF, 0xFF2B2A26, 0xFF7A3B2E, 0xFF8B8577, FontKey.Elegant, FontKey.Typewriter, FontKey.ElegantItalic)
        "menu" -> Theme("Tasting menu", 0xFFF2EEE6, 0xFFFFFFFF, 0xFF2A2522, st.strong, 0xFF8C847A, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Elegant)
        "letters" -> Theme("Alphabet", tint(st.soft, 0.6f), 0xFFFFFFFF, 0xFF161616, st.strong, 0xFF8A867F, FontKey.Poster, FontKey.Grotesk, FontKey.Hand)
        "comic" -> Theme("Comic", tint(st.soft, 0.45f), 0xFFFFFFFF, 0xFF111111, 0xFFF7D63CL, 0xFF8A8782, FontKey.Poster, FontKey.Condensed, FontKey.Marker)
        "versus" -> Theme("This or that", 0xFFF3F1EC, 0xFFFFFFFF, 0xFF151515, st.strong, 0xFF8E8A84, FontKey.Poster, FontKey.Grotesk, FontKey.Marker)
        "card" -> Theme("Trading card", tint(st.soft, 0.35f), 0xFFFBFAF7, 0xFF161616, st.strong, 0xFF9A958D, FontKey.Condensed, FontKey.Mono, FontKey.Marker)
        "zine" -> Theme("Zine", 0xFFEDEBE6, 0xFFFFFFFF, 0xFF141414, 0xFFF0508CL, 0xFFCFC9BE, FontKey.Poster, FontKey.Typewriter, FontKey.Marker)
        "rings" -> Theme("Rings", tint(st.soft, 0.7f), 0xFFFFFFFF, 0xFF181818, st.strong, 0xFF8E8A84, FontKey.Grotesk, FontKey.Mono, FontKey.Hand)
        "bingo" -> Theme("Bingo", tint(st.soft, 0.2f), 0xFFFFFFFF, 0xFF1A1A1A, PENCIL, 0xFF8A8782, FontKey.Condensed, FontKey.Grotesk, FontKey.Marker)
        else -> null
    }

    fun build(b: TemplateBuilder, st: Story, d: String): Int = with(b) {
        when (d) {
            "line" -> line(st)
            "receipt" -> receipt(st)
            "fold" -> fold(st)
            "contact" -> contact(st)
            "chips" -> chips(st)
            "closer" -> closer(st)
            "arch" -> arch(st)
            "tiles" -> tiles(st)
            "strip" -> strip(st)
            "museum" -> museum(st)
            "magazine" -> magazine(st)
            "album" -> album(st)
            "movie" -> movie(st)
            "chat" -> chat(st)
            "calendar" -> calendar(st)
            "numbers" -> numbers(st)
            "spiral" -> spiral(st)
            "countdown" -> countdown(st)
            "field" -> field(st)
            "menu" -> menu(st)
            "letters" -> letters(st)
            "comic" -> comic(st)
            "versus" -> versus(st)
            "card" -> card(st)
            "zine" -> zine(st)
            "rings" -> rings(st)
            else -> bingo(st)
        }
    }

    // ---------------------------------------------------------------------------------------------
    // Helpers

    private val fade = Anim(AnimKind.Fade, 0f, 0.7f)
    private val rise = Anim(AnimKind.Rise, 0.15f, 0.6f)
    private val pop = Anim(AnimKind.Pop, 0.2f, 0.5f)
    private val swing = Anim(AnimKind.Drop, 0.1f, 0.6f)

    /** [c] lightened towards white by [k]. */
    private fun tint(c: Long, k: Float): Long {
        fun ch(s: Int) = (((c shr s) and 0xFF) + ((255 - ((c shr s) and 0xFF)) * k)).toLong()
        return 0xFF000000L or (ch(16) shl 16) or (ch(8) shl 8) or ch(0)
    }

    /** [c] darkened by about a third, for a deep backdrop. */
    private fun deep(c: Long): Long {
        fun ch(s: Int) = (((c shr s) and 0xFF) * 0.62f).toLong()
        return 0xFF000000L or (ch(16) shl 16) or (ch(8) shl 8) or ch(0)
    }

    /** Index of the photo placed next. */
    private val TemplateBuilder.i get() = count - remaining

    private fun nn(i: Int) = (i + 1).toString().padStart(2, '0')
    private fun lx(x: Float, w: Float) = x + w / 2
    private fun rx(x: Float, w: Float) = x - w / 2

    private fun roman(n: Int): String {
        val vals = intArrayOf(10, 9, 5, 4, 1)
        val syms = arrayOf("X", "IX", "V", "IV", "I")
        var k = n
        val sb = StringBuilder()
        for (j in vals.indices) while (k >= vals[j]) { sb.append(syms[j]); k -= vals[j] }
        return sb.toString()
    }

    /** Breaks [s] into lines of at most [n] characters, at spaces. */
    private fun wrap(s: String, n: Int): String {
        val out = StringBuilder()
        var line = 0
        for (word in s.split(' ')) {
            if (line > 0 && line + 1 + word.length > n) { out.append('\n'); line = 0 } else if (line > 0) { out.append(' '); line++ }
            out.append(word); line += word.length
        }
        return out.toString()
    }

    private fun TemplateBuilder.small(s: String, cx: Float, cy: Float, w: Float = 0.6f, size: Float = 24f, align: TextAlign = TextAlign.Center,
                                      color: ColorRole = ColorRole.Ink, face: FontKey? = null, spacing: Float = 0.06f, rotation: Float = 0f, lh: Float = 1.1f) =
        text(s, cx, cy, w, size, FontRole.Body, color, align, spacing = spacing, face = face, rotation = rotation, lineHeight = lh, anim = rise)

    /** The biggest size (up to [max]) at which [s] in capitals fits [w] slide widths. */
    private fun TemplateBuilder.fit(s: String, w: Float, max: Float, em: Float = 0.6f) = min(max, w * W / (em * s.length.coerceAtLeast(1)))

    private fun TemplateBuilder.set(t: TextItem, c: Long): TextItem { val n = t.copy(color = c, colorRole = null, fontRole = t.fontRole); items[items.indexOf(t)] = n; return n }
    private fun TemplateBuilder.set(s: ShapeItem, c: Long): ShapeItem { val n = s.copy(color = c, colorRole = null); items[items.indexOf(s)] = n; return n }
    private fun TemplateBuilder.shadowed(t: TextItem, sh: Float = 10f): TextItem { val n = t.copy(shadow = sh); items[items.indexOf(t)] = n; return n }

    /** A box from [l]..[r] (slides) × [t]..[b] (height). */
    private fun TemplateBuilder.box(l: Float, t: Float, r: Float, b: Float, color: ColorRole = ColorRole.Paper, rotation: Float = 0f, stroke: Float = 0f) =
        shape(ShapeKind.Rect, (l + r) / 2, (t + b) / 2, (r - l) * W, (b - t) * H, color, rotation, stroke)

    private fun TemplateBuilder.hline(x0: Float, x1: Float, y: Float, color: ColorRole = ColorRole.Ink, h: Float = 3f) =
        shape(ShapeKind.Line, (x0 + x1) / 2, y, (x1 - x0) * W, h, color)

    /** Bars of a barcode in [l]..[r] × [t]..[b], drawn from [seed]. */
    private fun TemplateBuilder.barcode(l: Float, t: Float, r: Float, b: Float, seed: Int, color: ColorRole = ColorRole.Ink) {
        val rnd = java.util.Random(seed.toLong())
        var x = l * W
        val end = r * W
        while (x < end) {
            val bw = (2 + rnd.nextInt(3) * 2).toFloat()
            if (x + bw > end) break
            shape(ShapeKind.Rect, (x + bw / 2) / W, (t + b) / 2, bw, (b - t) * H, color)
            x += bw + 2 + rnd.nextInt(3) * 2
        }
    }

    private fun Story.month3() = month.take(3).uppercase()

    /** Great-circle distance in km. */
    private fun km(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
        val r = 6371.0
        val dLat = Math.toRadians(lat2 - lat1); val dLng = Math.toRadians(lng2 - lng1)
        val a = sin(dLat / 2) * sin(dLat / 2) + cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) * sin(dLng / 2) * sin(dLng / 2)
        return 2 * r * Math.asin(sqrt(a))
    }

    // ---------------------------------------------------------------------------------------------

    /**
     * Washing line: one string sagging across every slide between nails every two slides, the prints
     * pegged to it (some over the cuts), each hanging at the string's slope, a handwritten word under each.
     */
    private fun TemplateBuilder.line(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val step = 0.68f
        val first = 1.02f
        val s = ceil(first + (count - 1).coerceAtLeast(0) * step + 0.64f).toInt().coerceIn(2, MAX_SLIDES)
        slides = s
        fun sag(x: Float): Float { val u = (x % 2f) / 2f; return 0.15f + 0.075f * 4f * u * (1 - u) }
        fun slope(x: Float): Float { val u = (x % 2f) / 2f; return 0.075f * 4f * (1 - 2 * u) / 2f }
        route((0..(s * 20)).map { it / 20f to sag(it / 20f) }, Dash.Solid, 3.5f, ColorRole.Ink, Cap.None, Cap.None, under = true, anim = Anim(AnimKind.Draw, 0f, 1.2f))
        for (k in 0..s step 2) if (k in 1 until s) shape(ShapeKind.Circle, k.toFloat(), 0.15f, 16f, 16f, ColorRole.Ink)
        text(st.title, lx(0.07f, 0.6f), 0.55f, 0.6f, fit(st.title, 0.6f, 150f, 0.5f), FontRole.Head, ColorRole.Ink, TextAlign.Start, lineHeight = 0.95f, anim = rise)
        small(st.kicker, lx(0.07f, 0.6f), 0.66f, 0.6f, 26f, TextAlign.Start, ColorRole.Muted)
        var k = 0
        while (remaining > 0) {
            val cx = first + k * step
            if (cx + 0.2f > s) break
            val wide = k % 3 == 2
            val w = when (k % 3) { 1 -> 0.46f; 2 -> 0.58f; else -> 0.54f }
            val h = w * W * (if (wide) 0.76f else 1.22f) / H
            val top = sag(cx) + 0.012f
            val rot = Math.toDegrees(atan2((slope(cx) * H).toDouble(), W.toDouble())).toFloat() + if (k % 2 == 0) -1.2f else 1.4f
            val idx = i
            photo(cx - w / 2, top, cx + w / 2, top + h, rot, PhotoStyle(borderWidth = 14f, borderColor = 0xFFFFFFFF, shadow = 16f), anim = swing)
            for (px in listOf(cx - w * 0.3f, cx + w * 0.3f)) set(shape(ShapeKind.Peg, px, sag(px) + 0.012f, 22f, 78f, ColorRole.Accent, rot), 0xFFCFA779)
            text(st.label(idx), cx, top + h + 0.05f, w + 0.1f, 50f, FontRole.Hand, ColorRole.Ink, rotation = rot * 0.5f - 1f, anim = rise)
            k++
        }
        text(st.close, s - 0.5f, 0.9f, 0.9f, 52f, FontRole.Hand, ColorRole.Accent, rotation = -2f, anim = rise)
        return s
    }

    /**
     * Till roll: one long receipt running through every slide, both ends torn off; the photos printed on
     * it in grey like a thermal print, each a line item, the total and a barcode at the end.
     */
    private fun TemplateBuilder.receipt(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val halves = count + 3
        val s = ceil(halves / 2f).toInt().coerceIn(2, MAX_SLIDES)
        slides = s
        val end = min(halves * 0.5f - 0.05f, s - 0.04f)
        shape(ShapeKind.Receipt, (0.06f + end) / 2, 0.5f, (end - 0.06f) * W, 0.84f * H, ColorRole.Paper)
        val mono = FontKey.Mono
        fun rule(x0: Float, x1: Float, y: Float) = small("- ".repeat(((x1 - x0) * 34).toInt()), (x0 + x1) / 2, y, x1 - x0, 20f, face = mono, spacing = 0f)
        // Header: slide 1, centred.
        text("*** ${st.title.uppercase()} ***", 0.53f, 0.18f, 0.8f, fit("*** ${st.title} ***", 0.8f, 56f), FontRole.Head, ColorRole.Ink, bold = true, anim = rise)
        small(st.where.uppercase(), 0.53f, 0.235f, 0.8f, 24f, face = mono, spacing = 0.1f)
        small("${st.month3()} 2026   12:0${st.n % 10}   TILL 06", 0.53f, 0.27f, 0.8f, 20f, face = mono, spacing = 0.04f)
        rule(0.16f, 0.9f, 0.31f)
        small(wrap(st.para, 30), lx(0.16f, 0.74f), 0.48f, 0.74f, 24f, TextAlign.Start, face = mono, spacing = 0f, lh = 1.4f)
        rule(0.16f, 0.9f, 0.66f)
        small("ITEM", lx(0.16f, 0.3f), 0.7f, 0.3f, 22f, TextAlign.Start, face = mono)
        small("QTY", rx(0.9f, 0.3f), 0.7f, 0.3f, 22f, TextAlign.End, face = mono)
        val grey = Adjust(saturation = -1f, contrast = 0.12f, exposure = 0.04f)
        var h = 2
        while (remaining > 0 && h * 0.5f + 0.5f <= s) {
            val cx = h * 0.5f + 0.25f
            val idx = i
            val p = photo(cx - 0.2f, 0.15f, cx + 0.2f, 0.66f, anim = fade) ?: break
            items[items.indexOf(p)] = p.copy(adjust = grey)
            small("${nn(idx)} ${st.label(idx).uppercase()}", lx(cx - 0.2f, 0.33f), 0.71f, 0.33f, 24f, TextAlign.Start, face = mono, spacing = 0.02f)
            small("x1", rx(cx + 0.2f, 0.08f), 0.71f, 0.08f, 24f, TextAlign.End, face = mono)
            if (st.times.isNotEmpty()) small(st.times[idx % st.times.size].uppercase(), lx(cx - 0.2f, 0.3f), 0.75f, 0.3f, 20f, TextAlign.Start, ColorRole.Muted, face = mono)
            rule(cx - 0.2f, cx + 0.2f, 0.8f)
            h++
        }
        // The end of the roll.
        val fx = h * 0.5f + 0.25f
        small("TOTAL", lx(fx - 0.19f, 0.2f), 0.24f, 0.2f, 30f, TextAlign.Start, face = mono).let { items[items.indexOf(it)] = it.copy(bold = true) }
        small("$count MOMENTS", rx(fx + 0.19f, 0.3f), 0.24f, 0.3f, 30f, TextAlign.End, face = mono).let { items[items.indexOf(it)] = it.copy(bold = true) }
        rule(fx - 0.19f, fx + 0.19f, 0.28f)
        small("PAID IN\nGOOD MOODS", lx(fx - 0.19f, 0.38f), 0.34f, 0.38f, 20f, TextAlign.Start, face = mono)
        small("CHANGE: NO REGRETS", lx(fx - 0.19f, 0.38f), 0.4f, 0.38f, 20f, TextAlign.Start, face = mono)
        small(wrap(st.close.uppercase(), 16), fx, 0.5f, 0.38f, 28f, face = mono, spacing = 0.08f).let { items[items.indexOf(it)] = it.copy(bold = true) }
        barcode(fx - 0.16f, 0.6f, fx + 0.16f, 0.72f, st.id.hashCode())
        small("THANK YOU, COME AGAIN", fx, 0.77f, 0.4f, 18f, face = mono)
        return s
    }

    /**
     * Fold-out guide: a printed poster folded into panels (folds at every cut and across the middle),
     * photos edge to edge in the panels, wide ones over the fold, each numbered; the key on the last panel.
     */
    private fun TemplateBuilder.fold(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val m = 0.035f
        val my = m * W / H
        val g = 0.008f
        fun cell(col: Int, row: Int, span: Int = 1) = floatArrayOf(col + m, if (row == 0) my else 0.5f + g, col + span - m, if (row == 0) 0.5f - g else 1f - my)
        val used = HashSet<Pair<Int, Int>>()
        used += 0 to 0
        // The cover panel.
        val c0 = cell(0, 0)
        small("FOLD-OUT GUIDE · No. ${nn(st.n)}", lx(c0[0] + 0.04f, 0.8f), c0[1] + 0.05f, 0.8f, 20f, TextAlign.Start, spacing = 0.2f)
        text(st.title.uppercase(), lx(c0[0] + 0.04f, 0.86f), (c0[1] + c0[3]) / 2 - 0.01f, 0.86f, fit(st.title, 0.86f, 170f, 0.52f), FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.9f, anim = rise)
        small(st.kicker, lx(c0[0] + 0.04f, 0.8f), c0[3] - 0.06f, 0.8f, 24f, TextAlign.Start, ColorRole.Muted)
        shape(ShapeKind.Compass, c0[2] - 0.1f, c0[1] + 0.07f, 70f, 70f, ColorRole.Accent)
        var x = 0
        var last = 0
        while (remaining > 0 && x < MAX_SLIDES) {
            for (row in 0..1) for (col in x..x + 1) {
                if (remaining == 0 || col >= MAX_SLIDES || (col to row) in used) continue
                val wide = col == x && col + 1 < MAX_SLIDES && (col + 1 to row) !in used && nextAspect() > 1.25f
                val c = cell(col, row, if (wide) 2 else 1)
                val idx = i
                slides = max(slides, col + 2)
                photo(c[0], c[1], c[2], c[3], anim = fade) ?: continue
                used += col to row
                if (wide) used += col + 1 to row
                last = max(last, col + if (wide) 1 else 0)
                shape(ShapeKind.Circle, c[0] + 0.06f, c[1] + 0.045f * W / H, 56f, 56f, ColorRole.Accent)
                small("${idx + 1}", c[0] + 0.06f, c[1] + 0.045f * W / H, 0.1f, 26f, color = ColorRole.Paper, spacing = 0f).let { items[items.indexOf(it)] = it.copy(bold = true) }
            }
            x += 2
        }
        // The key: the next free panel.
        val free = (0..last + 1).flatMap { col -> listOf(col to 0, col to 1) }.sortedWith(compareBy({ it.first / 2 }, { it.second }, { it.first })).firstOrNull { it !in used }
            ?: (last + 1 to 0)
        val k = cell(free.first, free.second)
        small("THE SPOTS", lx(k[0] + 0.05f, 0.8f), k[1] + 0.05f, 0.8f, 26f, TextAlign.Start, spacing = 0.25f).let { items[items.indexOf(it)] = it.copy(bold = true) }
        val lines = (0 until min(count, 10)).joinToString("\n") { "${it + 1}  ${st.label(it)}" }
        text(lines, lx(k[0] + 0.05f, 0.8f), (k[1] + k[3]) / 2 + 0.02f, 0.8f, if (count > 7) 24f else 30f, FontRole.Body, ColorRole.Ink, TextAlign.Start, lineHeight = 1.45f, anim = rise)
        val s = (max(last, free.first) + 1).coerceIn(1, MAX_SLIDES)
        slides = s
        // Folds on top: one at every cut, one across the middle.
        for (c in 1 until s) shape(ShapeKind.Crease, c.toFloat(), 0.5f, 90f, H, ColorRole.Ink)
        shape(ShapeKind.Crease, s / 2f, 0.5f, 90f, s * W, ColorRole.Ink, rotation = 90f)
        return s
    }

    /**
     * Proof sheet: every photo as a frame on strips of film laid across two slides, the picks ringed and
     * the rejects crossed out in red grease pencil; then each pick printed big on its own slide.
     */
    private fun TemplateBuilder.contact(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val sheet = when { count <= 18 -> 2; count <= 27 -> 3; else -> 4 }
        val rows = ceil(count.coerceAtLeast(1) / (3f * sheet)).toInt().coerceIn(1, 4)
        val perRow = ceil(count.coerceAtLeast(1) / rows.toFloat()).toInt()
        val pitch = (sheet - 0.08f) / perRow
        val stripH = min(0.26f, 0.76f / rows - 0.02f)
        var fh = stripH * 0.64f
        var fw = fh * H * 1.5f / W
        if (fw > pitch * 0.9f) { fw = pitch * 0.9f; fh = fw * W / (1.5f * H) }
        val picks = if (count < 3) (0 until count).toSet() else (0 until (count / 3).coerceIn(1, 6)).map { ((it + 0.5f) * count / (count / 3).coerceIn(1, 6)).toInt() }.toSet()
        val rejects = picks.map { it + 1 }.filter { it < count && it !in picks }.take(2).toSet()
        val s = (sheet + picks.size + 0).coerceIn(1, MAX_SLIDES)
        slides = s
        small("ROLL ${nn(st.n)}   ·   ${st.title.uppercase()}   ·   ${st.month3()} 2026", lx(0.06f, 1.4f), 0.075f, 1.4f, 24f, TextAlign.Start, face = FontKey.Mono)
        small("$count FRAMES", rx(sheet - 0.06f, 0.5f), 0.075f, 0.5f, 24f, TextAlign.End, face = FontKey.Mono)
        val top = max(0.16f, 0.55f - (rows * (stripH + 0.02f)) / 2)
        val thumbs = ArrayList<PhotoItem>()
        val rnd = java.util.Random(st.id.hashCode().toLong())
        for (r in 0 until rows) {
            val cy = top + stripH / 2 + r * (stripH + 0.02f)
            set(shape(ShapeKind.Sprockets, sheet / 2f, cy, (sheet - 0.08f) * W, stripH * H, ColorRole.Ink), 0xFF161514)
            for (j in 0 until perRow) {
                if (remaining == 0) break
                val cx = 0.04f + (j + 0.5f) * pitch
                val idx = i
                val p = photo(cx - fw / 2, cy - fh / 2, cx + fw / 2, cy + fh / 2, anim = fade) ?: break
                thumbs += p
                set(small("${12 + idx}${if (idx % 2 == 1) "A" else ""}", cx - fw / 2 + 0.03f, cy + fh / 2 + stripH * 0.07f, 0.12f, 15f, face = FontKey.Mono, spacing = 0.02f), FILM_EDGE)
                if (idx in picks) shape(ShapeKind.Loop, cx, cy, fw * W * 1.32f, fh * H * 1.5f, ColorRole.Accent, rnd.nextFloat() * 10f - 5f, stroke = 7f, anim = pop)
                if (idx in rejects) shape(ShapeKind.Cross, cx, cy, fw * W * 0.7f, fh * H * 0.8f, ColorRole.Accent, stroke = 7f, anim = pop)
            }
        }
        if (picks.isNotEmpty()) {
            val first = picks.min()
            val fr = first / perRow
            val fc = first % perRow
            val nx = 0.04f + (fc + 0.5f) * pitch
            text("yes!", nx + fw * 0.45f, top + fr * (stripH + 0.02f) + stripH + 0.035f, 0.3f, 50f, FontRole.Hand, ColorRole.Accent, rotation = -8f, anim = pop)
        }
        // The picks, printed.
        val pb = min(0.1f + 0.8f * W * 1.25f / H, 0.8f)
        picks.sorted().forEachIndexed { j, idx ->
            val x = sheet + j
            if (x >= s) return@forEachIndexed
            val of = thumbs.getOrNull(idx) ?: return@forEachIndexed
            twin(of, x + 0.1f, 0.08f, x + 0.9f, pb, adjust = Adjust(), backdrop = false, style = PhotoStyle(borderWidth = 18f, borderColor = 0xFFFFFFFF, shadow = 18f), over = true, anim = fade)
            text("#${12 + idx}  ${st.label(idx)}", lx(x + 0.1f, 0.7f), pb + 0.06f, 0.7f, 44f, FontRole.Hand, ColorRole.Ink, TextAlign.Start, rotation = -1.5f, anim = rise)
            shape(ShapeKind.Loop, x + 0.2f, pb + 0.06f, 150f, 80f, ColorRole.Accent, -4f, stroke = 6f, anim = pop)
            if (j == picks.size - 1) text(st.close, x + 0.5f, min(pb + 0.14f, 0.95f), 0.9f, 34f, FontRole.Body, ColorRole.Muted, spacing = 0.2f, anim = rise)
        }
        return s
    }

    /**
     * Colour story: the first photo's colours as five bands on the cover, then each photo with its own
     * paint chips and their hex codes. The chips follow the photo when it's swapped.
     */
    private fun TemplateBuilder.chips(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val two = count > 12
        val s = (1 + if (two) ceil(count / 2f).toInt() else count.coerceAtLeast(1)).coerceIn(2, MAX_SLIDES)
        slides = s
        var cover: PhotoItem? = null
        var x = 1
        var k = 0
        while (remaining > 0 && x < s) {
            if (two) {
                for (row in 0..1) {
                    if (remaining == 0) break
                    val t = 0.05f + row * 0.47f
                    val idx = i
                    val p = photo(x + 0.06f, t, x + 0.66f, t + 0.42f, anim = fade) ?: break
                    if (cover == null) cover = p
                    for (c in 0 until 4) chip(p, c, x + 0.81f, t + 0.06f + c * 0.1f, 0.24f * W, 0.075f * H, anim = pop)
                    small(st.label(idx), lx(x + 0.06f, 0.6f), t + 0.445f, 0.6f, 20f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
                }
            } else if (k % 2 == 0) {
                val idx = i
                val p = photo(x + 0.08f, 0.06f, x + 0.92f, 0.64f, anim = fade) ?: break
                if (cover == null) cover = p
                val cw = 0.84f / 5
                for (c in 0 until 5) {
                    val cx = x + 0.08f + (c + 0.5f) * cw
                    box(cx - cw / 2 + 0.008f, 0.68f, cx + cw / 2 - 0.008f, 0.94f, ColorRole.Paper)
                    chip(p, c, cx, 0.765f, (cw - 0.03f) * W, 0.15f * H, anim = pop)
                    hex(p, c, cx, 0.87f, cw, 17f)
                    small("No. ${idx + 1}.${c + 1}", cx, 0.905f, cw, 14f, color = ColorRole.Muted, face = FontKey.Mono, spacing = 0f)
                }
                text(st.label(idx), lx(x + 0.11f, 0.6f), 0.1f, 0.6f, 30f, FontRole.Body, ColorRole.Ink, TextAlign.Start, pill = ColorRole.Paper, anim = rise)
            } else {
                val idx = i
                val p = photo(x + 0.32f, 0.05f, x + 0.94f, 0.95f, anim = fade) ?: break
                for (c in 0 until 5) {
                    val cy = 0.08f + c * 0.175f
                    chip(p, c, x + 0.17f, cy + 0.055f, 0.22f * W, 0.11f * H, anim = pop)
                    hex(p, c, x + 0.17f, cy + 0.135f, 0.24f, 17f)
                }
                text(st.label(idx), x + 0.63f, 0.9f, 0.56f, 30f, FontRole.Body, ColorRole.Ink, pill = ColorRole.Paper, anim = rise)
            }
            x++; k++
        }
        // The cover: the first photo's colours, five bands top to bottom, a label card on them.
        val c0 = cover
        if (c0 != null) for (c in 0 until 5) chip(c0, c, (c + 0.5f) / 5, 0.5f, W / 5 + 2f, H, anim = Anim(AnimKind.Rise, c * 0.08f, 0.5f))
        box(0.12f, 0.6f, 0.88f, 0.86f, ColorRole.Paper)
        small("a colour story", 0.5f, 0.65f, 0.7f, 22f, color = ColorRole.Muted, face = FontKey.Mono, spacing = 0.2f)
        text(st.title, 0.5f, 0.73f, 0.72f, fit(st.title, 0.72f, 110f, 0.5f), FontRole.Head, ColorRole.Ink, anim = rise)
        small(st.kicker, 0.5f, 0.81f, 0.7f, 22f, color = ColorRole.Muted)
        return s
    }

    /**
     * Look closer: each photo full-bleed with a red box in the middle and a round loupe showing what's
     * in it; every third one gets the next slide to itself, blown up.
     */
    private fun TemplateBuilder.closer(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val chains = (0 until count).count { it % 3 == 1 }
        val s = (count + chains).coerceIn(1, MAX_SLIDES)
        slides = s
        var x = 0
        var k = 0
        while (remaining > 0 && x < s) {
            val idx = i
            val p = photo(x.toFloat(), 0f, x + 1f, 1f, anim = fade) ?: break
            val z = 2.2f + (k % 3) * 0.4f
            val side = W / z
            val right = k % 2 == 0
            val d = 0.4f
            val lcx = if (right) x + 0.73f else x + 0.27f
            val lcy = if (right) 0.83f else 0.17f
            val boxY = 0.5f
            shape(ShapeKind.Rect, x + 0.5f, boxY, side, side, ColorRole.Accent, stroke = 6f, anim = pop)
            // A pencil line from the box's corner to the loupe.
            val bx = x + 0.5f + (if (right) 1 else -1) * side / 2 / W
            val by = boxY + (if (right) 1 else -1) * side / 2 / H
            val dx = (lcx - bx) * W; val dy = (lcy - by) * H
            val len = sqrt(dx * dx + dy * dy) - d * W / 2
            if (len > 20f) {
                val ux = dx / (len + d * W / 2); val uy = dy / (len + d * W / 2)
                shape(ShapeKind.Line, bx + ux * len / 2 / W, by + uy * len / 2 / H, len, 5f, ColorRole.Accent, Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat())
            }
            twin(p, lcx - d / 2, lcy - d / 2 * W / H, lcx + d / 2, lcy + d / 2 * W / H, adjust = Adjust(), backdrop = false, crop = Crop(zoom = z),
                style = PhotoStyle(cornerRadius = 9999f, borderWidth = 10f, borderColor = 0xFFFFFFFF, shadow = 20f), over = true, anim = pop)
            set(small("×" + String.format(java.util.Locale.US, "%.1f", z), if (right) lcx - d / 2 - 0.02f else lcx + d / 2 + 0.02f, lcy, 0.16f, 26f, if (right) TextAlign.End else TextAlign.Start, ColorRole.Paper, FontKey.Mono), PENCIL)
            val capY = if (right) 0.1f else 0.92f
            if (k == 0) {
                shadowed(text(st.title.uppercase(), lx(x + 0.07f, 0.86f), 0.13f, 0.86f, fit(st.title, 0.86f, 130f, 0.6f), FontRole.Head, ColorRole.Paper, TextAlign.Start, bold = true, lineHeight = 0.9f, anim = rise), 14f)
                shadowed(small("look closer · ${st.kicker}", lx(x + 0.07f, 0.8f), 0.13f + 0.08f, 0.8f, 22f, TextAlign.Start, ColorRole.Paper, FontKey.Mono), 8f)
            } else shadowed(text(st.label(idx), if (right) lx(x + 0.07f, 0.7f) else rx(x + 0.93f, 0.7f), capY, 0.7f, 40f, FontRole.Body, ColorRole.Paper, if (right) TextAlign.Start else TextAlign.End, face = FontKey.Mono, anim = rise), 10f)
            x++
            if (k % 3 == 1 && x < s) {
                // Blown up: the box's view, the whole slide.
                twin(p, x.toFloat(), 0f, x + 1f, 1f, adjust = Adjust(), backdrop = false, crop = Crop(zoom = z), over = true, anim = fade)
                shape(ShapeKind.Loop, x + 0.5f, 0.5f, W * 0.5f, W * 0.5f, ColorRole.Accent, -6f, stroke = 9f, anim = pop)
                shadowed(text("closer.", lx(x + 0.07f, 0.6f), 0.9f, 0.6f, 64f, FontRole.Hand, ColorRole.Paper, TextAlign.Start, anim = rise), 10f)
                x++
            }
            k++
        }
        return x.coerceIn(1, MAX_SLIDES)
    }

    /**
     * Arch: each photo seen through an arched window cut in a sheet of coloured paper, the word for it on
     * the paper; every fourth one with the paper gone, the whole photo.
     */
    private fun TemplateBuilder.arch(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val s = count.coerceIn(1, MAX_SLIDES)
        slides = s
        val flip = st.id.hashCode() % 2 == 0
        var x = 0
        while (remaining > 0 && x < s) {
            val idx = i
            photo(x.toFloat(), 0f, x + 1f, 1f, anim = fade) ?: break
            val open = x % 4 == 3
            if (open) {
                shadowed(text(st.label(idx), lx(x + 0.07f, 0.8f), 0.92f, 0.8f, 52f, FontRole.Head, ColorRole.Paper, TextAlign.Start, anim = rise), 12f)
            } else {
                val strong = (x % 2 == 1) != flip
                shape(ShapeKind.Sheet, x + 0.5f, 0.5f, W + 2f, H + 2f, if (strong) ColorRole.Accent else ColorRole.Paper)
                val ink = if (strong) ColorRole.Paper else ColorRole.Ink
                if (x == 0) {
                    text(st.title, x + 0.5f, 0.1f, 0.9f, fit(st.title, 0.9f, 100f, 0.5f), FontRole.Head, ink, anim = rise)
                    small(st.kicker, x + 0.5f, 0.86f, 0.8f, 26f, color = ink)
                } else {
                    small("No. ${nn(idx)}", x + 0.5f, 0.085f, 0.5f, 22f, color = ink, spacing = 0.3f)
                    text(st.label(idx), x + 0.5f, 0.86f, 0.86f, 58f, FontRole.Head, ink, anim = rise)
                }
            }
            x++
        }
        if (s > 1) small(st.close, s - 0.5f, 0.95f, 0.9f, 20f, color = if (s % 4 == 0) ColorRole.Paper else ColorRole.Muted, spacing = 0.3f)
        return s
    }

    /**
     * Tiles: photos cut into a grid by white gutters (wide ones across two slides), one tile left blank
     * and holding the word for it.
     */
    private fun TemplateBuilder.tiles(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val gut = 14f
        fun grid(l: Float, t: Float, r: Float, b: Float, cols: Int, rows: Int, blank: Int?, word: String?) {
            for (c in 1 until cols) shape(ShapeKind.Rect, l + (r - l) * c / cols, (t + b) / 2, gut, (b - t) * H + 2f, ColorRole.Background)
            for (rr in 1 until rows) shape(ShapeKind.Rect, (l + r) / 2, t + (b - t) * rr / rows, (r - l) * W + 2f, gut, ColorRole.Background)
            if (blank != null) {
                val c = blank % cols; val rr = blank / cols
                val bl = l + (r - l) * c / cols; val bt = t + (b - t) * rr / rows
                box(bl - 0.002f, bt - 0.002f, bl + (r - l) / cols + 0.002f, bt + (b - t) / rows + 0.002f, ColorRole.Background)
                if (word != null) text(word, bl + (r - l) / cols / 2, bt + (b - t) / rows / 2, (r - l) / cols - 0.04f, 30f, FontRole.Head, ColorRole.Ink, anim = rise)
            }
        }
        // Cover: the first photo in six tiles, the title in the missing one.
        photo(0.08f, 0.1f, 0.92f, 0.9f, anim = fade)
        grid(0.08f, 0.1f, 0.92f, 0.9f, 2, 3, 0, null)
        text(st.title, 0.08f + 0.21f, 0.1f + 0.8f / 6, 0.38f, fit(st.title, 0.38f, 80f, 0.5f), FontRole.Head, ColorRole.Ink, anim = rise)
        small(st.kicker, 0.5f, 0.945f, 0.84f, 20f, color = ColorRole.Muted, face = FontKey.Mono)
        var x = 1
        var k = 1
        while (remaining > 0 && x < MAX_SLIDES) {
            val idx = i
            val wide = x + 1 < MAX_SLIDES && nextAspect() > 1.2f
            if (wide) {
                photo(x + 0.07f, 0.16f, x + 1.93f, 0.84f, anim = fade) ?: break
                grid(x + 0.07f, 0.16f, x + 1.93f, 0.84f, 4, 3, if (k % 2 == 0) 7 else null, st.label(idx))
                small("${nn(idx)} / ${st.label(idx)}", lx(x + 0.07f, 1f), 0.89f, 1f, 20f, TextAlign.Start, face = FontKey.Mono)
                x += 2
            } else {
                photo(x + 0.08f, 0.07f, x + 0.92f, 0.88f, anim = fade) ?: break
                grid(x + 0.08f, 0.07f, x + 0.92f, 0.88f, 2, 3, if (k % 2 == 1) (if (k % 4 == 1) 5 else 2) else null, st.label(idx))
                small("${nn(idx)} / ${st.label(idx)}", lx(x + 0.08f, 0.84f), 0.93f, 0.84f, 20f, TextAlign.Start, face = FontKey.Mono)
                x++
            }
            k++
        }
        slides = x.coerceIn(1, MAX_SLIDES)
        return slides
    }

    /**
     * Film strip: one strip of 35 mm running diagonally through every slide, the photos as its frames,
     * edge numbers in orange, a handwritten word under each frame.
     */
    private fun TemplateBuilder.strip(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val step = 0.66f
        val first = 0.8f
        val s = ceil(first + (count - 1).coerceAtLeast(0) * step + 0.7f).toInt().coerceIn(2, MAX_SLIDES)
        slides = s
        val ya = 0.66f; val yb = 0.36f
        val len = sqrt((s * W) * (s * W) + ((yb - ya) * H) * ((yb - ya) * H))
        val ang = Math.toDegrees(atan2(((yb - ya) * H).toDouble(), (s * W).toDouble())).toFloat()
        val bandH = min(0.42f * H, 0.56f * W)
        set(shape(ShapeKind.Sprockets, s / 2f, (ya + yb) / 2, len * 1.04f, bandH, ColorRole.Ink, ang), 0xFF171614)
        val fh = bandH * 0.7f
        val fw = min(fh * 1.5f, 0.6f * W)
        fun yAt(x: Float) = ya + (yb - ya) * x / s
        val rad = Math.toRadians(ang.toDouble())
        val nx = -sin(rad).toFloat(); val ny = cos(rad).toFloat()
        text(st.title.uppercase(), lx(0.07f, 0.86f), 0.13f, 0.86f, fit(st.title, 0.86f, 140f, 0.55f), FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.9f, anim = rise)
        small(st.kicker, lx(0.07f, 0.8f), 0.13f + 0.08f, 0.8f, 24f, TextAlign.Start, ColorRole.Muted)
        var k = 0
        while (remaining > 0) {
            val cx = first + k * step
            if (cx + 0.2f > s) break
            val cy = yAt(cx)
            val idx = i
            photo(cx - fw / 2 / W, cy - fh / 2 / H, cx + fw / 2 / W, cy + fh / 2 / H, ang, anim = fade) ?: break
            val off = bandH * 0.4f
            set(small("${14 + idx}  ▸", cx - nx * off / W - 0.12f, cy - ny * off / H, 0.2f, 16f, face = FontKey.Mono, spacing = 0.1f, rotation = ang), FILM_EDGE)
            val below = bandH / 2 + 46f
            text(st.label(idx), cx + nx * below / W, cy + ny * below / H, 0.5f, 46f, FontRole.Hand, ColorRole.Ink, rotation = ang, anim = rise)
            k++
        }
        set(small("UNROLL 400", 0.5f - nx * bandH * 0.4f / W, yAt(0.5f) - ny * bandH * 0.4f / H, 0.3f, 16f, face = FontKey.Mono, spacing = 0.2f, rotation = ang), FILM_EDGE)
        text(st.close, s - 0.5f, 0.86f, 0.9f, 48f, FontRole.Hand, ColorRole.Accent, rotation = -3f, anim = rise)
        return s
    }

    /**
     * Exhibition: a gallery wall over a wooden floor, the photos framed in black with white mats at eye
     * level (big, salon pairs, wide), a placard beside each; the wall text first, an exit sign last.
     */
    private fun TemplateBuilder.museum(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val mould = 16f
        fun frame(l: Float, t: Float, r: Float, b: Float, idx: Int, placardRight: Boolean) {
            set(box(l - mould / W, t - mould / H, r + mould / W, b + mould / H, ColorRole.Ink), 0xFF1B1A19)
            photo(l, t, r, b, style = PhotoStyle(borderWidth = 34f, borderColor = 0xFFFFFFFF, shadow = 0f), anim = fade)
            val px = if (placardRight) r + 0.12f else (l + r) / 2
            val py = if (placardRight) b - 0.04f else b + 0.075f
            box(px - 0.09f, py - 0.04f, px + 0.09f, py + 0.04f, ColorRole.Paper)
            text(st.label(idx), px, py - 0.017f, 0.16f, 17f, FontRole.Body, ColorRole.Ink, bold = true, anim = rise)
            small("${st.where}, 2026\nphotograph", px, py + 0.017f, 0.16f, 13f, color = ColorRole.Muted, spacing = 0f, lh = 1.2f)
        }
        val floorTop = 0.86f
        // Wall text.
        small("GALLERY 1", lx(0.08f, 0.6f), 0.2f, 0.6f, 20f, TextAlign.Start, spacing = 0.3f)
        text(st.title, lx(0.08f, 0.6f), 0.33f, 0.6f, fit(st.title, 0.6f, 110f, 0.48f), FontRole.Head, ColorRole.Ink, TextAlign.Start, anim = rise)
        text("an exhibition in $count photographs", lx(0.08f, 0.6f), 0.43f, 0.6f, 30f, FontRole.Hand, ColorRole.Ink, TextAlign.Start, anim = rise)
        small(wrap(st.para, 34), lx(0.08f, 0.55f), 0.58f, 0.55f, 17f, TextAlign.Start, ColorRole.Muted, spacing = 0f, lh = 1.4f)
        var cur = 0.72f
        var k = 0
        while (remaining > 0 && cur < MAX_SLIDES - 0.3f) {
            val idx = i
            when (k % 3) {
                0 -> { // big portrait
                    val w = 0.56f; val h = min(w * W * 1.25f / H, 0.56f)
                    val t = 0.42f - h / 2
                    frame(cur, t, cur + w, t + h, idx, true)
                    cur += w + 0.36f
                }
                1 -> { // salon pair, stacked
                    val w = 0.3f; val h = w * W * 1.25f / H
                    frame(cur, 0.12f, cur + w, 0.12f + h, idx, true)
                    if (remaining > 0) frame(cur, 0.12f + h + 0.06f, cur + w, 0.12f + 2 * h + 0.06f, i, true)
                    cur += w + 0.36f
                }
                else -> { // wide
                    val w = 0.8f; val h = w * W / 1.5f / H
                    val t = 0.42f - h / 2
                    frame(cur, t, cur + w, t + h, idx, false)
                    cur += w + 0.2f
                }
            }
            k++
        }
        val s = ceil(cur - 0.1f).toInt().coerceIn(1, MAX_SLIDES)
        slides = s
        // The floor, then the exit sign.
        set(box(0f, floorTop, s.toFloat(), 1f, ColorRole.Muted), 0xFFB89B7A)
        set(box(0f, floorTop - 0.008f, s.toFloat(), floorTop, ColorRole.Paper), 0xFFF7F5F1)
        set(box(s - 0.3f, 0.06f, s - 0.08f, 0.1f, ColorRole.Accent), 0xFF2F8A4E)
        small("EXIT  →", s - 0.19f, 0.08f, 0.2f, 18f, color = ColorRole.Paper, spacing = 0.2f)
        return s
    }

    /**
     * Magazine issue: a cover with the masthead and coverlines, a contents page, then spreads (a photo
     * full-bleed on one page, the headline, a drop cap and a smaller photo on the other).
     */
    private fun TemplateBuilder.magazine(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        backdrop(0f, 1f, Adjust(exposure = -0.05f))
        val mast = st.title.uppercase()
        small("No. ${nn(st.n)}   ·   ${st.month.uppercase()} 2026   ·   €6", 0.5f, 0.04f, 0.9f, 18f, color = ColorRole.Paper, spacing = 0.25f).let { shadowed(it, 6f) }
        shadowed(text(mast, 0.5f, 0.13f, 0.92f, fit(mast, 0.92f, 220f, 0.8f), FontRole.Head, ColorRole.Paper, bold = true, lineHeight = 0.9f, anim = rise), 10f)
        shadowed(text("the ${st.month.lowercase()} issue", lx(0.07f, 0.6f), 0.62f, 0.6f, 40f, FontRole.Hand, ColorRole.Paper, TextAlign.Start, anim = rise), 10f)
        shadowed(text(st.label(1).uppercase(), lx(0.07f, 0.6f), 0.69f, 0.6f, 54f, FontRole.Head, ColorRole.Paper, TextAlign.Start, bold = true, lineHeight = 0.95f, anim = rise), 10f)
        shadowed(small("+ $count photos inside\n${st.kicker}", lx(0.07f, 0.6f), 0.78f, 0.6f, 22f, TextAlign.Start, ColorRole.Paper), 8f)
        box(0.76f, 0.86f, 0.94f, 0.95f, ColorRole.Paper)
        barcode(0.775f, 0.87f, 0.925f, 0.925f, st.id.hashCode())
        small("0 6 2 6 0 ${st.n}", 0.85f, 0.94f, 0.18f, 11f, face = FontKey.Mono, spacing = 0.05f)
        // Contents.
        text("Contents", lx(1.07f, 0.8f), 0.1f, 0.8f, 110f, FontRole.Head, ColorRole.Ink, TextAlign.Start, anim = rise)
        hline(1.07f, 1.93f, 0.17f)
        val toc = (1 until min(count, 7)).joinToString("\n") { "${(it * 2 + 2).toString().padStart(2, '0')}   ${st.label(it)}" }
        text(toc, lx(1.07f, 0.44f), 0.42f, 0.44f, 28f, FontRole.Body, ColorRole.Ink, TextAlign.Start, lineHeight = 1.7f, anim = rise)
        photo(1.55f, 0.22f, 1.93f, 0.7f, anim = fade)
        small(st.lineOr(0, 0), lx(1.55f, 0.38f), 0.78f, 0.38f, 20f, TextAlign.Start, ColorRole.Muted)
        var x = 2
        var k = 0
        while (remaining > 0 && x + 1 < MAX_SLIDES) {
            val left = k % 2 == 0
            val px = if (left) x else x + 1
            val tx = if (left) x + 1 else x
            val idx = i
            photo(px.toFloat(), 0f, px + 1f, 1f, anim = fade)
            text(st.label(idx), lx(tx + 0.08f, 0.84f), 0.13f, 0.84f, fit(st.label(idx), 0.84f, 90f, 0.45f), FontRole.Head, ColorRole.Ink, TextAlign.Start, lineHeight = 0.95f, anim = rise)
            val line = st.lineOr(k + 1, idx).replaceFirstChar { it.uppercase() }
            text(line.take(1), lx(tx + 0.08f, 0.2f), 0.3f, 0.2f, 150f, FontRole.Head, ColorRole.Accent, TextAlign.Start, anim = rise)
            text(wrap(line.drop(1) + " " + st.lineOr(k + 2, idx + 1), 28), lx(tx + 0.27f, 0.65f), 0.33f, 0.65f, 26f, FontRole.Body, ColorRole.Ink, TextAlign.Start, lineHeight = 1.4f, anim = rise)
            if (remaining > 0) photo(tx + 0.08f, 0.5f, tx + 0.92f, 0.9f, anim = fade)
            small("${(x + 2).toString().padStart(2, '0')}", if (left) px + 0.06f else px + 0.94f, 0.965f, 0.1f, 16f, color = ColorRole.Paper, face = FontKey.Mono)
            small("${st.title.uppercase()} · ${st.month.uppercase()}", tx + 0.5f, 0.965f, 0.8f, 14f, color = ColorRole.Muted, spacing = 0.25f)
            x += 2; k++
        }
        return x.coerceIn(2, MAX_SLIDES)
    }

    /**
     * The album: a square cover with the record sliding out over the cut, a tracklist (each photo a
     * track with a running time), then the tracks, a player bar under each.
     */
    private fun TemplateBuilder.album(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val side = 0.76f
        val sh = side * W / H
        val top = 0.44f - sh / 2
        val rcx = 0.82f + 0.12f
        val dia = side * 0.96f * W
        // The record, under the cover.
        set(shape(ShapeKind.Circle, rcx, 0.44f, dia, dia, ColorRole.Ink, anim = Anim(AnimKind.SlideIn, 0.3f, 0.8f)), 0xFF0B0B0B)
        for (f in listOf(0.9f, 0.78f, 0.64f)) set(shape(ShapeKind.Circle, rcx, 0.44f, dia * f, dia * f, ColorRole.Ink, stroke = 2f), 0xFF262626)
        shape(ShapeKind.Circle, rcx, 0.44f, dia * 0.34f, dia * 0.34f, ColorRole.Accent)
        small(st.title.uppercase(), rcx, 0.44f - 0.025f, 0.2f, 13f, color = ColorRole.Paper, spacing = 0.15f)
        shape(ShapeKind.Circle, rcx, 0.44f, 16f, 16f, ColorRole.Background)
        photo(0.06f, top, 0.06f + side, top + sh, style = PhotoStyle(shadow = 24f), anim = fade)
        shadowed(small(st.title.uppercase(), lx(0.09f, 0.5f), top + 0.03f, 0.5f, 20f, TextAlign.Start, ColorRole.Paper, spacing = 0.3f), 6f)
        text(st.title, lx(0.06f, 0.8f), top + sh + 0.07f, 0.8f, 64f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, anim = rise)
        small("the album · ${st.month} 2026", lx(0.06f, 0.8f), top + sh + 0.12f, 0.8f, 24f, TextAlign.Start, ColorRole.Muted)
        fun time(k: Int) = "${2 + (st.id.hashCode() + k * 7).mod(3)}:${((st.id.hashCode() + k * 37).mod(60)).toString().padStart(2, '0')}"
        // Tracklist.
        val n = min(count, 10)
        set(small("SIDE A", lx(1.38f, 0.5f), 0.14f, 0.5f, 20f, TextAlign.Start, ColorRole.Accent, spacing = 0.3f), st.strong)
        for (k in 0 until n) {
            val y = 0.2f + k * min(0.065f, 0.68f / n)
            small("${k + 1}.  ${st.label(k)}", lx(1.38f, 0.42f), y, 0.42f, 26f, TextAlign.Start, spacing = 0f)
            small(time(k), rx(1.94f, 0.12f), y, 0.12f, 24f, TextAlign.End, ColorRole.Muted, FontKey.Mono, 0f)
        }
        small(if (count > n) "+ ${count - n} more" else "${n} tracks · ${st.kicker}", lx(1.38f, 0.56f), 0.2f + n * min(0.065f, 0.68f / n) + 0.03f, 0.56f, 20f, TextAlign.Start, ColorRole.Muted)
        // Tracks.
        var x = 2
        var k = 1
        while (remaining > 0 && x < MAX_SLIDES) {
            val big = k % 3 != 0
            if (big) {
                val idx = i
                val t = 0.08f
                val b = t + 0.84f * W / H
                photo(x + 0.08f, t, x + 0.92f, b, anim = fade) ?: break
                small("A$idx", lx(x + 0.08f, 0.2f), b + 0.05f, 0.2f, 22f, TextAlign.Start, ColorRole.Accent, FontKey.Mono)
                text(st.label(idx), lx(x + 0.2f, 0.72f), b + 0.05f, 0.72f, 40f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, anim = rise)
                box(x + 0.08f, b + 0.1f, x + 0.92f, b + 0.1f + 6f / H, ColorRole.Muted)
                box(x + 0.08f, b + 0.1f, x + 0.08f + 0.84f * (0.25f + (k % 4) * 0.15f), b + 0.1f + 6f / H, ColorRole.Paper)
                shape(ShapeKind.Circle, x + 0.08f + 0.84f * (0.25f + (k % 4) * 0.15f), b + 0.1f + 3f / H, 24f, 24f, ColorRole.Paper)
                small("0:${(10 + k * 13 % 50)}", lx(x + 0.08f, 0.2f), b + 0.135f, 0.2f, 18f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
                small(time(idx), rx(x + 0.92f, 0.2f), b + 0.135f, 0.2f, 18f, TextAlign.End, ColorRole.Muted, FontKey.Mono)
            } else {
                for (row in 0..1) {
                    if (remaining == 0) break
                    val idx = i
                    val t = 0.06f + row * 0.47f
                    val sz = 0.36f * H / W
                    photo(x + 0.08f, t, x + 0.08f + sz, t + 0.36f, anim = fade)
                    small("A$idx", lx(x + 0.12f + sz, 0.3f), t + 0.12f, 0.3f, 20f, TextAlign.Start, ColorRole.Accent, FontKey.Mono)
                    text(wrap(st.label(idx), 12), lx(x + 0.12f + sz, 0.36f), t + 0.19f, 0.36f, 32f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, anim = rise)
                    small(time(idx), lx(x + 0.12f + sz, 0.3f), t + 0.26f, 0.3f, 18f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
                }
            }
            x++; k++
        }
        val s = x.coerceIn(2, MAX_SLIDES)
        slides = s
        small("Recorded in ${st.where}, ${st.month} 2026.\nProduced by you.", s - 0.5f, 0.93f, 0.84f, 18f, color = ColorRole.Muted, spacing = 0f)
        return s
    }

    /**
     * The movie: a title card, letterboxed stills two to a slide with yellow subtitles from the story,
     * and the end credits, where every photo is "itself".
     */
    private fun TemplateBuilder.movie(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        small("A FILM BY YOU", 0.5f, 0.34f, 0.8f, 20f, color = ColorRole.Muted, spacing = 0.4f)
        text(st.title.uppercase(), 0.5f, 0.45f, 0.9f, fit(st.title, 0.9f, 120f, 0.75f), FontRole.Head, ColorRole.Ink, spacing = 0.18f, anim = Anim(AnimKind.Fade, 0.2f, 1.2f))
        text(st.kicker, 0.5f, 0.54f, 0.8f, 34f, FontRole.Hand, ColorRole.Muted, anim = rise)
        hline(0.4f, 0.6f, 0.6f, ColorRole.Muted, 2f)
        small("IN CINEMAS ${st.month.uppercase()}", 0.5f, 0.9f, 0.8f, 18f, color = ColorRole.Muted, spacing = 0.35f)
        val hs = min(W * 0.98f / 2.39f / H, 0.4f)
        var x = 1
        var k = 0
        while (remaining > 0 && x < MAX_SLIDES) {
            for (row in 0..1) {
                if (remaining == 0) break
                val t = if (row == 0) 0.1f else 0.55f
                val idx = i
                photo(x.toFloat(), t, x + 1f, t + hs, anim = fade)
                small("00:${(k * 7 + 3).toString().padStart(2, '0')}:${(idx * 13 % 60).toString().padStart(2, '0')}", lx(x + 0.04f, 0.3f), t - 0.025f, 0.3f, 14f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
                val sub = if (idx < 4) st.lineOr(idx, idx) else "— ${st.label(idx)}"
                shadowed(text(wrap(sub, 30), x + 0.5f, t + hs - 0.05f, 0.92f, 34f, FontRole.Hand, ColorRole.Accent, lineHeight = 1.15f, anim = rise), 8f)
                k++
            }
            x++
        }
        // End credits.
        val credits = (0 until min(count, 9)).joinToString("\n") { st.label(it).uppercase() }
        small("STARRING", x + 0.5f, 0.12f, 0.6f, 18f, color = ColorRole.Muted, spacing = 0.35f)
        text("you", x + 0.5f, 0.18f, 0.6f, 70f, FontRole.Head, ColorRole.Ink, anim = rise)
        small("AND", x + 0.5f, 0.26f, 0.6f, 18f, color = ColorRole.Muted, spacing = 0.35f)
        small(credits, x + 0.5f, 0.48f, 0.84f, 22f, spacing = 0.2f, lh = 1.55f)
        small("AS THEMSELVES", x + 0.5f, 0.7f, 0.6f, 16f, color = ColorRole.Muted, spacing = 0.35f)
        small("FILMED ON LOCATION IN ${st.where.uppercase()}", x + 0.5f, 0.8f, 0.9f, 18f, spacing = 0.25f)
        text(st.close, x + 0.5f, 0.9f, 0.9f, 40f, FontRole.Hand, ColorRole.Accent, anim = rise)
        return (x + 1).coerceIn(2, MAX_SLIDES)
    }

    /**
     * Messages: the story as a text thread scrolling across the slides, the photos sent as pictures,
     * friends replying; the contact's name at the top and someone typing at the end.
     */
    private fun TemplateBuilder.chat(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val replies = listOf("wait WHAT", "obsessed", "send more", "ok I'm jealous", "no way", "so pretty", "where is this??", "take me with you", "stop it", "frame this")
        // Header.
        text("‹", lx(0.05f, 0.08f), 0.055f, 0.08f, 64f, FontRole.Body, ColorRole.Accent, TextAlign.Start)
        shape(ShapeKind.Circle, 0.5f, 0.05f, 84f, 84f, ColorRole.Accent)
        text(st.title.take(1).uppercase(), 0.5f, 0.05f, 0.1f, 40f, FontRole.Head, ColorRole.Paper, bold = true)
        text(st.title, 0.5f, 0.1f, 0.8f, 34f, FontRole.Head, ColorRole.Ink, bold = true)
        hline(0f, 1f, 0.125f, ColorRole.Muted, 1.5f)
        var x = 0
        var y = 0.16f
        fun need(h: Float) { if (y + h > 0.95f) { x++; y = 0.06f } }
        fun stamp(s: String) { small(s, x + 0.5f, y + 0.012f, 0.6f, 24f, color = ColorRole.Muted, spacing = 0f); y += 0.045f }
        fun bubble(s: String, sent: Boolean) {
            val txt = wrap(s, 22)
            val lines = txt.count { it == '\n' } + 1
            val longest = txt.split('\n').maxOf { it.length }
            val size = 42f
            val bw = min(0.78f, (longest * 0.58f * size + size * 1.2f) / W)
            val h = (size * 1.15f * lines + size * 0.9f) / H
            need(h + 0.015f)
            val cx = if (sent) x + 0.94f - bw / 2 else x + 0.06f + bw / 2
            text(txt, cx, y + h / 2, bw, size, FontRole.Body, if (sent) ColorRole.Paper else ColorRole.Ink, TextAlign.Start, pill = if (sent) ColorRole.Accent else ColorRole.Paper, lineHeight = 1.15f, anim = pop)
            y += h + 0.02f
        }
        stamp("${st.month3()} · 10:2${st.n % 10}")
        bubble(st.kicker, true)
        var k = 0
        while (remaining > 0 && x < MAX_SLIDES) {
            val pw = 0.64f
            val ph = pw * W * (if (nextAspect() > 1.1f) 0.75f else 1.25f) / H
            need(ph + 0.02f)
            if (x >= MAX_SLIDES) break
            val idx = i
            slides = max(slides, x + 1)
            photo(x + 0.94f - pw, y, x + 0.94f, y + ph, style = PhotoStyle(cornerRadius = 42f), anim = pop) ?: break
            y += ph + 0.015f
            if (k % 2 == 0) bubble(st.label(idx), true)
            bubble(replies[(k + st.n) % replies.size], false)
            if (k % 3 == 2 && remaining > 0) stamp(listOf("Sat 18:40", "Sun 09:12", "Sun 21:05", "Mon 07:30")[k / 3 % 4])
            k++
        }
        need(0.08f)
        small("Delivered", rx(x + 0.94f, 0.3f), y, 0.3f, 24f, TextAlign.End, ColorRole.Muted, spacing = 0f)
        y += 0.035f
        need(0.07f)
        text("•  •  •", x + 0.06f + 0.11f, y + 0.035f, 0.22f, 40f, FontRole.Body, ColorRole.Muted, pill = ColorRole.Paper, anim = pop)
        return (x + 1).coerceIn(1, MAX_SLIDES)
    }

    /**
     * Month planner: the month as a two-slide calendar page, each photo in the square of the day it was
     * taken; then the days themselves, two to a slide, under their dates.
     */
    private fun TemplateBuilder.calendar(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val zone = java.time.ZoneId.systemDefault()
        val dated = photos.mapNotNull { it.takenAt }.map { java.time.Instant.ofEpochMilli(it).atZone(zone).toLocalDate().withDayOfMonth(1) }
            .groupingBy { it }.eachCount().maxByOrNull { it.value }?.key
        val month = dated?.month ?: runCatching { java.time.Month.valueOf(st.month.uppercase()) }.getOrDefault(java.time.Month.of(1 + st.id.hashCode().mod(12)))
        val year = dated?.year ?: 2026
        val first = java.time.LocalDate.of(year, month, 1)
        val days = first.lengthOfMonth()
        val lead = first.dayOfWeek.value - 1
        val weeks = ceil((lead + days) / 7f).toInt()
        val name = month.getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.ENGLISH)
        text(name.uppercase(), lx(0.06f, 1.4f), 0.13f, 1.4f, fit(name, 1.4f, 170f, 0.66f), FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.9f, anim = rise)
        text("$year", rx(1.94f, 0.4f), 0.13f, 0.4f, 90f, FontRole.Head, ColorRole.Accent, TextAlign.End, bold = true, anim = rise)
        val cw = 1.88f / 7
        val gt = 0.27f
        val rh = (0.95f - gt) / weeks
        listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN").forEachIndexed { c, d -> small(d, lx(0.06f + c * cw + 0.015f, cw), 0.235f, cw, 18f, TextAlign.Start, ColorRole.Muted, spacing = 0.2f) }
        hline(0.06f, 1.94f, 0.25f, ColorRole.Ink, 2f)
        // Which day each photo belongs to: its date, or spread through the month for photos without one.
        val dayOf = (0 until count).map { k ->
            val t = photos.getOrNull(k)?.takenAt
            if (t != null) java.time.Instant.ofEpochMilli(t).atZone(zone).toLocalDate().let { if (it.month == month && it.year == year) it.dayOfMonth else null }
            else 1 + ((k + 0.5f) * days / count.coerceAtLeast(1)).toInt().coerceAtMost(days - 1)
        }
        val inCell = HashMap<Int, PhotoItem>()
        val placedAt = HashMap<Int, PhotoItem>()
        for (d in 1..days) {
            val pos = lead + d - 1
            val c = pos % 7; val r = pos / 7
            val l = 0.06f + c * cw; val t = gt + 0.01f + r * rh
            hline(l, l + cw, t + rh - 0.005f, ColorRole.Muted, 1f)
            val k = dayOf.indexOf(d)
            val takeIt = k >= 0 && k == i && remaining > 0
            if (takeIt) {
                val p = photo(l + 0.006f, t + 0.004f, l + cw - 0.006f, t + rh - 0.012f, anim = fade)
                if (p != null) { inCell[d] = p; placedAt[k] = p }
                shadowed(small("$d", lx(l + 0.02f, 0.1f), t + 0.025f, 0.1f, 22f, TextAlign.Start, ColorRole.Paper, spacing = 0f), 6f)
            } else small("$d", lx(l + 0.02f, 0.1f), t + 0.025f, 0.1f, 22f, TextAlign.Start, if (c >= 5) ColorRole.Accent else ColorRole.Ink, spacing = 0f)
        }
        // The days, big: photos not on the page yet, and the ones that are (copies), in order.
        var x = 2
        var row = 0
        var k = 0
        val big = ArrayList<Int>()
        while (k < count && big.size < 16) { big += k; k++ }
        for (j in big) {
            if (x >= MAX_SLIDES) break
            val t = if (row == 0) 0.1f else 0.56f
            val l = if (row == 0) x + 0.06f else x + 0.24f
            val r = if (row == 0) x + 0.76f else x + 0.94f
            val existing = placedAt[j]
            val p = existing?.let { twin(it, l, t, r, t + 0.36f, adjust = Adjust(), backdrop = false, over = true, anim = fade) }
                ?: if (j == i) photo(l, t, r, t + 0.36f, anim = fade) else null
            if (p != null) {
                val d = dayOf[j]
                val label = if (d != null) java.time.LocalDate.of(year, month, d).dayOfWeek.getDisplayName(java.time.format.TextStyle.SHORT, java.util.Locale.ENGLISH).uppercase() + " $d" else "${st.month3()}"
                small(label, if (row == 0) rx(x + 0.94f, 0.16f) else lx(x + 0.06f, 0.16f), t + 0.03f, 0.16f, 24f, if (row == 0) TextAlign.End else TextAlign.Start, ColorRole.Accent, spacing = 0.1f)
                text(st.label(j), if (row == 0) lx(x + 0.06f, 0.7f) else rx(x + 0.94f, 0.7f), t + 0.4f, 0.7f, 34f, FontRole.Hand, ColorRole.Ink, if (row == 0) TextAlign.Start else TextAlign.End, anim = rise)
                row++
                if (row == 2) { row = 0; x++ }
            }
        }
        // Anything left (more photos than the page and the days could show).
        while (remaining > 0 && x < MAX_SLIDES) {
            val t = if (row == 0) 0.1f else 0.56f
            photo(x + 0.06f, t, x + 0.94f, t + 0.36f, anim = fade)
            row++; if (row == 2) { row = 0; x++ }
        }
        return (x + if (row > 0) 1 else 0).coerceIn(2, MAX_SLIDES)
    }

    /**
     * In numbers: the trip counted (photos, days, kilometres, places: from the photos' dates and places
     * when they have them), one giant number to a slide with its photos, then a favourite.
     */
    private fun TemplateBuilder.numbers(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val h = st.id.hashCode().let { if (it < 0) -it else it }
        val times = photos.mapNotNull { it.takenAt }
        val dayCount = if (times.size >= 2) times.map { it / 86_400_000L }.toSet().size else if (photos.isEmpty()) 2 + h % 6 else max(info.days, 1)
        val geo = photos.filter { it.lat != null && it.lng != null }.sortedBy { it.takenAt ?: 0L }
        var km = 0.0
        for (j in 1 until geo.size) km += km(geo[j - 1].lat!!, geo[j - 1].lng!!, geo[j].lat!!, geo[j].lng!!)
        val kmText = when { geo.size >= 2 -> "%,d".format(km.roundToInt()); photos.isEmpty() -> "%,d".format(40 + h % 900); else -> null }
        val places = if (geo.isNotEmpty()) geo.map { (it.lat!! * 10).roundToInt() to (it.lng!! * 10).roundToInt() }.toSet().size else if (photos.isEmpty()) 2 + h % 5 else null
        val stats = listOfNotNull("$count" to "photos", "$dayCount" to if (dayCount == 1) "day" else "days", kmText?.let { it to "kilometres" }, places?.let { "$it" to if (it == 1) "place" else "places" })
        // Cover.
        small(st.title.uppercase(), lx(0.07f, 0.86f), 0.1f, 0.86f, 26f, TextAlign.Start, spacing = 0.3f)
        text("IN\nNUM\nBERS", lx(0.05f, 0.9f), 0.5f, 0.9f, 300f, FontRole.Head, ColorRole.Accent, TextAlign.Start, bold = true, lineHeight = 0.84f, anim = rise)
        small(st.kicker, lx(0.07f, 0.86f), 0.92f, 0.86f, 24f, TextAlign.Start, ColorRole.Muted)
        var x = 1
        for ((num, unit) in stats) {
            if (x >= MAX_SLIDES) break
            text(num, lx(x + 0.05f, 0.9f), 0.2f, 0.9f, fit(num, 0.9f, 420f, 0.58f), FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.85f, anim = rise)
            text(unit, lx(x + 0.07f, 0.8f), 0.37f, 0.8f, 64f, FontRole.Head, ColorRole.Accent, TextAlign.Start, anim = rise)
            if (remaining > 0) {
                val idx = i
                photo(x + 0.06f, 0.46f, x + 0.6f, 0.94f, anim = fade)
                small(st.label(idx), lx(x + 0.64f, 0.3f), 0.9f, 0.3f, 20f, TextAlign.Start, ColorRole.Muted)
            }
            if (remaining > 1) photo(x + 0.64f, 0.46f, x + 0.94f, 0.82f, anim = fade)
            x++
        }
        // The rest, four to a slide, counted.
        while (remaining > 1 && x < MAX_SLIDES - 1) {
            val n = min(4, remaining - 1)
            // Four in a grid; fewer share the slide (two stacked, or one wide over two).
            val cells = when (n) {
                1 -> listOf(floatArrayOf(0.06f, 0.08f, 0.94f, 0.88f))
                2 -> listOf(floatArrayOf(0.06f, 0.05f, 0.94f, 0.47f), floatArrayOf(0.06f, 0.51f, 0.94f, 0.93f))
                3 -> listOf(floatArrayOf(0.06f, 0.05f, 0.94f, 0.5f), floatArrayOf(0.06f, 0.54f, 0.49f, 0.93f), floatArrayOf(0.51f, 0.54f, 0.94f, 0.93f))
                else -> (0 until 4).map { c -> val l = 0.06f + (c % 2) * 0.45f; val t = 0.06f + (c / 2) * 0.46f; floatArrayOf(l, t, l + 0.43f, t + 0.4f) }
            }
            for (c in cells) {
                val idx = i
                photo(x + c[0], c[1], x + c[2], c[3], anim = fade)
                small("${idx + 1}/$count", lx(x + c[0], 0.2f), c[3] + 0.022f, 0.2f, 18f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
            }
            x++
        }
        // One favourite.
        if (remaining > 0 && x < MAX_SLIDES) {
            val idx = i
            text("1", lx(x + 0.05f, 0.4f), 0.17f, 0.4f, 300f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.85f, anim = rise)
            text("favourite", lx(x + 0.3f, 0.6f), 0.22f, 0.6f, 64f, FontRole.Head, ColorRole.Accent, TextAlign.Start, anim = rise)
            photo(x + 0.06f, 0.34f, x + 0.94f, 0.94f, anim = fade)
            shape(ShapeKind.Loop, x + 0.5f, 0.22f, 0.62f * W, 150f, ColorRole.Accent, -3f, stroke = 7f, anim = pop)
            small(st.label(idx), rx(x + 0.94f, 0.6f), 0.97f, 0.6f, 18f, TextAlign.End, ColorRole.Muted)
            x++
        }
        return x.coerceIn(2, MAX_SLIDES)
    }

    /**
     * Spiral notebook: lined paper with a red margin, the wire binding running along the top of every
     * slide, photos held by tape, notes in blue pen, a sticky note and arrows from the words to the photos.
     */
    private fun TemplateBuilder.spiral(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Lines)
        val s = (1 + ceil((count - 1).coerceAtLeast(0) / 2f).toInt()).coerceIn(1, MAX_SLIDES)
        slides = s
        for (x in 0 until s) set(box(x + 0.12f, 0f, x + 0.12f + 3f / W, 1f, ColorRole.Accent), 0xFFE7A1A1)
        // Page one.
        text(st.title, lx(0.17f, 0.78f), 0.15f, 0.78f, fit(st.title, 0.78f, 120f, 0.45f), FontRole.Head, ColorRole.Ink, TextAlign.Start, rotation = -2f, anim = Anim(AnimKind.Type, 0.2f, 0.9f))
        shape(ShapeKind.Wave, 0.45f, 0.22f, 0.55f * W, 30f, ColorRole.Accent)
        small("${st.month} 2026", rx(0.95f, 0.4f), 0.07f + 0.02f, 0.4f, 30f, TextAlign.End, ColorRole.Ink)
        photo(0.2f, 0.28f, 0.8f, 0.72f, -2f, PhotoStyle(borderWidth = 12f, borderColor = 0xFFFFFFFF, shadow = 10f), anim = fade)
        shape(ShapeKind.Tape, 0.5f, 0.28f, 180f, 50f, ColorRole.Muted, 3f)
        set(box(0.55f, 0.74f, 0.93f, 0.95f, ColorRole.Accent, rotation = 3f), 0xFFF6E7A1)
        text(wrap(st.kicker, 18), 0.74f, 0.845f, 0.34f, 34f, FontRole.Hand, ColorRole.Ink, rotation = 3f, anim = rise)
        text(st.label(0), lx(0.17f, 0.36f), 0.8f, 0.36f, 40f, FontRole.Hand, ColorRole.Ink, TextAlign.Start, rotation = -2f, anim = rise)
        var x = 1
        while (remaining > 0 && x < s) {
            for (row in 0..1) {
                if (remaining == 0) break
                val idx = i
                val up = row == 0
                val l = if (up) x + 0.2f else x + 0.4f
                val t = if (up) 0.1f else 0.53f
                val rot = if (up) 2.5f else -2f
                photo(l, t, l + 0.52f, t + 0.36f, rot, PhotoStyle(borderWidth = 10f, borderColor = 0xFFFFFFFF, shadow = 10f), anim = fade)
                shape(ShapeKind.Tape, l + 0.04f, t + 0.01f, 140f, 44f, ColorRole.Muted, -35f)
                shape(ShapeKind.Tape, l + 0.48f, t + 0.35f, 140f, 44f, ColorRole.Muted, -35f)
                val tx = if (up) x + 0.86f else x + 0.27f
                text(wrap(st.label(idx), 10), tx, t + 0.18f, 0.24f, 40f, FontRole.Hand, ColorRole.Ink, rotation = if (up) 4f else -4f, anim = rise)
                shape(ShapeKind.Arrow, if (up) x + 0.79f else x + 0.33f, t + 0.25f, 70f, 18f, ColorRole.Ink, if (up) 150f else 30f)
            }
            x++
        }
        text(st.close, s - 0.5f, 0.97f, 0.9f, 36f, FontRole.Hand, ColorRole.Accent)
        // The binding over everything, all along the top.
        shape(ShapeKind.Spiral, s / 2f, 0.035f, s * W, 0.07f * H, ColorRole.Muted)
        return s
    }

    /**
     * Countdown: the favourites ranked from N down to 1, a huge outlined number behind each, number one
     * full-bleed with its number solid; any extra photos as honourable mentions.
     */
    private fun TemplateBuilder.countdown(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val n = min(count, 10)
        val extra = count - n
        text("TOP\n$n", lx(0.06f, 0.88f), 0.42f, 0.88f, 330f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.82f, anim = rise)
        text("moments of ${st.month.lowercase()}", lx(0.08f, 0.86f), 0.76f, 0.86f, 52f, FontRole.Hand, ColorRole.Accent, TextAlign.Start, anim = rise)
        small(st.title.uppercase() + " · " + st.kicker, lx(0.08f, 0.86f), 0.84f, 0.86f, 20f, TextAlign.Start, ColorRole.Muted, spacing = 0.15f)
        var x = 1
        // Honourable mentions take the photos after the top n, so count those first in order.
        for (rank in n downTo 1) {
            if (x >= MAX_SLIDES) break
            val idx = i
            if (rank == 1) {
                photo(x.toFloat(), 0f, x + 1f, 1f, anim = fade)
                shadowed(text("1", lx(x + 0.05f, 0.5f), 0.22f, 0.5f, 460f, FontRole.Head, ColorRole.Paper, TextAlign.Start, bold = true, lineHeight = 0.85f, anim = pop), 16f)
                shadowed(text(st.label(idx), lx(x + 0.07f, 0.86f), 0.9f, 0.86f, 54f, FontRole.Head, ColorRole.Paper, TextAlign.Start, anim = rise), 12f)
            } else {
                val num = "$rank"
                val left = rank % 2 == 0
                val big = text(num, if (left) x + 0.2f else x + 0.8f, 0.42f, 0.9f, if (rank >= 10) 470f else 640f, FontRole.Head, ColorRole.Background, bold = true, lineHeight = 0.85f, anim = rise)
                items[items.indexOf(big)] = big.copy(outlineWidth = 5f, outlineColor = st.strong)
                val l = if (left) x + 0.32f else x + 0.06f
                photo(l, 0.14f, l + 0.62f, 0.8f, if (left) 1.5f else -1.5f, PhotoStyle(shadow = 18f), anim = fade)
                text("#$rank  ${st.label(idx)}", if (left) lx(x + 0.32f, 0.62f) else rx(x + 0.68f, 0.62f), 0.87f, 0.62f, 40f, FontRole.Head, ColorRole.Ink, if (left) TextAlign.Start else TextAlign.End, anim = rise)
            }
            x++
        }
        if (extra > 0) {
            while (remaining > 0 && x < MAX_SLIDES) {
                small("HONOURABLE MENTIONS", x + 0.5f, 0.05f, 0.9f, 20f, spacing = 0.3f)
                for (c in 0 until 6) {
                    if (remaining == 0) break
                    val l = x + 0.06f + (c % 2) * 0.45f; val t = 0.1f + (c / 2) * 0.29f
                    photo(l, t, l + 0.43f, t + 0.27f, anim = fade)
                }
                x++
            }
        }
        return x.coerceIn(2, MAX_SLIDES)
    }

    /**
     * Field guide: a title page, then plates (PLATE IV), each photo ruled in ink with its figure number,
     * its name in italics and a note on where it was seen; every third plate holds two figures.
     */
    private fun TemplateBuilder.field(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        small("A FIELD GUIDE TO", 0.5f, 0.26f, 0.8f, 22f, spacing = 0.4f)
        text(st.title, 0.5f, 0.37f, 0.86f, fit(st.title, 0.86f, 140f, 0.45f), FontRole.Head, ColorRole.Ink, anim = rise)
        text(st.kicker, 0.5f, 0.46f, 0.8f, 40f, FontRole.Hand, ColorRole.Ink, anim = rise)
        hline(0.42f, 0.58f, 0.52f, ColorRole.Accent, 2f)
        small("with $count plates", 0.5f, 0.56f, 0.6f, 20f, color = ColorRole.Muted, spacing = 0.2f)
        small("${st.where.uppercase()} · ${st.month.uppercase()} 2026", 0.5f, 0.9f, 0.8f, 18f, color = ColorRole.Muted, spacing = 0.3f)
        val ink = PhotoStyle(borderWidth = 3f, borderRole = ColorRole.Ink, borderColor = 0xFF2B2A26)
        var x = 1
        var plate = 1
        while (remaining > 0 && x < MAX_SLIDES) {
            small("PLATE ${roman(plate)}", x + 0.5f, 0.06f, 0.5f, 22f, spacing = 0.4f)
            hline(x + 0.1f, x + 0.9f, 0.085f, ColorRole.Ink, 1.5f)
            if (plate % 3 == 0 && remaining >= 2) {
                for (c in 0..1) {
                    val idx = i
                    val l = x + 0.08f + c * 0.44f
                    photo(l, 0.18f, l + 0.4f, 0.62f, style = ink, anim = fade)
                    small("fig. ${idx + 1}", lx(l, 0.4f), 0.66f, 0.4f, 18f, TextAlign.Start, ColorRole.Muted)
                    text(wrap(st.label(idx), 14), lx(l, 0.4f), 0.72f, 0.4f, 36f, FontRole.Hand, ColorRole.Ink, TextAlign.Start, anim = rise)
                }
            } else {
                val idx = i
                photo(x + 0.12f, 0.13f, x + 0.88f, 0.68f, style = ink, anim = fade)
                small("fig. ${idx + 1}", x + 0.5f, 0.72f, 0.4f, 20f, color = ColorRole.Muted, spacing = 0.15f)
                text(st.label(idx), x + 0.5f, 0.78f, 0.86f, 56f, FontRole.Hand, ColorRole.Ink, anim = rise)
                small("observed ${st.month.lowercase()} 2026, ${st.where}", x + 0.5f, 0.85f, 0.86f, 18f, color = ColorRole.Muted)
            }
            hline(x + 0.1f, x + 0.9f, 0.93f, ColorRole.Ink, 1.5f)
            small("${x + 1}", x + 0.5f, 0.955f, 0.2f, 16f, color = ColorRole.Muted)
            x++; plate++
        }
        return x.coerceIn(2, MAX_SLIDES)
    }

    /**
     * Tasting menu: a menu card listing the courses, then each course on its plate (the photo in a round
     * rim on a linen cloth), stepping left and right; the last word on the bill.
     */
    private fun TemplateBuilder.menu(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Linen)
        box(0.1f, 0.07f, 0.9f, 0.93f, ColorRole.Paper)
        box(0.13f, 0.09f, 0.87f, 0.91f, ColorRole.Ink, stroke = 2f)
        small("MENU", 0.5f, 0.16f, 0.6f, 28f, spacing = 0.6f)
        text(st.title, 0.5f, 0.24f, 0.7f, fit(st.title, 0.7f, 90f, 0.45f), FontRole.Head, ColorRole.Ink, anim = rise)
        small("a tasting menu · ${st.month.lowercase()}", 0.5f, 0.3f, 0.7f, 18f, color = ColorRole.Muted, spacing = 0.15f)
        val n = min(count, 9)
        val courses = (0 until n).joinToString("\n") { "${roman(it + 1)}.  ${st.label(it)}" }
        text(courses, 0.5f, 0.35f + n * 0.025f + 0.04f, 0.7f, 28f, FontRole.Hand, ColorRole.Ink, lineHeight = 1.75f, anim = rise)
        small("— ${st.kicker} —", 0.5f, 0.86f, 0.7f, 16f, color = ColorRole.Muted)
        var x = 1
        while (remaining > 0 && x < MAX_SLIDES) {
            val idx = i
            val cx = x + 0.5f + if (x % 2 == 0) 0.06f else -0.06f
            val d = 0.74f
            val dh = d * W / H
            photo(cx - d / 2, 0.42f - dh / 2, cx + d / 2, 0.42f + dh / 2, style = PhotoStyle(cornerRadius = 9999f, borderWidth = 30f, borderColor = 0xFFFFFFFF, shadow = 26f), anim = pop)
            small("${roman(idx + 1)}", x + 0.5f, 0.42f + dh / 2 + 0.06f, 0.3f, 22f, color = ColorRole.Accent, spacing = 0.3f)
            text(st.label(idx), x + 0.5f, 0.42f + dh / 2 + 0.11f, 0.86f, 50f, FontRole.Head, ColorRole.Ink, anim = rise)
            small(st.lineOr(idx, idx), x + 0.5f, 0.42f + dh / 2 + 0.17f, 0.8f, 18f, color = ColorRole.Muted, spacing = 0f)
            x++
        }
        text(st.close, x - 0.5f, 0.06f, 0.9f, 28f, FontRole.Head, ColorRole.Ink)
        return x.coerceIn(2, MAX_SLIDES)
    }

    /**
     * Bingo: a card of squares, each done one filled with its photo and ringed in grease pencil, FREE in
     * the middle; then the squares one by one with a tick and the word, and BINGO at the end.
     */
    private fun TemplateBuilder.bingo(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val g = when { count <= 8 -> 3; count <= 15 -> 4; else -> 5 }
        val freeCell = if (g % 2 == 1) g * g / 2 else -1
        // The photos, big, on the slides after the card (placed first so the card's squares can show them).
        val big = ArrayList<PhotoItem>()
        var x = 1
        var row = 0
        while (remaining > 0 && x < MAX_SLIDES) {
            val idx = i
            val up = row == 0
            val l = if (up) x + 0.06f else x + 0.34f
            val t = if (up) 0.06f else 0.5f
            val p = photo(l, t, l + 0.6f, t + 0.42f, if (up) -2f else 2f, PhotoStyle(borderWidth = 14f, borderColor = 0xFFFFFFFF, shadow = 14f), anim = fade) ?: break
            big += p
            text("✓ ${st.label(idx)}", if (up) lx(x + 0.7f, 0.28f) else rx(x + 0.3f, 0.28f), t + 0.3f, 0.28f, 38f, FontRole.Hand, ColorRole.Accent, if (up) TextAlign.Start else TextAlign.End, anim = rise)
            row++; if (row == 2) { row = 0; x++ }
        }
        val s = (x + if (row > 0) 1 else 0).coerceIn(2, MAX_SLIDES)
        slides = s
        // The card.
        text("${st.month.uppercase()} BINGO", 0.5f, 0.115f, 0.9f, fit("${st.month} BINGO", 0.9f, 110f, 0.62f), FontRole.Head, ColorRole.Ink, bold = true, anim = rise)
        small(st.title + " · " + st.kicker, 0.5f, 0.17f, 0.9f, 20f, color = ColorRole.Muted)
        val side = 0.88f
        val cell = side / g
        val ch = cell * W / H
        val top = 0.21f
        box(0.06f - 0.01f, top - 0.01f, 0.06f + side + 0.01f, top + ch * g + 0.01f, ColorRole.Paper)
        var j = 0
        for (c in 0 until g * g) {
            val l = 0.06f + (c % g) * cell; val t = top + (c / g) * ch
            box(l, t, l + cell, t + ch, ColorRole.Ink, stroke = 2f)
            if (c == freeCell) {
                text("FREE", l + cell / 2, t + ch / 2, cell, 34f, FontRole.Head, ColorRole.Accent, bold = true)
                continue
            }
            val p = big.getOrNull(j)
            if (p != null) {
                twin(p, l + 0.008f, t + 0.008f * W / H, l + cell - 0.008f, t + ch - 0.008f * W / H, adjust = Adjust(), backdrop = false, over = true, anim = fade)
                shape(ShapeKind.Loop, l + cell / 2, t + ch / 2, cell * W * 0.9f, ch * H * 0.9f, ColorRole.Accent, (j * 37 % 11) - 5f, stroke = 6f, anim = pop)
            } else small(if (j % 2 == 0) "next time" else "soon", l + cell / 2, t + ch / 2, cell, 20f, color = ColorRole.Muted)
            j++
        }
        text("BINGO!", s - 0.5f, 0.93f, 0.9f, 90f, FontRole.Hand, ColorRole.Accent, rotation = -4f, anim = pop)
        return s
    }

    // ---------------------------------------------------------------------------------------------
    // Wave two: type you can see through, comics, rounds, cards, zines, rings.

    /** The word a story spells in giant letters: its title if it's one short word, else its longest word, else its month. */
    private fun wordOf(st: Story): String {
        fun clean(s: String) = s.uppercase().filter { it in 'A'..'Z' }
        val words = st.title.split(' ', '-').map(::clean).filter { it.isNotEmpty() }
        val longest = words.maxByOrNull { it.length }.orEmpty()
        return listOfNotNull(words.singleOrNull(), longest.takeIf { it.length >= 4 }, clean(st.title), clean(st.month))
            .firstOrNull { it.length in 3..9 } ?: "YES"
    }

    /**
     * Letters: the story's word spelt across the carousel, one giant letter a slide with a photo showing
     * through it (it follows when that photo is swapped); then the photos come out of the letters as prints,
     * each marked with its letter.
     */
    private fun TemplateBuilder.letters(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val word = wordOf(st)
        val n = word.length
        val per = if (n + ceil(count / 2f).toInt() <= MAX_SLIDES) 2 else 4
        val s = (n + ceil(count.coerceAtLeast(1) / per.toFloat()).toInt()).coerceIn(2, MAX_SLIDES)
        slides = s
        // The prints first, so each letter can point at its photo.
        val prints = ArrayList<PhotoItem>()
        var x = n
        while (remaining > 0 && x < s) {
            for (c in 0 until per) {
                if (remaining == 0) break
                val idx = i
                val l: Float; val t: Float; val r: Float; val b: Float
                if (per == 2) { l = x + 0.08f; r = x + 0.92f; t = if (c == 0) 0.06f else 0.52f; b = t + 0.36f }
                else { l = x + 0.06f + (c % 2) * 0.45f; r = l + 0.43f; t = 0.07f + (c / 2) * 0.46f; b = t + 0.36f }
                val p = photo(l, t, r, b, anim = fade) ?: break
                prints += p
                val letter = word[idx % n].toString()
                val d = if (per == 2) 92f else 70f
                shape(ShapeKind.Circle, l + 0.01f + d / 2 / W, t - 0.005f + d / 2 / H, d, d, ColorRole.Accent, anim = pop)
                text(letter, l + 0.01f + d / 2 / W, t - 0.005f + d / 2 / H, d / W, d * 0.55f, FontRole.Head, ColorRole.Paper, bold = true, anim = pop)
                small(st.label(idx), lx(l, r - l), b + 0.03f, r - l, if (per == 2) 30f else 24f, TextAlign.Start, face = FontKey.Typewriter)
            }
            x++
        }
        // The word, a letter a slide.
        val size = min(H * 0.92f, W * 1.2f)
        for (k in 0 until n) {
            val t = text(word[k].toString(), k + 0.5f, 0.47f, 0.96f, size, FontRole.Head, ColorRole.Ink, bold = true, lineHeight = 0.8f, anim = rise)
            val src = prints.getOrNull(k % prints.size.coerceAtLeast(1))
            if (src != null) items[items.indexOf(t)] = t.copy(fillOf = src.id)
            small("${nn(k)}/${n.toString().padStart(2, '0')}", lx(k + 0.06f, 0.3f), 0.05f, 0.3f, 22f, TextAlign.Start, ColorRole.Muted, FontKey.Mono)
            small(if (k == 0) st.kicker else st.label(k % prints.size.coerceAtLeast(1)), k + 0.5f, 0.93f, 0.86f, 30f, face = FontKey.Typewriter)
        }
        text(st.close, rx(s - 0.08f, 0.6f), 0.975f - 0.03f, 0.6f, 40f, FontRole.Hand, ColorRole.Accent, TextAlign.End, anim = rise)
        return s
    }

    /**
     * Comic: a comic-book cover, then pages of panels in thick ink with white gutters; captions in yellow
     * boxes tell the story, speech bubbles and a sound-effect burst pop up, and it ends TO BE CONTINUED.
     */
    private fun TemplateBuilder.comic(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Halftone)
        val ink = PhotoStyle(borderWidth = 9f, borderColor = 0xFF111111)
        // Plan the pages: three panels, two, then a splash page, as the photos allow.
        val plan = ArrayList<Int>()
        var left = (count - 1).coerceAtLeast(0)
        var k = 0
        while (left > 0 && plan.size < MAX_SLIDES - 1) {
            val want = intArrayOf(3, 2, 1, 2)[k % 4]
            val take = min(want, left)
            plan += take; left -= take; k++
        }
        val s = (1 + plan.size).coerceIn(2, MAX_SLIDES)
        slides = s
        // Cover.
        photo(0.05f, 0.2f, 0.95f, 0.93f, style = ink, anim = fade)
        box(0.05f, 0.035f, 0.95f, 0.18f, ColorRole.Accent)
        box(0.05f, 0.035f, 0.95f, 0.18f, ColorRole.Ink, stroke = 9f)
        val title = st.title.uppercase()
        val tt = text(title, 0.5f, 0.11f, 0.86f, fit(title, 0.86f, 150f, 0.62f), FontRole.Head, ColorRole.Paper, bold = true, lineHeight = 0.9f, anim = rise)
        items[items.indexOf(tt)] = tt.copy(outlineWidth = 6f, outlineColor = 0xFF111111)
        box(0.07f, 0.215f, 0.3f, 0.275f, ColorRole.Paper)
        box(0.07f, 0.215f, 0.3f, 0.275f, ColorRole.Ink, stroke = 5f)
        small("No. 1 · ${st.month3()}", 0.185f, 0.245f, 0.23f, 26f, face = FontKey.Condensed)
        shape(ShapeKind.Burst, 0.76f, 0.83f, 0.36f * W, 0.36f * W, ColorRole.Accent, -8f, anim = pop)
        text(wrap(st.kicker.uppercase(), 12), 0.76f, 0.83f, 0.26f, 30f, FontRole.Head, ColorRole.Ink, bold = true, rotation = -8f, anim = pop)
        // Pages.
        val sfx = listOf("WOW!", "YES!", "BOOM!", "AAH!", "ZING!", "WHOA!")
        val says = listOf("look at this!", "best day ever", "one more?", "no way!", "I could stay here", "pinch me")
        var line = 0
        for ((pg, nP) in plan.withIndex()) {
            val x = (pg + 1).toFloat()
            if (x >= s) break
            val panels: List<FloatArray> = when (nP) {
                3 -> listOf(floatArrayOf(0.05f, 0.04f, 0.95f, 0.5f), floatArrayOf(0.05f, 0.52f, 0.485f, 0.96f), floatArrayOf(0.515f, 0.52f, 0.95f, 0.96f))
                2 -> listOf(floatArrayOf(0.05f, 0.04f, 0.95f, 0.49f), floatArrayOf(0.05f, 0.51f, 0.95f, 0.96f))
                else -> listOf(floatArrayOf(0.05f, 0.04f, 0.95f, 0.96f))
            }
            for ((j, c) in panels.withIndex()) {
                val idx = i
                photo(x + c[0], c[1], x + c[2], c[3], style = ink, anim = fade) ?: break
                val pw = c[2] - c[0]
                // A caption box on the first panel of each page, the story told in order.
                if (j == 0) {
                    val cap = wrap((if (pg > 0 && pg % 3 == 0) "Meanwhile… " else "") + st.lineOr(line, idx), if (pw > 0.6f) 34 else 18)
                    line++
                    val lines = cap.count { it == '\n' } + 1
                    val bh = (lines * 30f * 1.2f + 30f) / H
                    val bw = min(pw - 0.04f, 0.62f)
                    box(x + c[0], c[1], x + c[0] + bw, c[1] + bh, ColorRole.Accent)
                    box(x + c[0], c[1], x + c[0] + bw, c[1] + bh, ColorRole.Ink, stroke = 5f)
                    small(cap, lx(x + c[0] + 0.02f, bw - 0.04f), c[1] + bh / 2, bw - 0.04f, 30f, TextAlign.Start, face = FontKey.Condensed, spacing = 0.02f, lh = 1.2f)
                }
                // A speech bubble now and then, a sound effect on splash pages.
                if (nP == 1) {
                    shape(ShapeKind.Burst, x + c[2] - 0.2f, c[3] - 0.14f, 0.34f * W, 0.3f * W, ColorRole.Accent, 6f, anim = pop)
                    val w0 = sfx[(pg + st.n) % sfx.size]
                    val fx = text(w0, x + c[2] - 0.2f, c[3] - 0.14f, 0.3f, 64f, FontRole.Head, ColorRole.Paper, bold = true, rotation = 6f, anim = pop)
                    items[items.indexOf(fx)] = fx.copy(outlineWidth = 5f, outlineColor = 0xFF111111)
                } else if ((idx + pg) % 2 == 1 || j == panels.size - 1 && pg % 2 == 0) {
                    val bw = min(0.4f, pw * 0.7f); val bh = bw * W * 0.62f / H
                    val bx = x + c[2] - 0.03f - bw / 2; val by = c[1] + 0.03f + bh / 2 + if (j == 0) 0.08f else 0f
                    shape(ShapeKind.Bubble, bx, by, bw * W, bh * H, ColorRole.Ink, anim = pop)
                    text(wrap(says[(idx + st.n) % says.size], 10), bx, by - bh * 0.1f, bw * 0.76f, 46f, FontRole.Hand, ColorRole.Ink, anim = pop)
                }
            }
        }
        // The last panel's sign-off.
        val lx0 = s - 1 + 0.5f
        box(lx0 - 0.3f, 0.885f, lx0 + 0.42f, 0.945f, ColorRole.Accent)
        box(lx0 - 0.3f, 0.885f, lx0 + 0.42f, 0.945f, ColorRole.Ink, stroke = 5f)
        small("TO BE CONTINUED…", lx0 + 0.06f, 0.915f, 0.68f, 34f, face = FontKey.Condensed, spacing = 0.08f)
        return s
    }

    /**
     * This or that: two photos a slide, one over the other with a big OR between them, rounds numbered;
     * the last slide is a scorecard to fill in. Made for comments ("2B, 3A…").
     */
    private fun TemplateBuilder.versus(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val rounds = ceil(count / 2f).toInt()
        val s = (rounds + 2).coerceIn(2, MAX_SLIDES)
        slides = s
        // Cover.
        text("THIS", lx(0.07f, 0.86f), 0.26f, 0.86f, 230f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.9f, anim = rise)
        shape(ShapeKind.Circle, 0.5f, 0.47f, 230f, 230f, ColorRole.Accent, anim = pop)
        text("or", 0.5f, 0.462f, 0.3f, 110f, FontRole.Hand, ColorRole.Paper, anim = pop)
        text("THAT", rx(0.93f, 0.86f), 0.68f, 0.86f, 230f, FontRole.Head, ColorRole.Ink, TextAlign.End, bold = true, lineHeight = 0.9f, anim = rise)
        small("${st.title.uppercase()} EDITION · $rounds ROUNDS", 0.5f, 0.86f, 0.9f, 24f, spacing = 0.2f)
        small("pick one each time, then tell me in the comments", 0.5f, 0.9f, 0.9f, 22f, color = ColorRole.Muted, spacing = 0f)
        // Rounds.
        var x = 1
        while (remaining > 0 && x < s - 1) {
            val single = remaining == 1
            val idx = i
            if (single) {
                photo(x.toFloat(), 0f, x + 1f, 1f, anim = fade)
                text("WILD CARD", x + 0.5f, 0.07f, 0.5f, 34f, FontRole.Head, ColorRole.Paper, bold = true, pill = ColorRole.Accent, spacing = 0.12f, anim = pop)
                shadowed(text(st.label(idx), x + 0.5f, 0.9f, 0.86f, 50f, FontRole.Head, ColorRole.Paper, anim = rise))
            } else {
                for (h in 0 until 2) {
                    val t = if (h == 0) 0f else 0.505f
                    photo(x.toFloat(), t, x + 1f, t + 0.495f, anim = fade)
                    val letter = if (h == 0) "A" else "B"
                    val ly = if (h == 0) 0.06f else 0.94f
                    shape(ShapeKind.Circle, x + 0.09f, ly, 84f, 84f, ColorRole.Paper, anim = pop)
                    text(letter, x + 0.09f, ly, 0.08f, 46f, FontRole.Head, ColorRole.Ink, bold = true, anim = pop)
                    val lab = st.label(idx + h)
                    val lw = min(0.56f, (lab.length * 0.6f * 34f + 60f) / W)
                    text(lab, x + 0.16f + lw / 2, ly, lw, 34f, FontRole.Head, ColorRole.Ink, pill = ColorRole.Paper, anim = rise)
                }
                shape(ShapeKind.Circle, x + 0.5f, 0.5f, 170f, 170f, ColorRole.Accent, anim = pop)
                text("or", x + 0.5f, 0.493f, 0.2f, 80f, FontRole.Hand, ColorRole.Paper, anim = pop)
                text("ROUND ${(x).toString().padStart(2, '0')}", rx(x + 0.95f, 0.4f), 0.06f, 0.3f, 24f, FontRole.Body, ColorRole.Ink, TextAlign.End, spacing = 0.15f, pill = ColorRole.Paper)
            }
            x++
        }
        // Scorecard.
        val sx = (s - 1).toFloat()
        text("YOUR\nPICKS", lx(sx + 0.07f, 0.86f), 0.17f, 0.86f, 150f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, lineHeight = 0.88f, anim = rise)
        val rows = min(rounds, 10)
        val gap = min(0.065f, 0.58f / rows.coerceAtLeast(1))
        for (r in 0 until rows) {
            val y = 0.35f + r * gap
            small("ROUND ${(r + 1).toString().padStart(2, '0')}", lx(sx + 0.08f, 0.4f), y, 0.4f, 28f, TextAlign.Start, face = FontKey.Mono)
            for (h in 0 until 2) {
                shape(ShapeKind.Circle, sx + 0.62f + h * 0.15f, y, 62f, 62f, ColorRole.Ink, stroke = 3f)
                small(if (h == 0) "A" else "B", sx + 0.62f + h * 0.15f, y, 0.08f, 28f)
            }
            hline(sx + 0.08f, sx + 0.92f, y + gap / 2, ColorRole.Muted, 1.5f)
        }
        text("comment your picks ↓", sx + 0.5f, 0.95f, 0.9f, 44f, FontRole.Hand, ColorRole.Accent, anim = pop)
        return s
    }

    /**
     * Trading cards: the back of a card on the cover, then a card per slide: the photo in a coloured
     * border, its name, a type line, three stat bars and its number in the set; a checklist to finish.
     */
    private fun TemplateBuilder.card(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Dots)
        val n = min(count, MAX_SLIDES - 2)
        val s = (n + 2).coerceIn(2, MAX_SLIDES)
        slides = s
        val ch = min(0.82f, 0.72f * W / 0.716f / H)
        val cw = ch * H * 0.716f / W
        val ct = 0.5f - ch / 2; val cb = 0.5f + ch / 2
        val bpx = 0.055f * min(cw * W, ch * H)
        val bw = bpx / W; val bh = bpx / H
        fun frame(x: Float) = shape(ShapeKind.Card, x + 0.5f, 0.5f, cw * W, ch * H, ColorRole.Accent, anim = pop)
        // The back.
        box(0.5f - cw / 2, ct, 0.5f + cw / 2, cb, ColorRole.Ink)
        shape(ShapeKind.Rect, 0.5f, 0.5f, cw * W * 0.55f, cw * W * 0.55f, ColorRole.Accent, 45f, stroke = 6f)
        frame(0f)
        val title = st.title.uppercase()
        text(title, 0.5f, 0.47f, cw * 0.8f, fit(title, cw * 0.8f, 110f, 0.62f), FontRole.Head, ColorRole.Paper, bold = true, anim = rise)
        small("SERIES 1 · $n CARDS", 0.5f, 0.55f, cw * 0.8f, 22f, color = ColorRole.Paper, spacing = 0.25f)
        small(st.kicker, 0.5f, cb + 0.04f, 0.9f, 26f, color = ColorRole.Ink, face = FontKey.Typewriter)
        // The cards.
        val types = listOf("rare", "holo", "common", "legendary", "uncommon", "first edition")
        val stats = listOf("MOOD", "LIGHT", "VIBE", "STORY")
        for (k in 0 until n) {
            val x = (k + 1).toFloat()
            val idx = i
            val l = x + 0.5f - cw / 2 + bw; val r = x + 0.5f + cw / 2 - bw
            val pb = ct + bh + (ch - 2 * bh) * 0.58f
            box(l, ct + bh, r, cb - bh, ColorRole.Paper)
            photo(l, ct + bh, r, pb, anim = fade) ?: break
            frame(x)
            val inner = r - l
            text(st.label(idx).uppercase(), lx(l + 0.03f, inner - 0.06f), pb + 0.035f, inner - 0.06f, fit(st.label(idx), inner - 0.06f, 46f, 0.6f), FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, anim = rise)
            small("${types[(idx * 7 + st.n) % types.size]} · ${st.where.lowercase()}", lx(l + 0.03f, inner - 0.06f), pb + 0.075f, inner - 0.06f, 20f, TextAlign.Start, ColorRole.Muted, FontKey.Mono, spacing = 0.04f)
            for (j in 0 until 3) {
                val y = pb + 0.115f + j * 0.042f
                val v = 55 + (idx * 31 + j * 17 + st.n * 7) % 45
                small(stats[(j + idx) % stats.size], lx(l + 0.03f, 0.2f), y, 0.2f, 20f, TextAlign.Start, face = FontKey.Mono)
                val bl = l + 0.2f; val br = r - 0.1f
                box(bl, y - 0.006f, br, y + 0.006f, ColorRole.Muted)
                box(bl, y - 0.006f, bl + (br - bl) * v / 100f, y + 0.006f, ColorRole.Accent)
                small("$v", rx(r - 0.03f, 0.07f), y, 0.07f, 20f, TextAlign.End, face = FontKey.Mono)
            }
            small("${(idx + 1).toString().padStart(3, '0')}/${n.toString().padStart(3, '0')}", rx(r - 0.03f, 0.3f), cb - bh - 0.022f, 0.3f, 18f, TextAlign.End, ColorRole.Muted, FontKey.Mono)
        }
        // Checklist.
        val sx = (s - 1).toFloat()
        text("CHECKLIST", lx(sx + 0.08f, 0.84f), 0.1f, 0.84f, 96f, FontRole.Head, ColorRole.Ink, TextAlign.Start, bold = true, anim = rise)
        val gap = min(0.06f, 0.72f / n.coerceAtLeast(1))
        for (k in 0 until n) {
            val y = 0.2f + k * gap
            shape(ShapeKind.Rect, sx + 0.11f, y, 34f, 34f, ColorRole.Ink, stroke = 3f)
            text("✓", sx + 0.115f, y - 0.004f, 0.08f, 40f, FontRole.Hand, ColorRole.Accent, anim = pop)
            small("${(k + 1).toString().padStart(3, '0')}   ${st.label(k)}", lx(sx + 0.17f, 0.75f), y, 0.75f, 26f, TextAlign.Start, face = FontKey.Mono, spacing = 0.02f)
        }
        text("got them all", rx(sx + 0.92f, 0.6f), 0.94f, 0.6f, 44f, FontRole.Hand, ColorRole.Accent, TextAlign.End, rotation = -3f, anim = pop)
        return s
    }

    /** Ransom-note letters: each cut from a different scrap, in a different face, a little crooked. */
    private fun TemplateBuilder.ransom(s: String, cx: Float, cy: Float, size: Float, seed: Int) {
        val rnd = java.util.Random(seed.toLong())
        val faces = listOf(FontKey.Poster, FontKey.Serif, FontKey.Typewriter, FontKey.Condensed, FontKey.Magazine, FontKey.Display)
        val papers = listOf(0xFFFFFFFFL, 0xFF141414L, 0xFFF2E6C8L, 0xFFD9D4CAL, -1L)
        val step = size * 0.78f / W
        var x = cx - step * (s.length - 1) / 2
        for (ch in s) {
            if (ch != ' ') {
                val rot = rnd.nextInt(13) - 6f
                val paper = papers[rnd.nextInt(papers.size)]
                val b = shape(ShapeKind.Rect, x, cy + (rnd.nextInt(5) - 2) * 0.003f, size * 0.74f, size * 0.95f, ColorRole.Accent, rot, anim = pop)
                if (paper != -1L) set(b, paper)
                val t = text(ch.toString(), x, cy, step * 1.2f, size * (0.66f + rnd.nextInt(3) * 0.06f), FontRole.Head, ColorRole.Ink, bold = rnd.nextBoolean(),
                    rotation = rot, face = faces[rnd.nextInt(faces.size)], lineHeight = 1f, anim = pop)
                set(t, if (paper == 0xFF141414L || paper == -1L) 0xFFFFFFFFL else 0xFF141414L)
            }
            x += step
        }
    }

    /**
     * Zine: a cut-and-paste photocopied zine. Photos copied in black and white, each over a block of one
     * bright ink set slightly off (like a riso print out of register); titles in ransom-note letters,
     * captions typed on strips, tape over the corners.
     */
    private fun TemplateBuilder.zine(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        val copy = Adjust(saturation = -1f, contrast = 0.35f, exposure = 0.05f)
        var pages = 0
        run { var left = count - 1; var k = 0; while (left > 0) { left -= if (k % 2 == 0 || left == 1) 1 else 2; k++; pages++ } }
        val s = (1 + pages).coerceIn(2, MAX_SLIDES)
        slides = s
        fun print(l: Float, t: Float, r: Float, b: Float, rot: Float): PhotoItem? {
            val off = 0.018f
            shape(ShapeKind.Rect, (l + r) / 2 + off, (t + b) / 2 + off * W / H, (r - l) * W, (b - t) * H, ColorRole.Accent, rot + 1.2f, anim = fade)
            val p = photo(l, t, r, b, rot, anim = fade) ?: return null
            items[items.indexOf(p)] = p.copy(adjust = copy)
            shape(ShapeKind.Tape, l + 0.03f, t, 150f, 46f, ColorRole.Muted, rot - 35f)
            shape(ShapeKind.Tape, r - 0.03f, b, 150f, 46f, ColorRole.Muted, rot - 35f)
            return p
        }
        fun strip(s0: String, cx: Float, cy: Float, max: Float, rot: Float) {
            val w = min(max, s0.length * 28f * 0.68f / W + 0.07f)
            box(cx - w / 2, cy - 0.022f, cx + w / 2, cy + 0.022f, ColorRole.Paper, rot)
            small(s0, cx, cy, w - 0.03f, 28f, face = FontKey.Typewriter, spacing = 0.02f, rotation = rot)
        }
        // Cover.
        print(0.12f, 0.3f, 0.88f, 0.84f, -2.5f)
        ransom(wordOf(st).take(8), 0.5f, 0.15f, min(150f, 0.9f * W / (wordOf(st).take(8).length * 0.78f)), st.n)
        strip("issue no. 1 · ${st.kicker}", 0.5f, 0.92f, 0.8f, 1.5f)
        // Pages: a big print, then a pair overlapping.
        var x = 1
        var k = 0
        while (remaining > 0 && x < s) {
            val idx = i
            if (k % 2 == 0 || remaining == 1) {
                val rot = if (k % 4 == 0) -2f else 2.5f
                print(x + 0.1f, 0.14f, x + 0.9f, 0.74f, rot) ?: break
                val word = st.label(idx).uppercase().filter { it.isLetter() || it == ' ' }.trim().let { w -> if (w.length <= 14) w else w.split(' ').filter { it.isNotEmpty() }.maxBy { it.length }.take(14) }
                if (word.isNotBlank()) ransom(word, x + 0.5f, 0.84f, min(84f, 0.88f * W / (word.length * 0.78f)), st.n + idx)
                strip(wrap(st.lineOr(k / 2, idx), 40).substringBefore('\n'), x + 0.5f, 0.06f, 0.86f, -1f)
            } else {
                print(x + 0.06f, 0.06f, x + 0.66f, 0.46f, -3f) ?: break
                strip(st.label(idx), x + 0.68f, 0.5f, 0.5f, 2f)
                val idx2 = i
                if (print(x + 0.34f, 0.54f, x + 0.94f, 0.94f, 2.5f) != null) strip(st.label(idx2), x + 0.3f, 0.6f, 0.44f, -2f)
            }
            x++; k++
        }
        val end = (s - 1).toFloat()
        text("photocopied with love", rx(end + 0.95f, 0.7f), 0.975f, 0.7f, 30f, FontRole.Hand, ColorRole.Ink, TextAlign.End, rotation = -2f, anim = rise)
        return s
    }

    /** Text [s] repeated round a ring of radius [r] canvas px centred at ([cx], [cy]). */
    private fun TemplateBuilder.ring(s: String, cx: Float, cy: Float, r: Float, size: Float, color: ColorRole, face: FontKey?, shadow: Float = 0f): TextItem {
        val unit = "$s · "
        val fits = (2 * Math.PI * r / (size * 0.74f)).toInt()
        val reps = (fits / unit.length).coerceAtLeast(1)
        val str = unit.repeat(reps)
        val side = 2 * (r + size * 0.75f)
        val t = text(str, cx, cy, side / W, size, FontRole.Head, color, bold = true, face = face, anim = Anim(AnimKind.Type, 0.1f, 1.2f))
        val n = t.copy(ring = true, frame = Frame(cx * W, cy * H, side, side), letterSpacing = 0f, shadow = shadow)
        items[items.indexOf(t)] = n
        return n
    }

    /**
     * Rings: each photo cut into a circle with its name running round it; every third goes full-bleed with
     * the words circling the middle of the picture instead.
     */
    private fun TemplateBuilder.rings(st: Story): Int {
        background = Background(colorRole = ColorRole.Background)
        val s = count.coerceIn(2, MAX_SLIDES)
        slides = s
        val d = min(0.7f * W, 0.62f * H)
        fun circle(x: Float, cy: Float, dd: Float) =
            photo(x + 0.5f - dd / 2 / W, cy - dd / 2 / H, x + 0.5f + dd / 2 / W, cy + dd / 2 / H, style = PhotoStyle(cornerRadius = dd / 2), anim = fade)
        // Cover.
        circle(0f, 0.47f, d)
        ring(st.title.uppercase(), 0.5f, 0.47f, d / 2 + 48f, 46f, ColorRole.Ink, FontKey.Grotesk)
        small(st.kicker, 0.5f, 0.9f, 0.9f, 28f, face = FontKey.Typewriter)
        var x = 1
        while (remaining > 0 && x < s) {
            val idx = i
            if (x % 3 == 0) {
                photo(x.toFloat(), 0f, x + 1f, 1f, anim = fade) ?: break
                ring(st.label(idx).uppercase(), x + 0.5f, 0.5f, 0.3f * W, 40f, ColorRole.Paper, FontKey.Grotesk, 10f)
            } else {
                circle(x.toFloat(), 0.47f, d) ?: break
                ring(st.label(idx).uppercase(), x + 0.5f, 0.47f, d / 2 + 48f, 46f, if (x % 2 == 0) ColorRole.Accent else ColorRole.Ink, FontKey.Grotesk)
                small("${nn(idx)} — ${st.where.lowercase()}", x + 0.5f, 0.9f, 0.8f, 24f, color = ColorRole.Muted, face = FontKey.Mono)
            }
            x++
        }
        return s
    }
}
