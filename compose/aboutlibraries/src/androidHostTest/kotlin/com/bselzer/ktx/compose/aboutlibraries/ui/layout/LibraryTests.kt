package com.bselzer.ktx.compose.aboutlibraries.ui.layout

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import com.mikepenz.aboutlibraries.entity.Library
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class LibraryTests {
    /** Verifies that the interactor exposes its libraries. */
    @Test
    fun interactor_ExposesLibraries() {
        // Arrange
        val libraries = listOf(library("Foo"), library("Bar"))

        // Act
        val interactor = LibraryInteractor(libraries = libraries)

        // Assert
        assertEquals(libraries, interactor.libraries)
    }

    /** Verifies that presenters merge nested text presenters. */
    @Test
    fun presenter_Merge() {
        // Arrange
        val first = LibraryPresenter.Default
        val second = LibraryPresenter(
            dialogBody = TextPresenter(maxLines = 2),
            title = TextPresenter(maxLines = 1),
            subtitle = TextPresenter(maxLines = 3)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(2, result.dialogBody.maxLines)
        assertEquals(1, result.title.maxLines)
        assertEquals(3, result.subtitle.maxLines)
    }

    private fun library(name: String) = Library(
        uniqueId = name,
        artifactVersion = "1.0",
        name = name,
        description = "",
        website = "",
        developers = emptyList(),
        organization = null,
        scm = null,
        licenses = emptySet(),
        funding = emptySet(),
        tag = null
    )
}
