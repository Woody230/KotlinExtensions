package com.bselzer.ktx.compose.ui.layout.image.background

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.image.ImagePresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class BackgroundImageTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the background image renders its content. */
    @Test
    fun projection_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                BackgroundImage(
                    painter = ColorPainter(Color.Red),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Content").assertExists()
    }

    /** Verifies the background image defaults. */
    @Test
    fun defaults_UseCenterCropAndNoDescription() {
        // Arrange
        val interactor = backgroundImageInteractor(ColorPainter(Color.Red))
        var presenter: ImagePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                presenter = backgroundImagePresenter()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(presenter)
        assertEquals(Alignment.Center, result.alignment)
        assertEquals(ContentScale.Crop, result.contentScale)
        assertNull(interactor.contentDescription)
    }
}
