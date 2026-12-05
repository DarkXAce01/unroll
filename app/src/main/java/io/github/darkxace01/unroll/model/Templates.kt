package io.github.darkxace01.unroll.model

import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min

/** Words the templates fill in: from the photos (dates, count) or typed by the person. */
data class TripInfo(
    val title: String = "Our trip",
    val dates: String = "",
    val place: String = "",
    val days: Int = 0,
)

enum class Category(val label: String) {
    Travel("Travel"), Scrapbook("Scrapbook"), Recap("Photo dump"), Instant("Instant"), Film("Film"), Paper("Paper collage"),
    Minimal("Clean"), Grids("Grids"), Stationery("Stationery"), Scribbles("Scribbles"), Digital("Digital"), Editorial("Editorial"),
    Bold("Bold"), Celebrations("Celebrations"), Love("Love"), Weddings("Weddings"), Portraits("Portraits"), Outdoor("Outdoor"),
    Fashion("Fashion"), Story("Stories"),
}

/**
 * A template is a recipe, not a fixed picture: given any number of photos it builds a whole carousel, so
 * it stretches from 3 photos to 40. Everything it makes is ordinary items (photos, text, shapes, routes)
 * tagged with theme roles, so afterwards every part can be moved, restyled or deleted, and switching the
 * theme recolours it all.
 */
class Template(
    val id: String,
    val name: String,
    val category: Category,
    val theme: Theme,
    val ratio: Ratio = Ratio.Portrait,
    /** How many photos to show in the gallery preview. */
    val sample: Int = 6,
    /** Extra words for search. */
    val tags: String = "",
    /** The style family (kits) and layout it was made from, for "similar templates". */
    val kit: String? = null,
    val layout: String? = null,
    /** The photo shoot its preview shows (bundled samples tagged with it), so the example looks like one real day. */
    val shoot: String? = null,
    /** Which of the shoot's photos the preview starts with (the rest keep their order), or null. */
    val lead: Int? = null,
    val build: TemplateBuilder.() -> Unit,
) {
    /** Opens on a photo across two slides, so the preview leads with its shoot's widest photo (stories keep their own order). */
    val wideFirst get() = layout == "pano"

    fun matches(q: String): Boolean {
        val hay = "$name ${category.label} $tags ${theme.name}".lowercase()
        return q.lowercase().split(' ').filter { it.isNotBlank() }.all { it in hay }
    }
}

/**
 * Coordinates in templates: x in slide widths from the canvas's left (1.5 = middle of slide 2), y as a
 * fraction of the height. That keeps every template correct at any shape.
 */
