package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.button.ButtonInteractor
import com.bselzer.ktx.compose.ui.layout.text.textInteractor
import com.bselzer.ktx.compose.ui.layout.textbutton.TextButtonInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class AlertDialogProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the unconstrained dialog renders its title, content, and buttons. */
    @Test
    fun projection_Unconstrained_RendersDialog() {
        // Arrange
        var clicks = 0
        val interactor = dialogInteractor { clicks++ }

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Content").assertExists()
        rule.onNodeWithText("Ok").performClick()
        rule.waitForIdle()
        assertEquals(1, clicks)
    }

    /** Verifies that the constrained dialog renders its content. */
    @Test
    fun projection_Constrained_RendersDialog() {
        // Arrange
        val interactor = dialogInteractor {}

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection(constrained = true) {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onAllNodesWithText("Content").fetchSemanticsNodes().isNotEmpty()
    }

    /** Verifies that a closed dialog renders no content. */
    @Test
    fun projection_Closed_RendersNothing() {
        // Arrange
        val interactor = AlertDialogInteractor(
            title = "Title".textInteractor(),
            state = DialogState.CLOSED,
            onDismissRequest = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection {
                    Text("Closed content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(
            0,
            rule.onAllNodesWithText("Closed content").fetchSemanticsNodes().size
        )
        assertEquals(
            0,
            rule.onAllNodesWithText("Title").fetchSemanticsNodes().size
        )
    }

    /** Verifies that an unconstrained dialog renders all buttons. */
    @Test
    fun projection_UnconstrainedWithAllButtons_RendersButtons() {
        // Arrange
        var neutralClicks = 0
        val interactor = AlertDialogInteractor(
            negativeButton = button("Negative"),
            neutralButton = button("Neutral") { neutralClicks++ },
            positiveButton = button("Positive"),
            onDismissRequest = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Negative").assertExists()
        rule.onNodeWithText("Neutral").assertExists()
        rule.onNodeWithText("Positive").assertExists()
        rule.onNodeWithText("Content").assertExists()
        rule.onNodeWithText("Neutral").performClick()
        rule.waitForIdle()
        assertEquals(1, neutralClicks)
    }

    /** Verifies that a constrained dialog renders a title and all buttons. */
    @Test
    fun projection_ConstrainedWithTitleAndAllButtons_RendersDialog() {
        // Arrange
        val interactor = AlertDialogInteractor(
            negativeButton = button("Negative"),
            neutralButton = button("Neutral"),
            positiveButton = button("Positive"),
            title = "Title".textInteractor(),
            onDismissRequest = {}
        )

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection(constrained = true) {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithText("Negative").assertExists()
        rule.onNodeWithText("Neutral").assertExists()
        rule.onNodeWithText("Positive").assertExists()
        rule.onNodeWithText("Content").assertExists()
    }

    /** Verifies that a constrained dialog without title or buttons renders its content. */
    @Test
    fun projection_ConstrainedWithoutTitleOrButtons_RendersContent() {
        // Arrange
        val interactor = AlertDialogInteractor(onDismissRequest = {})

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogProjector(interactor).Projection(constrained = true) {
                    Text("Content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Content").assertExists()
    }

    private fun dialogInteractor(onPositive: () -> Unit) = AlertDialogInteractor(
        title = "Title".textInteractor(),
        state = DialogState.OPENED,
        positiveButton = TextButtonInteractor(
            text = "Ok".textInteractor(),
            button = ButtonInteractor(onClick = onPositive)
        ),
        onDismissRequest = {}
    )

    private fun button(text: String, onClick: () -> Unit = {}) = TextButtonInteractor(
        text = text.textInteractor(),
        button = ButtonInteractor(onClick = onClick)
    )
}
