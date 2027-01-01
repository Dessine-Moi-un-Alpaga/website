package com.dessinemoiunalpaga.website.application

import com.dessinemoiunalpaga.website.domain.Animal

/**
 * The model for every page on the website.
 */
class PageModel(
    animals: List<Animal>,
    val description: String = "",
    /**
     * The page contents, organized as sections.
     */
    val sections: List<SectionModel>,
    val title: String,
) {
    /**
     * Can be used on each page to navigate the contents of the website.
     */
    val navigationModel = NavigationModel(animals)

    constructor(
        animals: List<Animal>,
        description: String = "",
        section: SectionModel,
        title: String,
    ) : this(animals, description, listOf(section), title)

    /**
     * Whether this page includes a gallery of photographs.
     */
    fun hasPhotoGallery() = sections.any { it.isPhotoGallery }
}
