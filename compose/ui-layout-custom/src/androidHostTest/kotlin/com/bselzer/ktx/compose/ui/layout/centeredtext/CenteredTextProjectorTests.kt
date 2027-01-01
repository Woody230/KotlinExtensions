package com.bselzer.ktx.compose.ui.layout.centeredtext

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class CenteredTextProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the centered text renders its start and end text. */
    @Test
    fun projection_RendersStartAndEndText() {
        // Arrange
        val interactor = CenteredTextInteractor(
            start = TextInteractor("Start"),
            end = TextInteractor("End")
        )

        // Act
        rule.setContent {
            MaterialTheme {
                CenteredTextProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Start").assertExists()
        rule.onNodeWithText("End").assertExists()
    }
}
