package com.bselzer.ktx.compose.ui.layout.textbutton

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.button.ButtonInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class TextButtonProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the text button renders its text and invokes its callback. */
    @Test
    fun projection_Click_InvokesCallback() {
        // Arrange
        var clicks = 0
        val interactor = TextButtonInteractor(
            button = ButtonInteractor(onClick = { clicks++ }),
            text = TextInteractor("Action")
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TextButtonProjector(interactor, TextButtonPresenter.Default).Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithText("Action").assertExists()
        rule.onNodeWithText("Action").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }
}
