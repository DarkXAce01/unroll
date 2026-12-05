package io.github.darkxace01.unroll.model

import kotlin.math.ceil
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * Story templates: each one is designed around one camera roll (a weekend in Paris, a day in my life, a
 * month of autumn) and shown in the gallery with exactly those photos, in order, never repeating. The
 * words belong to the story too (a "[03]" index, "croissant.jpg", "7:30 am"), so the preview reads as a
 * finished post; with the user's own photos the same words are there to be retyped.
 *
 * Coordinates as in [TemplateBuilder]: x in slide widths, y as a fraction of the height.
 */
object Stories {

    data class Story(
        val id: String,
        val label: String,
        val category: Category,
        /** The name on the cover ("Paris", "November"). */
        val title: String,
        /** A small line under it ("a long weekend · 2026"). */
        val kicker: String,
        val month: String,
        /** One short word or two per photo, in order: captions, file names, place names. */
        val labels: List<String>,
        /** Clock times per photo, for the day-in-my-life timeline. */
        val times: List<String> = emptyList(),
        /** A few sentences in the story's voice, one per page. */
        val para: String,
        /** The cover title cut into four corners. */
        val corners: List<String>,
        /** The last page's big words. */
        val close: String,
        /** Washi tape / folder / highlight colour, and a strong colour for big type. */
        val soft: Long,
        val strong: Long,
        val tags: String,
        /** The design it ships in first; the others are alternatives, tried side by side on the sheets. */
        val designs: List<String>,
        /** The photo the Feature design opens on, across two slides (a wide one); null keeps the story's order. */
        val wide: Int? = null,
        /** Where it happened, for a small location tag (the title if empty). */
        val place: String = "",
    ) {
        val where get() = place.ifEmpty { title }
        val n get() = labels.size
        fun label(i: Int) = labels[Math.floorMod(i, labels.size)]
        private val lines by lazy { para.split(". ").map { it.trim().trimEnd('.') + "." } }
        fun line(i: Int) = lines[Math.floorMod(i, lines.size)]
        /** Line [i] of the story, or once the story is told, photo [k]'s caption (never the same line twice). */
        fun lineOr(i: Int, k: Int) = if (i < lines.size) lines[i] else label(k)
    }

    /** Every story, bundled or not; only [ready] ones become templates. */
    val stories: List<Story> by lazy { base + MoreStories.list }

    private val base = listOf(
        // Told with the photo-first shoots already bundled (same ids, so the same photos).
        Story("van_couple", "Van days", Category.Travel, "Van days", "a weekend on the hill · 2026", "June",
            listOf("made it", "on the roof", "top of the world", "pink hour", "cold drinks", "our spot", "lights out"),
            para = "We drove until the city was small. Sat on the roof until the sky went pink. Cold drinks, warm hands, no plans.",
            corners = listOf("VAN", "DAYS", "WITH", "YOU"), close = "SAME TIME NEXT YEAR", soft = 0xFFBFD9D3, strong = 0xFFD0603F,
            tags = "van road trip couple sunset summer weekend camper friends", designs = listOf("journal", "corners", "clean")),
        Story("city_couple", "City date", Category.Love, "City date", "a whole day downtown", "February",
            listOf("you", "downtown", "the yellow bus", "the rooftop", "close", "guess who"),
            para = "A whole day with nowhere to be. You, me and the city. Rooftops and bad jokes. Let's do it again soon.",
            corners = listOf("YOU", "&", "THE", "CITY"), close = "LOVE YOU", soft = 0xFFF0D3CF, strong = 0xFFC2362F,
            tags = "couple love date city valentine together boyfriend girlfriend", designs = listOf("chat", "letter", "files", "clean")),
        Story("winter_magic", "Snow day", Category.Portraits, "Snow day", "the first snow this year", "January",
            listOf("first snow", "cold cheeks", "fur and frost", "hello, winter", "quiet", "pink in the snow", "that smile", "last light"),
            para = "The first snow came overnight. Everything went quiet. Cold cheeks, warm coat. Winter, you can stay a while.",
            corners = listOf("SNOW", "DAY", "IN", "PINK"), close = "HELLO WINTER", soft = 0xFFD5DEEA, strong = 0xFFC2416A,
            tags = "winter snow portrait girl cold january photoshoot", designs = listOf("letter", "corners", "scrap")),
        Story("van_solo", "Blue van", Category.Fashion, "Blue van", "an outfit and an old van", "September",
            listOf("keys", "the blue one", "road ready", "parked", "chrome"),
            para = "Found the bluest van in town. The outfit matched, obviously. Chrome, denim, golden hour.",
            corners = listOf("THE", "BLUE", "VAN", "EDIT"), close = "SEE YOU ON THE ROAD", soft = 0xFFC9DDE6, strong = 0xFF2F6E8E,
            tags = "fashion outfit ootd van retro vintage lookbook style", designs = listOf("files", "clean")),
        Story("paris", "Paris", Category.Travel, "Paris", "a long weekend · spring 2026", "April",
            listOf("first coffee", "the pink café", "the tower", "croissant", "Montmartre", "our window", "the little red car",
                "the bookshop", "rooftops", "patisserie", "Le Marais", "the Seine", "last night"),
            para = "We walked everywhere and ate everything. Every street looked like a postcard. The bookshop could have kept us all day. Coffee, then more coffee. We'll be back before the croissants go cold.",
            corners = listOf("PARIS", "IN", "THE", "SPRING"), close = "LOVE PARIS", soft = 0xFFE8C9C1, strong = 0xFFB8322A,
            tags = "paris france travel city europe weekend trip spring cafe croissant eiffel",
            designs = listOf("magazine", "journal", "corners", "files", "feature"), wide = 11),
        Story("rome", "Rome", Category.Travel, "Roma", "summer vacation · 2026", "July",
            listOf("first morning", "caffè", "the little Fiat", "side streets", "flower balconies", "Trevi",
                "the vespa", "the view", "spritz o'clock", "aperitivo", "pizza night", "blue hour"),
            para = "Three days, a hundred steps, one scooter. Pizza counts as dinner every night in July. Every corner had a fountain and a story. We stayed out until the stones cooled down. Ciao, Roma, until next summer.",
            corners = listOf("CIAO", "BELLA", "RO", "MA"), close = "CIAO ROMA", soft = 0xFFE9CFA6, strong = 0xFFC4462A,
            tags = "rome italy roma travel europe summer vacation gelato vespa italian holiday",
            designs = listOf("receipt", "recap", "letter", "scrap", "clean")),
        Story("dayinlife", "A day in my life", Category.Recap, "a day in my life", "a slow tuesday", "May",
            listOf("slow start", "breakfast in bed", "oats and a magazine", "5k", "stretch", "deep work", "sea break", "sunset", "candles on", "dinner out"),
            times = listOf("7:10 am", "7:45 am", "8:30 am", "9:15 am", "10:00 am", "11:30 am", "4:30 pm", "7:00 pm", "8:15 pm", "9:00 pm"),
            para = "Nothing big happened and it was perfect. Coffee first, always. A run to clear my head. Laptop, then the sea. Candles on before it got dark.",
            corners = listOf("JUST", "AN", "ORDINARY", "DAY"), close = "SAME TIME TOMORROW", soft = 0xFFDCD3C3, strong = 0xFF2E2B27,
            tags = "day in my life routine everyday morning vlog daily life aesthetic coffee work",
            designs = listOf("timeline", "files", "clean")),
        Story("autumn", "November", Category.Recap, "November", "a month of slow things", "November",
            listOf("the park", "warm hands", "golden trees", "coffee and a book", "pressed leaves", "new notebook", "pumpkins",
                "steam", "slow mornings", "candles", "rainy window", "in the leaves"),
            para = "November was soft and slow. Leaves underfoot, a book every week. Candles from four o'clock. Rain on the window and nowhere to be.",
            corners = listOf("FALL", "IN", "THE", "CITY"), close = "LOVE FALL", soft = 0xFFD9B98C, strong = 0xFFB0361F,
            tags = "november autumn fall cosy cozy month recap leaves monthly reading candles",
            designs = listOf("calendar", "recap", "letter", "corners", "journal")),
        Story("beach", "Beach days", Category.Outdoor, "Beach days", "summer on the coast · 2026", "August",
            listOf("umbrellas", "from above", "packed", "found it", "jump in", "melting", "the shore", "the café", "harbour", "golden"),
            para = "Salt in our hair for a week straight. Ice cream before noon, always. The sea was the clearest blue. We stayed until the sun went down.",
            corners = listOf("SEA", "SALT", "SUN", "SAND"), close = "MORE SUMMER", soft = 0xFFBFDCE0, strong = 0xFF1F6B78,
            tags = "beach summer sea coast holiday vacation ocean swim ice cream island",
            designs = listOf("line", "feature", "scrap", "letter", "clean")),
        Story("tokyo", "Tokyo", Category.Travel, "Tokyo", "two weeks in Japan · 2026", "March",
            listOf("Shinjuku", "ramen", "back alleys", "the temple garden", "from the 40th floor", "tonkotsu", "sushi", "lanterns", "neon", "Tokyo Tower"),
            para = "Ramen for breakfast is a valid choice. One quiet garden, a thousand loud streets. Every alley glowed after dark. We ate our way across the city.",
            corners = listOf("TOKYO", "IN", "MARCH", "26"), close = "ARIGATO", soft = 0xFFE3C2C6, strong = 0xFFD12E3A,
            tags = "tokyo japan travel asia city neon ramen kyoto trip",
            designs = listOf("strip", "files", "recap", "feature", "corners"), wide = 4),
        Story("winter", "Winter holidays", Category.Celebrations, "December", "the holiday season", "December",
            listOf("warm hands", "the market", "hot chocolate", "together", "the red tram", "wrapping", "the tree", "by the fire", "night tram", "presents", "sparklers"),
            para = "December smelled like cinnamon and pine. Markets every weekend. Wrapping paper everywhere. Cocoa by the fire until midnight.",
            corners = listOf("MERRY", "AND", "BRIGHT", "26"), close = "HAPPY HOLIDAYS", soft = 0xFFD9C3A5, strong = 0xFFA82A2A,
            tags = "christmas winter holidays december festive market snow cocoa family xmas",
            designs = listOf("bingo", "letter", "journal", "scrap", "recap")),
    )

