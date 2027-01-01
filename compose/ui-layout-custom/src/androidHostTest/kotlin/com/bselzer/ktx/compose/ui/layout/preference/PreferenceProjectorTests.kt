package com.bselzer.ktx.compose.ui.layout.preference

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class PreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the preference renders its image, description, and ending content. */
    @Test
    fun projection_RendersImageDescriptionAndEnding() {
        // Arrange
        val interactor = PreferenceInteractor(
            title = "Title",
            subtitle = "Subtitle",
            painter = ColorPainter(Color.Red),
            contentDescription = "Preference image"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                PreferenceProjector(interactor).Projection(ending = { Text("Ending") })
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Subtitle").assertExists()
        rule.onNodeWithContentDescription("Preference image").assertExists()
        rule.onNodeWithText("Ending").assertExists()
    }

    /** Verifies that the preference renders without ending content. */
    @Test
    fun projection_WithoutEnding_RendersDescriptionOnly() {
        // Arrange
        val interactor = PreferenceInteractor(
            title = "Title",
            subtitle = "Subtitle",
            painter = ColorPainter(Color.Red),
            contentDescription = "Preference image"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                PreferenceProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Subtitle").assertExists()
        rule.onNodeWithContentDescription("Preference image").assertExists()
    }
}
