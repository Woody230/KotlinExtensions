package com.bselzer.ktx.compose.ui.layout.preference.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.DialogState
import com.bselzer.ktx.compose.ui.layout.preference.PreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test

@RunWith(AndroidJUnit4::class)
class AlertDialogPreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that an alert dialog preference renders the preference and its dialog. */
    @Test
    fun projection_RendersPreferenceAndDialog() {
        // Arrange
        val interactor = AlertDialogPreferenceInteractor(
            preference = PreferenceInteractor(
                title = "Preference title",
                subtitle = "Preference subtitle",
                painter = ColorPainter(Color.Red),
                contentDescription = "Preference icon"
            ),
            dialog = AlertDialogInteractor(
                title = TextInteractor("Dialog title"),
                state = DialogState.OPENED,
                onDismissRequest = {}
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                AlertDialogPreferenceProjector(interactor).Projection {
                    Text("Dialog content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Preference title").assertExists()
        rule.onNodeWithText("Dialog title").assertExists()
        rule.onNodeWithText("Dialog content").assertExists()
    }
}
