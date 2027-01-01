package com.bselzer.ktx.compose.ui.layout.text

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class TextProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the projector renders its interactor text. */
    @Test
    fun projection_RendersText() {
        // Arrange
        val projector = TextProjector(
            interactor = TextInteractor(text = "Hello"),
            presenter = TextPresenter(maxLines = 1)
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Hello").assertExists()
    }
}