    /** Stories whose photos are bundled. */
    val ready = setOf("van_couple", "city_couple", "winter_magic", "van_solo", "autumn", "beach", "dayinlife", "paris", "rome", "tokyo", "winter",
        "anniversary", "bali", "birthday", "bakery", "baby",
        "art_studio", "autumn_walk", "bday_kid", "boat", "brunch", "camping", "candle_brand", "cat", "cherry_blossom",
        "christmas_home", "city_night", "cocktails", "coffee", "cooking", "corfu", "corgi_autumn", "couple_beach",
        "cycling", "date_night", "desert", "farmers_market", "fashion_film", "film_35mm", "fishing_coast", "florist",
        "friends", "golden_hour", "graduation", "gym", "halloween", "high_tea", "hiking", "hotel", "iceland",
        "iceland_trip", "lake_cabin", "lavender", "london", "morocco", "mountains", "moving", "music", "nails",
        "new_year", "nyc", "nz_trip", "ocean", "ootd", "photography", "picnic", "pizza", "plants", "pottery",
        "pregnancy", "pumpkin_patch", "puppy", "rainy_day", "real_estate", "road_trip", "running", "safari",
        "santorini", "sicily", "ski", "skincare", "small_business", "snow_day", "spa", "summer_recap", "sunset",
        "surf", "sushi", "swiss", "temple_festival", "tennis", "train", "tropical", "tulips", "valentines", "vintage", "wedding", "wine", "yoga", "engagement")

    /** Every design a story can be told in. */
    val designs = listOf(
        "bleed", "haze", "board", "journal", "recap", "timeline", "corners", "files", "feature", "letter", "scrap", "clean",
        "torn", "soft", "editorial", "prints", "words", "mono", "pano", "clip",
    ) + Mechanics.names

    private val designTags = mapOf(
        "bleed" to "full bleed poster photo background big type seamless", "haze" to "blur soft dreamy background prints",
        "board" to "texture kraft linen prints tape collage big type", "torn" to "torn paper seamless rip full bleed",
        "soft" to "blur frame border clean simple", "editorial" to "editorial minimal clean white magazine",
        "prints" to "prints collage photos scattered", "words" to "grid words minimal", "mono" to "black and white monochrome noir",
        "pano" to "panorama wide seamless location", "clip" to "print clip simple colour",
        "journal" to "journal memory book scrapbook tape handwritten", "recap" to "recap monthly dump newspaper editorial numbered",
        "timeline" to "day in my life timeline routine hours", "corners" to "editorial minimal title clean", "files" to "desktop folders files computer aesthetic",
        "feature" to "panorama seamless grid landscape", "letter" to "love letter romantic script", "scrap" to "scrapbook grid dense collage",
        "clean" to "clean collage minimal white simple",
    )

    /** One template per story whose photos are bundled, in its first design. */
    val templates: List<Template> by lazy {
        stories.filter { it.id in ready }.map { st -> make(st, st.designs.first(), "st-${st.id}") }
    }

    /** Every story in every design, bundled photos or not: for layout tests and the comparison sheets. */
    val all: List<Template> by lazy { stories.filter { it.id in ready }.flatMap { st -> designs.map { d -> make(st, d, "st-$d-${st.id}") } } }

