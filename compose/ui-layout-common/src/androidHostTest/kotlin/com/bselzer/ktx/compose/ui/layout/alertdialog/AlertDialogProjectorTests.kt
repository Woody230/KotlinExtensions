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

    private fun dialogInteractor(onPositive: () -> Unit) = AlertDialogInteractor(
        title = "Title".textInteractor(),
        state = DialogState.OPENED,
        positiveButton = TextButtonInteractor(
            text = "Ok".textInteractor(),
            button = ButtonInteractor(onClick = onPositive)
        ),
        onDismissRequest = {}
    )
}
