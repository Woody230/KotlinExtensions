package com.bselzer.ktx.compose.ui.layout.description

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class DescriptionProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the description renders its title and subtitle. */
    @Test
    fun projection_RendersTitleAndSubtitle() {
        // Arrange
        val interactor = DescriptionInteractor(title = "Title", subtitle = "Subtitle")

        // Act
        rule.setContent {
            MaterialTheme {
                DescriptionProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Subtitle").assertExists()
    }
}
