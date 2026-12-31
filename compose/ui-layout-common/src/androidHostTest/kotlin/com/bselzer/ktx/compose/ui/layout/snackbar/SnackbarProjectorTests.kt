package com.bselzer.ktx.compose.ui.layout.snackbar

import androidx.compose.material.MaterialTheme
import androidx.compose.material.SnackbarData
import androidx.compose.material.SnackbarDuration
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SnackbarProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the snackbar renders its message and invokes the action callback. */
    @Test
    fun projection_WithAction_RendersMessageAndPerformsAction() {
        // Arrange
        val data = FakeSnackbarData(message = "Message", actionLabel = "Action")
        val presenter = SnackbarPresenter(
            actionOnNewLine = TriState.TRUE,
            backgroundColor = Color.Red,
            contentColor = Color.White,
            actionColor = Color.Yellow,
            elevation = 4.dp
        )

        // Act
        rule.setContent {
            MaterialTheme {
                SnackbarProjector(
                    interactor = SnackbarInteractor(data = data),
                    presenter = presenter
                ).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithText("Message").assertExists()
        rule.onNodeWithText("Action").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, data.performActionCalls)
    }

    /** Verifies that the snackbar renders without an action. */
    @Test
    fun projection_WithoutAction_RendersMessage() {
        // Arrange
        val data = FakeSnackbarData(message = "Message", actionLabel = null)

        // Act
        rule.setContent {
            MaterialTheme {
                SnackbarProjector(SnackbarInteractor(data = data)).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Message").assertExists()
    }

    private class FakeSnackbarData(
        override val message: String,
        override val actionLabel: String?,
    ) : SnackbarData {
        override val duration: SnackbarDuration = SnackbarDuration.Indefinite
        var performActionCalls: Int = 0
            private set
        var dismissCalls: Int = 0
            private set

        override fun performAction() {
            performActionCalls++
        }

        override fun dismiss() {
            dismissCalls++
        }
    }
}
