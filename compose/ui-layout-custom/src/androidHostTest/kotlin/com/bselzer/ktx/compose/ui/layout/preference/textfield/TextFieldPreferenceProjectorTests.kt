package com.bselzer.ktx.compose.ui.layout.preference.textfield

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.DialogState
import com.bselzer.ktx.compose.ui.layout.preference.PreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.preference.alertdialog.AlertDialogPreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import com.bselzer.ktx.compose.ui.layout.textfield.TextFieldInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class TextFieldPreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a text field preference renders its preference and input dialog. */
    @Test
    fun projection_RendersPreferenceAndInputDialog() {
        // Arrange
        val interactor = TextFieldPreferenceInteractor(
            preference = AlertDialogPreferenceInteractor(
                preference = PreferenceInteractor(
                    title = "Input",
                    subtitle = "Input subtitle",
                    painter = ColorPainter(Color.Red),
                    contentDescription = "Input icon"
                ),
                dialog = AlertDialogInteractor(
                    title = TextInteractor("Input dialog"),
                    state = DialogState.OPENED,
                    onDismissRequest = {}
                )
            ),
            inputDescription = TextInteractor("Enter value"),
            input = TextFieldInteractor(
                value = "Value",
                onValueChange = {}
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TextFieldPreferenceProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Input").assertExists()
        rule.onNodeWithText("Input dialog").assertExists()
        rule.onNodeWithText("Enter value").assertExists()
        rule.onNodeWithText("Value").assertExists()
    }
}
