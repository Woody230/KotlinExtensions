package com.bselzer.ktx.compose.ui.layout.preference.duration

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.DialogState
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.preference.PreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.preference.alertdialog.AlertDialogPreferenceInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.time.DurationUnit

@RunWith(AndroidJUnit4::class)
class DurationPreferenceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a duration preference renders its preference and picker dialog. */
    @Test
    fun projection_RendersPreferenceAndPickerDialog() {
        // Arrange
        val interactor = DurationPreferenceInteractor(
            preference = AlertDialogPreferenceInteractor(
                preference = PreferenceInteractor(
                    title = "Duration",
                    subtitle = "5 seconds",
                    painter = ColorPainter(Color.Red),
                    contentDescription = "Duration icon"
                ),
                dialog = AlertDialogInteractor(
                    title = TextInteractor("Duration dialog"),
                    state = DialogState.OPENED,
                    onDismissRequest = {}
                )
            ),
            upIcon = IconInteractor(painter = ColorPainter(Color.Black), contentDescription = "Up"),
            downIcon = IconInteractor(painter = ColorPainter(Color.Black), contentDescription = "Down"),
            amount = 5,
            unit = DurationUnit.SECONDS,
            onValueChange = { _, _ -> }
        )

        // Act
        rule.setContent {
            MaterialTheme {
                DurationPreferenceProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Duration").assertExists()
        rule.onNodeWithText("Duration dialog").assertExists()
        assertTrue(rule.onAllNodesWithText("5").fetchSemanticsNodes().isNotEmpty())
        assertTrue(rule.onAllNodesWithText("Seconds").fetchSemanticsNodes().isNotEmpty())
    }
}

