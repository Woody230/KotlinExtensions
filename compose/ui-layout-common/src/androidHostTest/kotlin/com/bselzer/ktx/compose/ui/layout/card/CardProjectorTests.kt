package com.bselzer.ktx.compose.ui.layout.card

import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class CardProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a plain card renders its content. */
    @Test
    fun projection_WithoutOnClick_RendersContent() {
        // Act
        rule.setContent {
            MaterialTheme {
                CardProjector(CardInteractor.Default).Projection {
                    Text("Card content")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Card content").assertExists()
    }

    /** Verifies that a clickable card invokes its callback. */
    @Test
    fun projection_WithOnClick_InvokesCallback() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                CardProjector(
                    CardInteractor(onClick = { clicks++ })
                ).Projection {
                    Text("Clickable card")
                }
            }
        }
        rule.waitForIdle()
        rule.onNode(hasClickAction()).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }
}
