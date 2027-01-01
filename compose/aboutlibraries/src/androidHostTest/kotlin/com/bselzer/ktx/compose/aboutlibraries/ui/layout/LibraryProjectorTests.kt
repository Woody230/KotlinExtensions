package com.bselzer.ktx.compose.aboutlibraries.ui.layout

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mikepenz.aboutlibraries.entity.Developer
import com.mikepenz.aboutlibraries.entity.License
import com.mikepenz.aboutlibraries.entity.Library
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class LibraryProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a library card renders its details and opens the license dialog. */
    @Test
    fun projection_WithLicense_RendersDetailsAndDialog() {
        // Arrange
        val library = library(
            name = "Alpha",
            version = "1.2.3",
            developer = "Author",
            licenses = setOf(
                License(
                    name = "MIT",
                    url = "https://example.com/mit",
                    licenseContent = "License text",
                    hash = "mit"
                )
            )
        )
        val projector = LibraryProjector(LibraryInteractor(libraries = listOf(library)))

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Alpha").assertExists()
        rule.onNodeWithText("Author").assertExists()
        rule.onNodeWithText("1.2.3").assertExists()
        assertTrue(rule.onAllNodesWithText("MIT").fetchSemanticsNodes().isNotEmpty())

        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitUntil(timeoutMillis = TIMEOUT) {
            rule.onAllNodesWithText("License text").fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithText("License text").assertExists()
        rule.onNodeWithText("OK").performClick()
        rule.waitUntil(timeoutMillis = TIMEOUT) {
            rule.onAllNodesWithText("License text").fetchSemanticsNodes().isEmpty()
        }
    }

    /** Verifies that a library without a license renders its card and opens the no-license dialog. */
    @Test
    fun projection_WithoutLicense_ShowsNoLicenseMessage() {
        // Arrange
        val library = library(name = "Beta", version = null, developer = null)
        val projector = LibraryProjector(LibraryInteractor(libraries = listOf(library)))

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithText("Beta").assertExists()

        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitUntil(timeoutMillis = TIMEOUT) {
            rule.onAllNodesWithText("No license was found.").fetchSemanticsNodes().isNotEmpty()
        }

        // Assert
        rule.onNodeWithText("No license was found.").assertExists()
    }

    /** Verifies that a license with null content still opens the license dialog. */
    @Test
    fun projection_WithNullLicenseContent_OpensDialog() {
        // Arrange
        val library = library(
            name = "Gamma",
            version = "2.0",
            developer = null,
            licenses = setOf(
                License(
                    name = "Apache",
                    url = null,
                    licenseContent = null,
                    hash = "apache"
                )
            )
        )
        val projector = LibraryProjector(LibraryInteractor(libraries = listOf(library)))

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()

        rule.onAllNodes(hasClickAction())[0].performClick()
        rule.waitUntil(timeoutMillis = TIMEOUT) {
            rule.onAllNodesWithText("Apache").fetchSemanticsNodes().size > 1
        }

        // Assert
        assertTrue(rule.onAllNodesWithText("OK").fetchSemanticsNodes().isNotEmpty())
    }

    private fun library(
        name: String,
        version: String?,
        developer: String?,
        licenses: Set<License> = emptySet()
    ) = Library(
        uniqueId = "$name:$version:$developer",
        artifactVersion = version,
        name = name,
        description = "",
        website = "",
        developers = if (developer == null) emptyList() else listOf(Developer(name = developer, organisationUrl = "")),
        organization = null,
        scm = null,
        licenses = licenses,
        funding = emptySet(),
        tag = null
    )

    private companion object {
        const val TIMEOUT = 5000L
    }
}
