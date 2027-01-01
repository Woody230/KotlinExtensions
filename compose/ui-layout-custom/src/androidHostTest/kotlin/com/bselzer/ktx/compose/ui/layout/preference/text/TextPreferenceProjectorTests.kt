package com.bselzer.ktx.compose.ui.layout.preference.text

import androidx.compose.material.MaterialTheme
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
class TextPreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a text preference renders its image, title, and subtitle. */
    @Test
    fun projection_RendersImageTitleAndSubtitle() {
        // Arrange
        val interactor = TextPreferenceInteractor(
            title = "Title",
            subtitle = "Subtitle",
            painter = ColorPainter(Color.Red),
            contentDescription = "Preference icon"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TextPreferenceProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Subtitle").assertExists()
        rule.onNodeWithContentDescription("Preference icon").assertExists()
    }
}
