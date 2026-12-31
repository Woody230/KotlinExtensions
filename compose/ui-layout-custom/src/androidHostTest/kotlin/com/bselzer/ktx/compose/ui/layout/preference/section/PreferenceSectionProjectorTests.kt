package com.bselzer.ktx.compose.ui.layout.preference.section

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
class PreferenceSectionProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a preference section renders its header and content. */
    @Test
    fun projection_RendersHeaderAndContent() {
        // Arrange
        val interactor = PreferenceSectionInteractor(
            title = "Section title",
            painter = ColorPainter(Color.Red),
            contentDescription = "Section icon"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                PreferenceSectionProjector(interactor).Projection {
                    Text("Section content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Section title").assertExists()
        rule.onNodeWithContentDescription("Section icon").assertExists()
        rule.onNodeWithText("Section content").assertExists()
    }
}
