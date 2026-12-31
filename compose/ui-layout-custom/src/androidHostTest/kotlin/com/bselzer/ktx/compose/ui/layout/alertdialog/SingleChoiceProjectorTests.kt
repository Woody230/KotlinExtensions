package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.singlechoice.SingleChoiceInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.singlechoice.SingleChoiceProjector
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SingleChoiceProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that selecting a row invokes the selection callback. */
    @Test
    fun projection_SelectingValue_InvokesCallback() {
        // Arrange
        var selected: String? = null
        val projector = SingleChoiceProjector(
            interactor = SingleChoiceInteractor(
                selected = "a",
                values = listOf("a", "b"),
                getLabel = { it },
                onSelection = { selected = it }
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("a").assertExists()
        rule.onNodeWithText("b").performClick()
        rule.waitForIdle()
        assertEquals("b", selected)
    }
}
