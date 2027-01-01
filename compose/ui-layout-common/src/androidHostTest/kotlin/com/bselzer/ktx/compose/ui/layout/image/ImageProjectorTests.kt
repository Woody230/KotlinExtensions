package com.bselzer.ktx.compose.ui.layout.image

import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class ImageProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the image renders with its content description. */
    @Test
    fun projection_RendersImage() {
        // Arrange
        val interactor = ImageInteractor(
            painter = ColorPainter(Color.Red),
            contentDescription = "Image"
        )

        // Act
        rule.setContent {
            MaterialTheme {
                ImageProjector(interactor).Projection(Modifier.size(48.dp))
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("Image").assertExists()
    }
}
