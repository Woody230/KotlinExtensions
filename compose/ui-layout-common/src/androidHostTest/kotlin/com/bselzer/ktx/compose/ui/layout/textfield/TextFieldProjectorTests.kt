package com.bselzer.ktx.compose.ui.layout.textfield

import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextReplacement
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class TextFieldProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the text field renders its value, label, icons, and forwards input changes. */
    @Test
    fun projection_RendersFieldsAndForwardsInput() {
        // Arrange
        val value = mutableStateOf("Hello")

        // Act
        rule.setContent {
            MaterialTheme {
                TextFieldProjector(
                    TextFieldInteractor(
                        label = TextInteractor("Label"),
                        leadingIcon = IconInteractor(
                            painter = ColorPainter(Color.Red),
                            contentDescription = "Leading"
                        ),
                        trailingIcon = IconInteractor(
                            painter = ColorPainter(Color.Blue),
                            contentDescription = "Trailing"
                        ),
                        value = value.value,
                        onValueChange = { value.value = it }
                    )
                ).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Hello").assertExists()
        rule.onNodeWithText("Label").assertExists()
        rule.onNodeWithContentDescription("Leading").assertExists()
        rule.onNodeWithContentDescription("Trailing").assertExists()

        rule.onNode(hasSetTextAction()).performTextReplacement("Hello World")
        rule.waitForIdle()
        assertEquals("Hello World", value.value)
    }
}
