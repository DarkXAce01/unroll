package io.github.darkxace01.unroll

import io.github.darkxace01.unroll.model.Category
import io.github.darkxace01.unroll.model.Template
import io.github.darkxace01.unroll.model.Themes

/**
 * A fixed catalogue for the search tests: the names, categories and tags of the 321 templates the
 * gallery had in 0.7.0. Search is tested against it, so its tuning doesn't swing with whatever the
 * gallery holds this week.
 */
object SearchFixture {
    val templates: List<Template> by lazy {
        SearchFixture::class.java.getResourceAsStream("/search-fixture.tsv")!!.bufferedReader().readLines().filter { it.isNotBlank() }.map { line ->
            val f = line.split('\t')
            Template(
                id = f[0], name = f[1], category = Category.valueOf(f[2]), theme = Themes.Paper.copy(name = f[4]), tags = f[3],
                kit = f[5].ifEmpty { null }, layout = f[6].ifEmpty { null }, shoot = f.getOrNull(7)?.ifEmpty { null },
            ) {}
        }
    }
}