    private fun theme(st: Story, d: String) = Mechanics.theme(st, d) ?: when (d) {
        "bleed" -> Theme("Poster", 0xFF141414, 0xFFFFFFFF, 0xFFFFFFFF, st.strong, 0xFFBDBDBD, FontKey.Condensed, FontKey.Typewriter, FontKey.Hand)
        "haze" -> Theme("Haze", 0xFF2A2A2A, 0xFFFFFFFF, 0xFFFFFFFF, st.soft, 0xFFD8D8D8, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "board" -> Theme("Kraft", 0xFFC9B597, 0xFFFFFFFF, 0xFF221E19, st.strong, 0xFF6F6558, FontKey.Condensed, FontKey.Typewriter, FontKey.Hand)
        "editorial", "words" -> Theme("Gallery white", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF161616, 0xFF161616, 0xFF8E8E8E, FontKey.Magazine, FontKey.Sans, FontKey.Marker)
        "prints" -> Theme("Stone", 0xFFE6E4E0, 0xFFFFFFFF, 0xFF1E1E1E, 0xFF1E1E1E, 0xFF8A8782, FontKey.Magazine, FontKey.Sans, FontKey.Marker)
        "mono" -> Theme("Ink", 0xFF0C0C0C, 0xFFFFFFFF, 0xFFF2F2F2, 0xFFF2F2F2, 0xFF8A8A8A, FontKey.Magazine, FontKey.Sans, FontKey.Marker)
        "clip" -> Theme("Deep", st.strong, 0xFFFFFFFF, 0xFFF4EFE8, 0xFFF4EFE8, 0xFFC9BFB4, FontKey.Magazine, FontKey.Sans, FontKey.Marker)
        "torn", "soft", "pano" -> Theme("Gallery white", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF161616, st.strong, 0xFF8E8E8E, FontKey.Magazine, FontKey.Sans, FontKey.Marker)
        "journal" -> Theme("Memory book", 0xFFF1ECE2, 0xFFFFFFFF, 0xFF2A2622, st.soft, 0xFF8C847A, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "recap" -> Theme("Newsprint", 0xFFEAE6DD, 0xFFFFFFFF, 0xFF151515, st.strong, 0xFF6E6A63, FontKey.Condensed, FontKey.Typewriter, FontKey.Hand)
        "timeline" -> Theme("Morning", 0xFFF7F5F0, 0xFFFFFFFF, 0xFF1E1D1B, st.strong, 0xFF9A958D, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "corners" -> Theme("Cream", 0xFFF2EEE6, 0xFFFFFFFF, 0xFF1E1C1A, st.strong, 0xFF8E877E, FontKey.Condensed, FontKey.Typewriter, FontKey.ElegantItalic)
        "files" -> Theme("Desktop", 0xFFE7E6E2, 0xFFFFFFFF, 0xFF1D1D1F, st.soft, 0xFF85847F, FontKey.Grotesk, FontKey.Mono, FontKey.Hand)
        "feature" -> Theme("Gallery white", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF161616, st.strong, 0xFF8E8E8E, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        "letter" -> Theme("Letter", 0xFFF4EFE7, 0xFFFFFFFF, 0xFF221F1C, st.strong, 0xFF8C847A, FontKey.Condensed, FontKey.ElegantItalic, FontKey.Hand)
        "scrap" -> Theme("Scrapbook", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF1A1A1A, st.soft, 0xFF8A8782, FontKey.ElegantItalic, FontKey.Typewriter, FontKey.Hand)
        else -> Theme("Clean", 0xFFFFFFFF, 0xFFFFFFFF, 0xFF161616, st.strong, 0xFF9A9A9A, FontKey.Elegant, FontKey.Typewriter, FontKey.Hand)
    }

    private fun make(st: Story, d: String, id: String) = Template(
        id = id, name = st.label, category = st.category, theme = theme(st, d),
        sample = st.n, tags = "${st.tags} ${designTags[d] ?: Mechanics.tags[d].orEmpty()} ${st.kicker}", kit = "st", layout = d, shoot = st.id,
        lead = if (d == "feature" || d == "pano") st.wide else null,
    ) {
        // Lay out on a long strip, then trim to the slides actually used.
        slides = MAX_SLIDES
        slides = when (d) {
            "journal" -> journal(st)
            "recap" -> recap(st)
            "timeline" -> timeline(st)
            "corners" -> corners(st)
            "files" -> files(st)
            "feature" -> feature(st)
            "letter" -> letter(st)
            "scrap" -> scrap(st)
            "bleed" -> bleed(st)
            "haze" -> haze(st)
            "board" -> board(st)
            "torn" -> torn(st)
            "soft" -> soft(st)
            "editorial" -> editorial(st)
            "prints" -> prints(st)
            "words" -> words(st)
            "mono" -> monochrome(st)
            "pano" -> pano(st)
            "clip" -> clip(st)
            in Mechanics.names -> Mechanics.build(this, st, d)
            else -> clean(st)
        }
    }

    private val fade = Anim(AnimKind.Fade, 0f, 0.7f)
    private val rise = Anim(AnimKind.Rise, 0.15f, 0.6f)
    private val pop = Anim(AnimKind.Pop, 0.2f, 0.5f)
    private val print = PhotoStyle(borderWidth = 16f, borderColor = 0xFFFFFFFF, shadow = 14f)
    private val bigPrint = PhotoStyle(borderWidth = 22f, borderColor = 0xFFFFFFFF, shadow = 20f)

    /** Index of the photo placed next. */
    private val TemplateBuilder.i get() = count - remaining

    private fun nn(i: Int) = (i + 1).toString().padStart(2, '0')

    /** Centre of a box [w] wide whose left edge is at [x] (for left-aligned text), and right-edge twin. */
    private fun lx(x: Float, w: Float) = x + w / 2
    private fun rx(x: Float, w: Float) = x - w / 2

    private fun TemplateBuilder.small(s: String, cx: Float, cy: Float, w: Float = 0.6f, size: Float = 24f, align: TextAlign = TextAlign.Center,
                                      color: ColorRole = ColorRole.Ink, face: FontKey = FontKey.Typewriter, spacing: Float = 0.06f) =
        text(s, cx, cy, w, size, FontRole.Body, color, align, spacing = spacing, face = face, anim = rise)

    private fun TemplateBuilder.tape(cx: Float, cy: Float, rot: Float) = shape(ShapeKind.Tape, cx, cy, 190f, 54f, ColorRole.Accent, rot)

    private fun TemplateBuilder.hline(x0: Float, x1: Float, y: Float, color: ColorRole = ColorRole.Ink, h: Float = 3f) =
        shape(ShapeKind.Line, (x0 + x1) / 2, y, (x1 - x0) * W, h, color)

    // ---------------------------------------------------------------------------------------------

    /**
     * A memory book: cream paper, a running header, the title on the spine, taped prints with a
     * handwritten caption each, and now and then one photo with a word in quotes over it.
     */
    private fun TemplateBuilder.journal(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        fun header(s: Int) {
            small("${st.title}, ${st.kicker}", lx(s + 0.06f, 0.7f), 0.04f, 0.7f, 22f, TextAlign.Start, ColorRole.Muted)
            small("memory book · ${nn(s)}", rx(s + 0.94f, 0.4f), 0.04f, 0.4f, 22f, TextAlign.End, ColorRole.Muted)
            hline(s + 0.06f, s + 0.94f, 0.062f, ColorRole.Muted, 2f)
        }
        header(0)
        text(st.title, 0.13f, 0.55f, 0.82f, 150f, FontRole.Head, ColorRole.Ink, rotation = -90f, anim = rise)
        photo(0.27f, 0.13f, 0.93f, 0.7f, 1.5f, print, anim = fade)
        tape(0.6f, 0.125f, -3f)
        text(st.label(0), 0.6f, 0.78f, 0.6f, 64f, FontRole.Hand, ColorRole.Ink, rotation = -2f, anim = Anim(AnimKind.Type, 0.3f, 0.9f))
        small(st.line(0), 0.6f, 0.88f, 0.62f, 24f, color = ColorRole.Muted)
        var s = 1
        while (remaining > 0) {
            header(s)
            if (s % 3 == 2 || remaining == 1) {
                val k = i
                // One photo, its word in quotes under it (ink on paper reads on any photo), a line of the story.
                photo(s + 0.08f, 0.11f, s + 0.92f, 0.71f, style = PhotoStyle(shadow = 10f), anim = fade)
                text("“${st.label(k).uppercase()}”", s + 0.5f, 0.785f, 0.84f, 58f, FontRole.Body, ColorRole.Ink, spacing = 0.12f, face = FontKey.Elegant, anim = rise)
                text(st.lineOr(1 + s / 3, k), s + 0.5f, 0.87f, 0.78f, 36f, FontRole.Head, ColorRole.Muted, anim = rise)
            } else {
                val a = i
                photo(s + 0.07f, 0.11f, s + 0.6f, 0.5f, -2.5f, print, anim = fade)
                tape(s + 0.33f, 0.105f, 4f)
                text(st.label(a), s + 0.8f, 0.3f, 0.36f, 54f, FontRole.Hand, ColorRole.Ink, rotation = 4f, anim = rise)
                if (remaining > 0) {
                    val b = i
                    photo(s + 0.38f, 0.52f, s + 0.93f, 0.92f, 2f, print, anim = Anim(AnimKind.Fade, 0.25f, 0.6f))
                    tape(s + 0.9f, 0.54f, 40f)
                    text(st.label(b), s + 0.2f, 0.74f, 0.34f, 54f, FontRole.Hand, ColorRole.Ink, rotation = -5f, anim = rise)
                }
            }
            s++
        }
        return s
    }

    /**
     * A monthly recap on newsprint: the month's name huge across the first cut, "(monthly)" and
     * "recap" in typewriter, every photo numbered [01], [02]...
     */
    private fun TemplateBuilder.recap(st: Story): Int {
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Paper)
        fun num(x: Float, y: Float, end: Boolean = false) {
            val w = 0.2f
            small("[${nn(i)}]", if (end) rx(x, w) else lx(x, w), y, w, 24f, if (end) TextAlign.End else TextAlign.Start)
        }
        small("(monthly)", lx(0.07f, 0.4f), 0.075f, 0.4f, 30f, TextAlign.Start)
        text(st.month.uppercase(), 1f, 0.235f, 1.94f, 400f, FontRole.Head, ColorRole.Ink, bold = true, lineHeight = 0.9f, anim = rise)
        small("RECAP", rx(1.93f, 0.4f), 0.075f, 0.4f, 30f, TextAlign.End, spacing = 0.3f)
        hline(0.07f, 1.93f, 0.4f, ColorRole.Ink, 3f)
        text(st.para, lx(0.07f, 0.44f), 0.66f, 0.44f, 30f, FontRole.Body, ColorRole.Ink, TextAlign.Start, lineHeight = 1.35f, anim = rise)
        small(st.kicker, lx(0.07f, 0.44f), 0.93f, 0.44f, 22f, TextAlign.Start, ColorRole.Muted)
        num(0.57f, 0.445f); photo(0.57f, 0.47f, 0.95f, 0.93f, anim = fade)
        num(1.06f, 0.445f); photo(1.06f, 0.47f, 1.5f, 0.82f, anim = fade)
        num(1.94f, 0.535f, end = true); photo(1.56f, 0.56f, 1.94f, 0.93f, anim = Anim(AnimKind.Fade, 0.2f, 0.6f))
        var s = 2
        while (remaining > 0) {
            when {
                remaining == 1 -> {
                    num(s + 0.08f, 0.1f); photo(s + 0.08f, 0.125f, s + 0.92f, 0.86f, anim = fade)
                    small("END OF ${st.month.uppercase()}", rx(s + 0.92f, 0.6f), 0.91f, 0.6f, 24f, TextAlign.End, spacing = 0.3f)
                }
                remaining == 2 -> {
                    num(s + 0.06f, 0.045f); photo(s + 0.06f, 0.07f, s + 0.94f, 0.49f, anim = fade)
                    num(s + 0.94f, 0.515f, end = true); photo(s + 0.06f, 0.54f, s + 0.94f, 0.95f, anim = fade)
                }
                s % 2 == 0 -> {
                    num(s + 0.06f, 0.045f); photo(s + 0.06f, 0.07f, s + 0.94f, 0.56f, anim = fade)
                    if (remaining > 0) { num(s + 0.06f, 0.6f); photo(s + 0.06f, 0.625f, s + 0.47f, 0.95f, anim = fade) }
                    if (remaining > 0) { num(s + 0.53f, 0.6f); photo(s + 0.53f, 0.625f, s + 0.94f, 0.95f, anim = fade) }
                }
                else -> {
                    num(s + 0.06f, 0.045f); photo(s + 0.06f, 0.07f, s + 0.52f, 0.95f, anim = fade)
                    if (remaining > 0) { num(s + 0.94f, 0.045f, end = true); photo(s + 0.57f, 0.07f, s + 0.94f, 0.49f, anim = fade) }
                    if (remaining > 0) { num(s + 0.94f, 0.515f, end = true); photo(s + 0.57f, 0.54f, s + 0.94f, 0.95f, anim = fade) }
                }
            }
            s++
        }
        return s
    }

    /**
     * One line running through the whole carousel, photos above and below it, each with its time on
     * the line: a day from the first coffee to the last candle.
     */
    private fun TemplateBuilder.timeline(st: Story): Int {
        text("a day in\nmy life", lx(0.08f, 0.8f), 0.17f, 0.8f, 120f, FontRole.Head, ColorRole.Ink, TextAlign.Start, lineHeight = 0.95f, anim = rise)
        small(st.kicker, lx(0.08f, 0.6f), 0.31f, 0.6f, 26f, TextAlign.Start, ColorRole.Muted)
        // Photos alternate above and below the line, so neighbours may overlap in x: wide photos, and the
        // spacing stretched so the last one ends just before a cut.
        val n = count
        val pw = 0.56f
        val first = 0.42f
        val used = Math.round(first + (n - 1) * 0.45f + pw).coerceIn(2, MAX_SLIDES)
        val step = if (n > 1) (used - 0.06f - pw - first) / (n - 1) else 0f
        hline(0f, used.toFloat(), 0.5f, ColorRole.Ink, 3f)
        for (k in 0 until n) {
            val x = first + k * step
            val up = k % 2 == 1
            val cx = x + pw / 2
            // Photo, then its caption, then the line; the time sits just across the line.
            (if (up) photo(x, 0.06f, x + pw, 0.4f, anim = fade) else photo(x, 0.6f, x + pw, 0.94f, anim = fade)) ?: break
            shape(ShapeKind.Circle, cx, 0.5f, 22f, 22f, ColorRole.Ink)
            small(st.times.getOrNull(k) ?: "${7 + k}:00", cx, if (up) 0.53f else 0.47f, 0.3f, 30f, spacing = 0.04f)
            text(st.label(k), cx, if (up) 0.435f else 0.565f, pw, 50f, FontRole.Hand, ColorRole.Ink, anim = rise)
        }
        return used
    }

    /**
     * The cover title cut into the four corners of a full-bleed photo; then one photo a page on cream
     * with a tiny caption, and big closing words.
     */
    private fun TemplateBuilder.corners(st: Story): Int {
        photo(0f, 0f, 1f, 1f, anim = fade)
        val c = st.corners
        val w = 0.6f
        // Condensed capitals are about half an em wide: the longest corner word sets the size for all four.
        val size = minOf(190f, 0.55f * W / (0.72f * c.maxOf { it.length }))
        fun corner(s: String, x: Float, y: Float, end: Boolean) =
            text(s, if (end) rx(x, w) else lx(x, w), y, w, size, FontRole.Head, ColorRole.Paper, if (end) TextAlign.End else TextAlign.Start, bold = true, lineHeight = 0.9f, shadow = 10f, anim = rise)
        corner(c[0], 0.05f, 0.09f, false); corner(c[1], 0.95f, 0.09f, true)
        corner(c[2], 0.05f, 0.91f, false); corner(c[3], 0.95f, 0.91f, true)
        var s = 1
        val last = count - 1
        while (remaining > 0) {
            val k = i
            if (s % 2 == 1) {
                photo(s + 0.12f, 0.1f, s + 0.88f, 0.78f, anim = fade)
                text(st.label(k), s + 0.5f, 0.85f, 0.7f, 44f, FontRole.Hand, ColorRole.Ink, anim = rise)
                small("${nn(k - 1)} / ${nn(last - 1)}", s + 0.5f, 0.92f, 0.4f, 20f, color = ColorRole.Muted, spacing = 0.2f)
            } else {
                small("${nn(k - 1)} / ${nn(last - 1)}", s + 0.5f, 0.09f, 0.4f, 20f, color = ColorRole.Muted, spacing = 0.2f)
                text(st.label(k), s + 0.5f, 0.16f, 0.7f, 44f, FontRole.Hand, ColorRole.Ink, anim = rise)
                photo(s + 0.2f, 0.23f, s + 0.8f, 0.9f, anim = fade)
            }
            s++
        }
        text(st.close.replace(" ", "\n"), s + 0.5f, 0.47f, 0.9f, 230f, FontRole.Head, ColorRole.Accent, bold = true, lineHeight = 0.88f, anim = rise)
        small(st.kicker, s + 0.5f, 0.75f, 0.8f, 24f, color = ColorRole.Muted, spacing = 0.2f)
        return s + 1
    }

    /** A folder on the desktop: a tab and a body in the soft colour, the name under it. */
    private fun TemplateBuilder.folder(cx: Float, cy: Float, name: String) {
        shape(ShapeKind.Rect, cx - 50f / W, cy - 0.06f, 90f, 30f, ColorRole.Accent)
        shape(ShapeKind.Rect, cx, cy, 190f, 140f, ColorRole.Accent)
        small(name, cx, cy + 0.085f, 0.3f, 24f, face = FontKey.Mono, spacing = 0f)
    }

    /**
     * A computer desktop: folders, files named like the photos ("croissant.jpg") and now and then a
     * photo opened in a window.
     */
    private fun TemplateBuilder.files(st: Story): Int {
        val file = { k: Int -> st.label(k).lowercase().replace(" ", "_").replace("'", "") + ".jpg" }
        small("~/photos/${st.title.lowercase().replace(" ", "_")}", lx(0.07f, 0.7f), 0.05f, 0.7f, 28f, TextAlign.Start, face = FontKey.Mono, spacing = 0f)
        folder(0.2f, 0.17f, st.title.lowercase()); folder(0.5f, 0.17f, "favourites"); folder(0.8f, 0.17f, "do not open")
        val win = PhotoStyle(frame = FrameKind.Browser, shadow = 24f)
        var k = i
        photo(0.08f, 0.33f, 0.92f, 0.86f, style = win, anim = pop)
        small(file(k), 0.5f, 0.92f, 0.6f, 26f, face = FontKey.Mono, spacing = 0f)
        var s = 1
        val tile = PhotoStyle(cornerRadius = 14f)
        while (remaining > 0) {
            if (s % 3 == 0 || remaining == 1) {
                k = i
                photo(s + 0.1f, 0.12f, s + 0.9f, 0.78f, style = win, anim = pop)
                small(file(k), s + 0.5f, 0.85f, 0.6f, 26f, face = FontKey.Mono, spacing = 0f)
            } else {
                for (cell in 0 until 4) {
                    if (remaining == 0) break
                    k = i
                    val col = cell % 2; val row = cell / 2
                    val l = s + 0.08f + col * 0.44f; val t = 0.07f + row * 0.46f
                    photo(l, t, l + 0.4f, t + 0.36f, style = tile, anim = Anim(AnimKind.Fade, 0.1f * cell, 0.5f))
                    // One file per page highlighted, like a selection.
                    text(file(k), l + 0.2f, t + 0.395f, 0.4f, 24f, FontRole.Body, ColorRole.Ink, spacing = 0f, face = FontKey.Mono,
                        pill = if (cell == s % 4) ColorRole.Accent else null, anim = rise)
                }
            }
            s++
        }
        return s
    }

    /**
     * A landscape across the first two slides with a grid of four details sitting over the cut; then
     * quiet white pages, alternating one big photo and a pair.
     */
    private fun TemplateBuilder.feature(st: Story): Int {
        photo(0f, 0f, 2f, 1f, anim = fade)
        text(st.title, lx(0.07f, 0.9f), 0.85f, 0.9f, 120f, FontRole.Head, ColorRole.Paper, TextAlign.Start, shadow = 12f, anim = rise)
        small(st.kicker.uppercase(), lx(0.07f, 0.9f), 0.93f, 0.9f, 22f, TextAlign.Start, ColorRole.Paper, spacing = 0.25f).let { items[items.indexOf(it)] = it.copy(shadow = 8f) }
        val cell = PhotoStyle(borderWidth = 10f, borderColor = 0xFFFFFFFF)
        val gx = listOf(0.62f, 1.0f); val gy = listOf(0.26f, 0.5f)
        for (r in 0 until 2) for (c in 0 until 2) photo(gx[c], gy[r], gx[c] + 0.38f, gy[r] + 0.24f, style = cell, anim = Anim(AnimKind.Pop, 0.15f * (r * 2 + c), 0.5f))
        var s = 2
        var line = 0
        while (remaining > 0) {
            if (s % 2 == 0 || remaining == 1) {
                val k = i
                photo(s + 0.1f, 0.1f, s + 0.9f, 0.82f, anim = fade)
                small(st.lineOr(line++, k).uppercase(), s + 0.5f, 0.9f, 0.8f, 20f, color = ColorRole.Muted, spacing = 0.2f)
            } else {
                photo(s + 0.1f, 0.08f, s + 0.9f, 0.48f, anim = fade)
                photo(s + 0.1f, 0.52f, s + 0.9f, 0.92f, anim = Anim(AnimKind.Fade, 0.2f, 0.6f))
            }
            s++
        }
        return s
    }

    /**
     * "A love letter to July": script over huge condensed capitals on a full-bleed photo, then pages
     * with the story told one line at a time in italics.
     */
    private fun TemplateBuilder.letter(st: Story): Int {
        photo(0f, 0f, 1f, 1f, anim = fade)
        // Bold condensed capitals run about 0.72 em: the month fills the width without breaking.
        val big = minOf(320f, 0.9f * W / (0.72f * st.month.length))
        text(st.month.uppercase(), 0.5f, 0.3f, 0.98f, big, FontRole.Head, ColorRole.Accent, bold = true, lineHeight = 0.9f, shadow = 10f, anim = rise)
        text("a love letter to", 0.5f, 0.3f - big * 0.62f / H, 0.9f, 96f, FontRole.Hand, ColorRole.Paper, rotation = -4f, shadow = 8f, anim = Anim(AnimKind.Type, 0.2f, 1f))
        var s = 1
        var line = 0
        while (remaining > 0) {
            if (s % 2 == 1 || remaining == 1) {
                val k = i
                photo(s + 0.08f, 0.08f, s + 0.92f, 0.66f, anim = fade)
                text(st.lineOr(line++, k), s + 0.5f, 0.78f, 0.78f, 46f, FontRole.Body, ColorRole.Ink, lineHeight = 1.2f, anim = rise)
            } else {
                val k = i
                photo(s + 0.06f, 0.1f, s + 0.49f, 0.66f, -1.5f, print, anim = fade)
                if (remaining > 0) photo(s + 0.51f, 0.24f, s + 0.94f, 0.8f, 2f, print, anim = Anim(AnimKind.Fade, 0.2f, 0.6f))
                text(st.lineOr(line++, k), s + 0.3f, 0.84f, 0.5f, 40f, FontRole.Body, ColorRole.Ink, lineHeight = 1.2f, anim = rise)
            }
            s++
        }
        text("with love,\n${st.title}", s - 0.25f, 0.93f, 0.45f, 48f, FontRole.Hand, ColorRole.Accent, rotation = -3f, lineHeight = 0.95f, anim = rise)
        return s
    }

    /** A tight grid of small photos filling each slide, one big tilted print taped over the middle. */
    private fun TemplateBuilder.scrap(st: Story): Int {
        val used = ceil(count / 7f).toInt().coerceIn(1, MAX_SLIDES)
        val gap = 0.012f
        for (s in 0 until used) {
            val left = remaining
            if (left == 0) break
            val slidesLeft = used - s
            val k = left / slidesLeft + if (left % slidesLeft > 0) 1 else 0
            val cells = (k - 1).coerceAtLeast(1)
            val rows = ceil(cells / 2f).toInt()
            for (c in 0 until cells) {
                val col = c % 2; val row = c / 2
                val wide = c == cells - 1 && cells % 2 == 1
                val l = if (wide) s + gap else s + gap + col * 0.5f
                val r = if (wide) s + 1 - gap else l + 0.5f - gap * 1.5f
                val t = gap / 2 + row * (1f / rows)
                photo(l, t, r, t + 1f / rows - gap, anim = Anim(AnimKind.Fade, 0.06f * c, 0.5f))
            }
            if (remaining > 0 && k > 1) {
                val rot = if (s % 2 == 0) -4f else 3.5f
                photo(s + 0.16f, 0.24f, s + 0.84f, 0.72f, rot, bigPrint, anim = pop)
                tape(s + 0.5f, 0.235f, rot + 2f)
            }
            if (s == 0) text(st.title.lowercase(), 0.5f, 0.84f, 0.9f, 170f, FontRole.Hand, ColorRole.Paper, rotation = -4f, shadow = 12f, anim = rise)
        }
        return used
    }

    /**
     * Clean collage: a framed single on white with the title, then three stacked, a pair side by side,
     * two stacked, and the last photo full-bleed (across two slides when it's wide).
     */
    private fun TemplateBuilder.clean(st: Story): Int {
        photo(0.14f, 0.12f, 0.86f, 0.72f, anim = fade)
        text(st.title, 0.5f, 0.8f, 0.9f, 84f, FontRole.Head, ColorRole.Ink, anim = rise)
        small(st.kicker.uppercase(), 0.5f, 0.87f, 0.8f, 20f, color = ColorRole.Muted, spacing = 0.3f)
        var s = 1
        var p = 0
        val g = 0.012f
        while (remaining > 0) {
            if (remaining == 1) {
                // The last photo full-bleed: across two slides when it's wide enough to take it, else one.
                val span = if (nextAspect() >= 1.25f && photos.isNotEmpty()) 2 else 1
                photo(s.toFloat(), 0f, s + span.toFloat(), 1f, anim = fade)
                s += span
                break
            }
            when (p++ % 3) {
                0 -> if (remaining >= 4) for (r in 0 until 3) photo(s + 0.1f, 0.06f + r * 0.3f, s + 0.9f, 0.34f + r * 0.3f, anim = Anim(AnimKind.Fade, 0.1f * r, 0.5f))
                else { photo(s + 0.06f, 0.2f, s + 0.5f - g, 0.8f, anim = fade); photo(s + 0.5f + g, 0.2f, s + 0.94f, 0.8f, anim = fade) }
                1 -> { photo(s + 0.06f, 0.2f, s + 0.5f - g, 0.8f, anim = fade); photo(s + 0.5f + g, 0.2f, s + 0.94f, 0.8f, anim = Anim(AnimKind.Fade, 0.15f, 0.5f)) }
                else -> { photo(s + 0.1f, 0.08f, s + 0.9f, 0.49f, anim = fade); photo(s + 0.1f, 0.51f, s + 0.9f, 0.92f, anim = Anim(AnimKind.Fade, 0.15f, 0.5f)) }
            }
            s++
        }
        return s
    }

    // ---------------------------------------------------------------------------------------------
    // Full bleed: a background running unbroken across every slide (photos, a blurred photo, or a
    // texture), with prints and big type on top crossing the cuts. The background photos are backdrops,
    // so the background sheet can swap them for a colour or texture.

    /** Spaced capitals in the magazine serif, for small captions. */
    private fun TemplateBuilder.caption(s: String, cx: Float, cy: Float, color: ColorRole = ColorRole.Ink, size: Float = 30f, w: Float = 0.8f, align: TextAlign = TextAlign.Center, shadow: Float = 0f) =
        text(s.uppercase(), cx, cy, w, size, FontRole.Head, color, align, spacing = 0.28f, anim = rise, shadow = shadow)

    /** A small location tag in a soft pill. */
    private fun TemplateBuilder.place(s: String, cx: Float, cy: Float) =
        text("⌖ $s", cx, cy, 0.4f, 26f, FontRole.Body, ColorRole.Ink, pill = ColorRole.Paper, anim = rise)

    /** The biggest size (up to [max]) at which [s] in bold condensed capitals fits [w] slide widths. */
    private fun TemplateBuilder.fit(s: String, w: Float, max: Float) = min(max, w * W / (0.6f * s.length.coerceAtLeast(1)))

    /**
     * Poster: photos full-bleed edge to edge, two slides each; a white print over every cut, one row up,
     * the next down; the title huge across the first cut. Backdrops take the first photos, so the cover
     * photo is the story's first.
     */
    private fun TemplateBuilder.bleed(st: Story): Int {
        val s = ((count + 1) / 1.5f).roundToInt().coerceIn(2, MAX_SLIDES)
        slides = s
        val dim = Adjust(exposure = -0.08f, contrast = 0.05f)
        var x = 0
        while (x < s) {
            // A wide photo takes two slides; a tall one only one (so it isn't cropped to a sliver) when
            // there are photos to spare for the prints.
            val tall = photos.isNotEmpty() && nextAspect() < 0.95f
            val span = if (x + 1 < s && !(tall && remaining > s)) 2 else 1
            backdrop(x.toFloat(), (x + span).toFloat(), dim) ?: break
            x += span
        }
        val title = st.title.uppercase()
        // Kept clear of the low print on the second cut (it starts at x = 1.71 and sits on top).
        val big = fit(title, 1.22f, 300f)  // wide caps (M, W) run past the 0.6-em estimate
        text(title, 1f, 0.78f, 1.4f, big, FontRole.Head, ColorRole.Paper, bold = true, lineHeight = 0.9f, shadow = 14f, anim = rise)
        small(st.kicker.uppercase(), 1f, 0.78f + big * 0.62f / H, 1.2f, 22f, color = ColorRole.Paper, spacing = 0.3f).let { items[items.indexOf(it)] = it.copy(shadow = 8f) }
        // Prints over the cuts: first pass alternating rows, then the other row (not under the title).
        val cuts = (1 until s).map { it to (it % 2 == 1) } + (2 until s).map { it to (it % 2 == 0) }
        for ((k, up) in cuts) {
            if (remaining == 0) break
            val idx = i
            val t = if (up) 0.09f else 0.47f
            val rot = if (up) -2.5f else 2f
            photo(k - 0.29f, t, k + 0.29f, t + 0.38f, rot, bigPrint, anim = Anim(AnimKind.Pop, 0.2f, 0.5f))
            small(st.label(idx), k.toFloat(), if (up) t + 0.42f else t - 0.035f, 0.5f, 24f, color = ColorRole.Paper).let { items[items.indexOf(it)] = it.copy(shadow = 8f) }
        }
        val endUp = (s - 1) % 2 == 1
        text(st.close, s - 0.5f, if (endUp) 0.88f else 0.14f, 0.9f, 64f, FontRole.Hand, ColorRole.Paper, rotation = -3f, shadow = 10f, anim = rise)
        return s
    }

    /**
     * Haze: the first photo blown up and blurred behind the whole carousel, one soft field of its colours,
     * with sharp white prints stepping across it and the title in italics on the first slide.
     */
    private fun TemplateBuilder.haze(st: Story): Int {
        val step = 0.72f
        // Prints after the first are centred at 1.11, 1.83, ...; the carousel ends just past the last one.
        val lastCx = if (count <= 1) 0.5f else 1.11f + (count - 2) * step
        val s = ceil(lastCx + 0.31f + 0.12f).toInt().coerceIn(1, MAX_SLIDES)
        slides = s
        var first: PhotoItem? = null
        var k = 0
        var endCx = 0.5f
        while (remaining > 0) {
            val idx = i
            val cx = if (k == 0) 0.5f else 1.11f + (k - 1) * step
            if (cx > s - 0.3f) break
            endCx = cx
            val up = k % 2 == 1
            val (t, b) = if (k == 0) 0.2f to 0.72f else if (up) 0.12f to 0.6f else 0.3f to 0.78f
            val hw = if (k == 0) 0.36f else 0.31f
            val p = photo(cx - hw, t, cx + hw, b, if (k == 0) 0f else if (up) -2f else 2.5f, bigPrint, anim = Anim(AnimKind.Rise, 0.1f, 0.6f)) ?: break
            if (k == 0) first = p
            else small(st.label(idx), cx, if (up) b + 0.05f else t - 0.04f, 0.55f, 24f, color = ColorRole.Paper, face = FontKey.Typewriter).let { items[items.indexOf(it)] = it.copy(shadow = 6f) }
            k++
        }
        // Fewer prints than planned (a template preview, a short roll): end just past the last one.
        val used = ceil(endCx + 0.31f + 0.12f).toInt().coerceIn(1, s)
        if (used < s) slides = used
        first?.let { twin(it, 0f, 0f, used.toFloat(), 1f, Adjust(blur = 1f, exposure = -0.22f, saturation = 0.1f)) }
        text(st.title, 0.5f, 0.1f, 0.95f, 110f, FontRole.Head, ColorRole.Paper, shadow = 10f, anim = rise)
        small(st.kicker.uppercase(), 0.5f, 0.82f, 0.9f, 22f, color = ColorRole.Paper, spacing = 0.3f).let { items[items.indexOf(it)] = it.copy(shadow = 6f) }
        return used
    }

    /**
     * Board: kraft or linen running across every slide, taped prints in a loose two-row rhythm over the
     * cuts, the title huge in the story's colour across the first cut, a handwritten line to close.
     */
    private fun TemplateBuilder.board(st: Story): Int {
        val step = 0.44f
        val s = ceil(0.1f + (count - 1) * step + 0.62f).toInt().coerceIn(1, MAX_SLIDES)
        slides = s
        background = Background(colorRole = ColorRole.Background, pattern = Pattern.Kraft)
        val title = st.title.uppercase()
        val big = fit(title, 1.5f, 280f)
        text(title, 1f, 0.11f, 1.7f, big, FontRole.Head, ColorRole.Accent, bold = true, lineHeight = 0.9f, anim = rise)
        var k = 0
        while (remaining > 0) {
            val idx = i
            val x = 0.08f + k * step
            if (x > s - 0.3f) break
            val up = k % 2 == 0
            val t = if (up) 0.27f else 0.5f
            val rot = listOf(-3f, 2.5f, -1.5f, 3.5f, -2.5f)[k % 5]
            photo(x, t, x + 0.52f, t + 0.4f, rot, print, anim = Anim(AnimKind.Pop, 0.08f * (k % 4), 0.5f))
            tape(x + 0.26f, t - 0.005f, rot + if (up) 3f else -4f)
            if (k % 2 == 1) text(st.label(idx), x + 0.26f, t + 0.45f, 0.5f, 44f, FontRole.Hand, ColorRole.Ink, rotation = rot, anim = rise)
            k++
        }
        text(st.close.lowercase(), s - 0.5f, 0.9f, 0.9f, 72f, FontRole.Hand, ColorRole.Accent, rotation = -3f, anim = rise)
        return s
    }

    // ---------------------------------------------------------------------------------------------
    // Photo first: the photos are the design; structure from where they sit, with small, quiet type.

    private val mono = Adjust(filter = Filter.Mono, contrast = 0.12f)

    /** Full-bleed photos overlapping a little, each torn along its left edge; every third a print over the seam. */
    private fun TemplateBuilder.torn(st: Story): Int {
        val step = 0.8f
        val full = count - count / 3
        slides = Math.round((full - 1) * step + 1f).coerceIn(1, MAX_SLIDES)
        var x = 0f
        var k = 0
        var seams = 0
        var placed = 0
        while (remaining > 0) {
            if (k % 3 == 2 && x > 0f) {
                val up = seams % 2 == 0
                val t = if (up) 0.1f else 0.52f
                photo(x - 0.22f, t, x + 0.22f, t + 0.36f, if (up) 2.5f else -2f, print, anim = Anim(AnimKind.Pop, 0.3f, 0.5f))
                seams++
            } else {
                val tear = if (x == 0f) 0 else Tear.LEFT
                val right = if (placed == full - 1) maxOf(slides.toFloat(), x + 0.6f) else x + 1f
                photo(x, 0f, right, 1f, style = PhotoStyle(tear = tear), anim = fade)
                x += step
                placed++
            }
            k++
        }
        place(st.where, 0.5f, 0.92f)
        return slides
    }

    /** Each photo as a white-bordered print over a big, soft copy of itself, with a quiet caption. */
    private fun TemplateBuilder.soft(st: Story): Int {
        slides = count.coerceIn(1, MAX_SLIDES)
        var s = 0
        while (remaining > 0) {
            val idx = i
            val p = photo(s + 0.13f, 0.1f, s + 0.87f, 0.8f, 0f, bigPrint, anim = Anim(AnimKind.Rise, 0.1f, 0.6f)) ?: break
            twin(p, s.toFloat(), 0f, s + 1f, 1f)
            caption(if (s == 0) st.kicker else st.label(idx), s + 0.5f, 0.895f, ColorRole.Paper, 32f)
            s++
        }
        return slides
    }

    /** White space: a full-bleed opener with a small caption, then a large and a small photo per slide, numbered. */
    private fun TemplateBuilder.editorial(st: Story): Int {
        slides = (1 + ceil((count - 1) / 2f).toInt()).coerceIn(1, MAX_SLIDES)
        photo(0f, 0f, 1f, 1f, anim = fade)
        caption(st.kicker, 0.5f, 0.5f, ColorRole.Paper, 34f)
        var s = 1
        while (remaining > 0) {
            val flip = s % 2 == 0
            if (remaining == 1) {
                photo(s + 0.1f, 0.1f, s + 0.9f, 0.84f, anim = fade)
                text("No. {nn}", s + 0.25f, 0.875f, 0.3f, 26f, FontRole.Body, ColorRole.Muted, TextAlign.Start, spacing = 0.2f, day = s)
            } else if (!flip) {
                photo(s + 0.08f, 0.06f, s + 0.8f, 0.6f, anim = fade)
                photo(s + 0.46f, 0.64f, s + 0.92f, 0.94f, anim = Anim(AnimKind.Fade, 0.2f, 0.6f))
                text("No. {nn}", s + 0.23f, 0.66f, 0.3f, 26f, FontRole.Body, ColorRole.Muted, TextAlign.Start, spacing = 0.2f, day = s)
            } else {
                photo(s + 0.08f, 0.06f, s + 0.54f, 0.38f, anim = Anim(AnimKind.Fade, 0.2f, 0.6f))
                photo(s + 0.2f, 0.42f, s + 0.92f, 0.94f, anim = fade)
                text("No. {nn}", s + 0.77f, 0.36f, 0.3f, 26f, FontRole.Body, ColorRole.Muted, TextAlign.End, spacing = 0.2f, day = s)
            }
            s++
        }
        caption(st.where, (slides - 1) + 0.5f, 0.965f, ColorRole.Muted, 22f)
        return slides
    }

    /** White prints on warm grey, overlapping and crossing the cuts, with one handwritten line. */
    private fun TemplateBuilder.prints(st: Story): Int {
        slides = ceil(0.16f + (count - 1) * 0.4f + 0.5f).toInt().coerceIn(1, MAX_SLIDES)
        text(st.close.lowercase(), 0.5f, 0.1f, 0.9f, 96f, FontRole.Hand, ColorRole.Ink, rotation = -3f, anim = Anim(AnimKind.Type, 0.1f, 1f))
        var k = 0
        while (remaining > 0) {
            val x = 0.08f + k * 0.4f
            if (x > slides - 0.3f) break
            val up = k % 2 == 0
            val t = if (up) 0.22f else 0.52f
            val rot = listOf(-3f, 2f, -1.5f, 3f, -2.5f)[k % 5]
            photo(x, t, x + 0.5f, t + 0.42f, rot, print, anim = Anim(AnimKind.Pop, 0.1f * (k % 3), 0.5f))
            k++
        }
        return slides
    }

    /** A two-by-three grid per slide: four photos and two white cells holding one word each. */
    private fun TemplateBuilder.words(st: Story): Int {
        slides = ceil(count / 4f).toInt().coerceIn(1, MAX_SLIDES)
        var w = 0
        for (s in 0 until slides) {
            val wordCells = if (s % 2 == 0) setOf(1, 4) else setOf(0, 5)
            for (cell in 0 until 6) {
                val col = cell % 2; val row = cell / 2
                val l = s + col * 0.5f; val t = row / 3f
                if (cell in wordCells || remaining == 0) text(st.label(w++), l + 0.25f, t + 1 / 6f, 0.4f, 30f, FontRole.Head, ColorRole.Ink, anim = rise)
                else photo(l, t, l + 0.5f, t + 1 / 3f, anim = fade)
            }
        }
        return slides
    }

    /** Black, white and grain: alternating a full-bleed photo and a framed one with a caption. */
    private fun TemplateBuilder.monochrome(st: Story): Int {
        slides = count.coerceIn(1, MAX_SLIDES)
        var s = 0
        while (remaining > 0) {
            val idx = i
            val p = if (s % 2 == 0) photo(s.toFloat(), 0f, s + 1f, 1f, anim = fade) else photo(s + 0.12f, 0.1f, s + 0.88f, 0.8f, anim = fade)
            p?.let { items[items.indexOf(it)] = it.copy(adjust = mono) } ?: break
            if (s == 0) caption(st.kicker, 0.5f, 0.9f, ColorRole.Paper, 30f)
            else if (s % 2 == 1) caption(st.label(idx), s + 0.5f, 0.89f, ColorRole.Ink, 26f)
            s++
        }
        return slides
    }

    /** The first photo opens across two slides with a location tag; the rest full-bleed, some with a print inside. */
    private fun TemplateBuilder.pano(st: Story): Int {
        slides = (2 + ceil((count - 1).coerceAtLeast(0) / 2f).toInt()).coerceIn(1, MAX_SLIDES)
        photo(0f, 0f, 2f, 1f, anim = fade)
        place(st.where, 0.5f, 0.92f)
        caption(st.kicker, 1.5f, 0.12f, ColorRole.Paper, 30f)
        var s = 2
        while (remaining > 0) {
            photo(s.toFloat(), 0f, s + 1f, 1f, anim = fade)
            val left = s % 2 == 0
            photo(if (left) s + 0.08f else s + 0.5f, 0.56f, if (left) s + 0.5f else s + 0.92f, 0.93f, if (left) -2f else 2f, print, anim = Anim(AnimKind.Pop, 0.3f, 0.5f))
            s++
        }
        return slides
    }

    /** One print per slide, clipped, on the story's deep colour; numbered underneath. */
    private fun TemplateBuilder.clip(st: Story): Int {
        slides = count.coerceIn(1, MAX_SLIDES)
        var s = 0
        while (remaining > 0) {
            val rot = if (s % 2 == 0) -1.5f else 1.5f
            photo(s + 0.16f, 0.12f, s + 0.84f, 0.8f, rot, bigPrint, anim = Anim(AnimKind.Rise, 0.1f, 0.6f)) ?: break
            sticker("scrapbook/binder-black", s + 0.5f, 0.1f, 110f)
            if (s == 0) caption(st.kicker, 0.5f, 0.9f, ColorRole.Ink, 28f)
            else text("No. {nn}", s + 0.5f, 0.9f, 0.4f, 24f, FontRole.Body, ColorRole.Muted, spacing = 0.2f, day = s + 1)
            s++
        }
        return slides
    }
}
