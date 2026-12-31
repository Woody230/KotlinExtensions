package com.bselzer.ktx.compose.ui.layout.icon

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class IconProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the icon renders with its content description. */
    @Test
    fun projection_RendersIcon() {
        // Arrange
        val interactor = IconInteractor(
            painter = ColorPainter(Color.Red),
            contentDescription = "Icon"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                IconProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Icon").assertExists()
    }
}
