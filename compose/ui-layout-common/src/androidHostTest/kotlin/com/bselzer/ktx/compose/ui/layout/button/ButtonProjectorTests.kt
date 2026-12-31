package com.bselzer.ktx.compose.ui.layout.button

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ButtonProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that clicking the projected button invokes its callback. */
    @Test
    fun projection_ClickInvokesCallback() {
        // Arrange
        var clicks = 0
        val projector = ButtonProjector(
            interactor = ButtonInteractor(onClick = { clicks++ }),
            presenter = ButtonPresenter.Default
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection {
                    Text("Go")
                }
            }
        }
        rule.onNodeWithText("Go").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a disabled button does not invoke its callback. */
    @Test
    fun projection_DisabledButton_DoesNotInvokeCallback() {
        // Arrange
        var clicks = 0
        val projector = ButtonProjector(
            interactor = ButtonInteractor(enabled = false, onClick = { clicks++ }),
            presenter = ButtonPresenter.Default
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection {
                    Text("Go")
                }
            }
        }
        rule.onNodeWithText("Go").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(0, clicks)
    }
}