class TemplateBuilder(
    val ratio: Ratio,
    val theme: Theme,
    val photos: List<NewPhoto>,
    val info: TripInfo,
    private val newId: () -> String,
    sample: Int,
) {
    val W = ratio.slideW.toFloat()
    val H = ratio.slideH.toFloat()
    /** Photos to lay out: the real ones, or [sample] empty slots for a preview / an empty start. */
    val count: Int = if (photos.isEmpty()) sample else photos.size
    var slides = 1
        set(v) { field = v.coerceIn(1, MAX_SLIDES) }
    var background = Background(colorRole = ColorRole.Background)
    val items = mutableListOf<Item>()
    private var next = 0

    val remaining get() = count - next

    fun id() = newId()

    /** The aspect of the next photo (1.33 for an empty slot), to pick a layout that suits it. */
    fun nextAspect(): Float = photos.getOrNull(next)?.aspect ?: 1.33f

    fun fill(s: String, day: Int = 0) = s
        .replace("{title}", info.title)
        .replace("{dates}", info.dates)
        .replace("{place}", info.place.ifEmpty { info.title })
        .replace("{count}", count.toString())
        .replace("{days}", max(info.days, 1).toString())
        .replace("{day}", day.toString())
        .replace("{nn}", day.toString().padStart(2, '0'))

    /** Places the next photo (or an empty slot) in the box [l]..[r] (slide widths) × [t]..[b] (height). */
    fun photo(l: Float, t: Float, r: Float, b: Float, rotation: Float = 0f, style: PhotoStyle = PhotoStyle(), anim: Anim? = null): PhotoItem? {
        if (next >= count) return null
        // Past the last slide (the 20-slide limit): the rest of the photos don't fit.
        if (l >= slides - 0.05f) { next = count; return null }
        val frame = Frame((l + r) / 2 * W, (t + b) / 2 * H, (r - l) * W, (b - t) * H, rotation)
        val ph = photos.getOrNull(next)
        next++
        val item = if (ph == null) PhotoItem(newId(), frame, "", frame.w.toInt().coerceAtLeast(1), frame.h.toInt().coerceAtLeast(1), style = style, anim = anim)
        else PhotoItem(newId(), frame, ph.uri, ph.w, ph.h, style = style, faces = ph.faces, takenAt = ph.takenAt, lat = ph.lat, lng = ph.lng, anim = anim)
        items += item
        return item
    }

    /**
     * The next photo full-bleed from [l] to [r] (slide widths), top to bottom, as part of the background:
     * the background sheet can swap it for the plain colour or texture. Place backdrops before anything
     * that sits on them, so they stay underneath.
     */
    fun backdrop(l: Float, r: Float, adjust: Adjust = Adjust(), anim: Anim? = Anim(AnimKind.Fade, 0f, 0.7f)): PhotoItem? {
        val p = photo(l, 0f, r, 1f, anim = anim) ?: return null
        val b = p.copy(backdrop = true, adjust = adjust)
        items[items.indexOf(p)] = b
        return b
    }

    /**
     * A copy of [of] (same picture) in the box [l]..[r] × [t]..[b], drawn *under* it: for a blurred,
     * enlarged backdrop of the photo itself. Doesn't use up a photo.
     */
    fun twin(
        of: PhotoItem, l: Float, t: Float, r: Float, b: Float, adjust: Adjust = Adjust(blur = 0.85f, exposure = -0.12f), backdrop: Boolean = true,
        /** Which part of the picture it shows (a zoomed-in detail), and how it's framed. */
        crop: Crop = Crop(), style: PhotoStyle = PhotoStyle(), rotation: Float = 0f,
        /** Drawn on top of everything so far instead of under its photo (a detail on a later slide). */
        over: Boolean = false, anim: Anim? = null,
    ): PhotoItem {
        val frame = Frame((l + r) / 2 * W, (t + b) / 2 * H, (r - l) * W, (b - t) * H, rotation)
        val n = items.count { it is PhotoItem && isTwin(it.id) && twinSource(it.id) == of.id }
        val id = of.id + TWIN_MARK + if (n == 0) "" else "$n"
        val item = of.copy(id = id, frame = frame, style = style, adjust = adjust, crop = crop, anim = anim, backdrop = backdrop)
        val i = items.indexOf(of)
        if (i >= 0 && !over) items.add(i, item) else items += item
        return item
    }

    fun text(
        s: String, cx: Float, cy: Float, w: Float, size: Float,
        font: FontRole = FontRole.Body, color: ColorRole = ColorRole.Ink, align: TextAlign = TextAlign.Center,
        bold: Boolean = false, spacing: Float = 0f, pill: ColorRole? = null, rotation: Float = 0f, day: Int = 0,
        lineHeight: Float = 1.1f, anim: Anim? = null,
        /** A fixed typeface instead of the theme's [font] role (it then stays put when the theme changes). */
        face: FontKey? = null,
        /** A soft drop shadow, for words laid over a photo. */
        shadow: Float = 0f,
    ): TextItem {
        val str = fill(s, day)
        val lines = str.count { it == '\n' } + 1
        val pad = if (pill != null) size * 0.45f else size * 0.1f
        val h = size * lineHeight * lines + pad * 2
        val t = TextItem(
            newId(), Frame(cx * W, cy * H, w * W, h, rotation), str, size = size, align = align, bold = bold, letterSpacing = spacing,
            lineHeight = lineHeight, colorRole = color, fontRole = if (face == null) font else null, font = face ?: FontKey.Sans, pillRole = pill, anim = anim, shadow = shadow,
        )
        items += t
        return t
    }

    fun shape(kind: ShapeKind, cx: Float, cy: Float, w: Float, h: Float, color: ColorRole = ColorRole.Accent, rotation: Float = 0f, stroke: Float = 0f, anim: Anim? = null): ShapeItem {
        val s = ShapeItem(newId(), Frame(cx * W, cy * H, w, h, rotation), kind, stroke = stroke, colorRole = color, anim = anim)
        items += s
        return s
    }

    /** A paint chip (a box [w]×[h] canvas px) in colour [k] of [of]'s picture, lightest first: it follows when the photo is swapped. */
    fun chip(of: PhotoItem, k: Int, cx: Float, cy: Float, w: Float, h: Float, kind: ShapeKind = ShapeKind.Rect, rotation: Float = 0f, anim: Anim? = null): ShapeItem {
        val s = ShapeItem(newId(), Frame(cx * W, cy * H, w, h, rotation), kind, color = theme.muted, swatchOf = of.id, swatch = k, anim = anim)
        items += s
        return s
    }

    /** The hex code of chip [k] of [of]'s picture, as text. */
    fun hex(of: PhotoItem, k: Int, cx: Float, cy: Float, w: Float, size: Float, color: ColorRole = ColorRole.Ink, align: TextAlign = TextAlign.Center, face: FontKey = FontKey.Mono, anim: Anim? = null): TextItem {
        val t = text("#COLOUR", cx, cy, w, size, FontRole.Body, color, align, spacing = 0.04f, face = face, anim = anim)
        val c = t.copy(swatchOf = of.id, swatch = k)
        items[items.indexOf(t)] = c
        return c
    }

    /** A sticker [w] canvas px wide (height from its shape), centred at ([cx] slides, [cy] of the height). */
    fun sticker(id: String, cx: Float, cy: Float, w: Float, rotation: Float = 0f, text: String? = null, color: ColorRole? = null, anim: Anim? = null): StickerItem? {
        val def = Stickers.byId(id) ?: return null
        val s = StickerItem(newId(), Frame(cx * W, cy * H, w, w / def.aspect, rotation), id, text = text?.let { fill(it) } ?: def.text?.let { fill(it) }, colorRole = color, anim = anim)
        items += s
        return s
    }

    fun route(points: List<Pair<Float, Float>>, dash: Dash = Dash.Dashed, width: Float = 7f, color: ColorRole = ColorRole.Ink, start: Cap = Cap.Dot, end: Cap = Cap.Pin, stops: Boolean = false, vehicle: Vehicle = Vehicle.None, under: Boolean = true, anim: Anim? = Anim(AnimKind.Draw, 0f, 1.6f)): RouteItem {
        val r = RouteItem(newId(), points.map { (x, y) -> Point(x * W, y * H) }, width = width, colorRole = color, dash = dash, start = start, end = end, stops = stops, vehicle = vehicle, anim = anim)
        if (under) items.add(0, r) else items += r
        return r
    }

    /** A route weaving through every photo placed so far, under them. */
    fun routeThroughPhotos(dash: Dash = Dash.Dashed, width: Float = 7f, color: ColorRole = ColorRole.Ink, vehicle: Vehicle = Vehicle.Plane, stops: Boolean = true): RouteItem? {
        val boxes = items.filterIsInstance<PhotoItem>().map { it.frame.bounds() }
        if (boxes.isEmpty()) return null
        val pts = RouteMath.through(boxes, H)
        val r = RouteItem(newId(), pts, width = width, colorRole = color, dash = dash, stops = stops, vehicle = vehicle, start = Cap.Ring, end = Cap.Pin, anim = Anim(AnimKind.Draw, 0f, 1.6f))
        items.add(0, r)
        return r
    }

    /** Slides needed for [n] items at [perSlide] each, after [extra] fixed slides. */
    fun slidesFor(n: Int, perSlide: Float, extra: Int = 0) = (extra + ceil(n / perSlide).toInt()).coerceIn(1, MAX_SLIDES)

    fun project(id: String, name: String, templateId: String, now: Long) = Project(
        id = id, name = name, ratio = ratio, slides = slides, background = background,
        // Anything a template put past the last slide (captions of photos that didn't fit) goes.
        items = items.filter { it.frame.bounds().left < slides * W - 1f },
        created = now, updated = now, theme = theme, template = templateId,
    )
}

object Templates {

    fun build(t: Template, photos: List<NewPhoto>, info: TripInfo, id: String, name: String, now: Long, newId: () -> String, theme: Theme = t.theme, ratio: Ratio? = null): Project {
        val b = TemplateBuilder(ratio ?: t.ratio, theme, photos, info, newId, t.sample)
        t.build(b)
        return b.project(id, name, t.id, now)
    }

    fun byId(id: String?) = everything.firstOrNull { it.id == id }

    /** Every template: one per photo story, each shown with its own photos (no photo in two templates). */
    val everything: List<Template> by lazy { Stories.templates }
}
