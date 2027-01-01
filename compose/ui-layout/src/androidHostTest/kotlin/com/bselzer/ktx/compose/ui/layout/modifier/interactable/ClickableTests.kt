package com.bselzer.ktx.compose.ui.layout.modifier.interactable

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.test.click
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ClickableTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that a clickable modifier with defaults invokes its click callback. */
    @Test
    fun modifier_WithDefaults_InvokesClick() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                val clickable = Clickable(onClick = { clicks++ })
                Box(
                    Modifier
                        .size(48.dp)
                        .then(clickable.modifier)
                        .testTag(TAG)
                )
            }
        }
        rule.waitForIdle()
        rule.onNodeWithTag(TAG).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
    }

    /** Verifies that a clickable modifier with explicit options forwards them. */
    @Test
    fun modifier_WithExplicitOptions_InvokesClick() {
        // Arrange
        var clicks = 0
        var longClicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                val interactionSource = remember { MutableInteractionSource() }
                val clickable = Clickable(
                    enabled = true,
                    onClickLabel = "Click",
                    onLongClickLabel = "Long click",
                    role = Role.Button,
                    indication = LocalIndication.current,
                    interactionSource = interactionSource,
                    onLongClick = { longClicks++ },
                    onClick = { clicks++ }
                )
                Box(
                    Modifier
                        .size(48.dp)
                        .then(clickable.modifier)
                        .testTag(TAG)
                )
            }
        }
        rule.waitForIdle()
        rule.onNodeWithTag(TAG).performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(1, clicks)
        assertEquals(0, longClicks)
    }

    /** Verifies that a disabled clickable modifier does not invoke its callback. */
    @Test
    fun modifier_Disabled_DoesNotInvokeClick() {
        // Arrange
        var clicks = 0

        // Act
        rule.setContent {
            MaterialTheme {
                val clickable = Clickable(
                    enabled = false,
                    onClick = { clicks++ }
                )
                Box(
                    Modifier
                        .size(48.dp)
                        .then(clickable.modifier)
                        .testTag(TAG)
                )
            }
        }
        rule.waitForIdle()
        rule.onNodeWithTag(TAG).performTouchInput { click() }
        rule.waitForIdle()

        // Assert
        assertEquals(0, clicks)
    }

    private companion object {
        const val TAG = "clickable"
    }
}
