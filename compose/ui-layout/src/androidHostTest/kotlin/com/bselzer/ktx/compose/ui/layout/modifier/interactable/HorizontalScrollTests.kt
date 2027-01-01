package com.bselzer.ktx.compose.ui.layout.modifier.interactable

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class HorizontalScrollTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the horizontal scroll modifier renders its content. */
    @Test
    fun modifier_RendersScrollableContent() {
        // Arrange
        val scroll = HorizontalScroll(state = ScrollState(0))

        // Act
        rule.setContent {
            MaterialTheme {
                Box(
                    Modifier
                        .size(width = 100.dp, height = 50.dp)
                        .then(scroll.modifier)
                        .testTag(TAG)
                ) {
                    Row(Modifier.width(200.dp)) {
                        Text("Horizontal content")
                    }
                }
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithTag(TAG).assertExists()
        rule.onNodeWithText("Horizontal content").assertExists()
    }

    /** Verifies the horizontal scroll defaults and copy behavior. */
    @Test
    fun properties_ExposeDefaults() {
        // Arrange
        val state = ScrollState(0)
        val scroll = HorizontalScroll(state = state)

        // Act
        val (scrollState, enabled, flingBehavior, reverseScrolling) = scroll
        val copy = scroll.copy(enabled = false, reverseScrolling = true)

        // Assert
        assertEquals(state, scrollState)
        assertTrue(enabled)
        assertNull(flingBehavior)
        assertFalse(reverseScrolling)
        assertEquals(state, copy.state)
        assertFalse(copy.enabled)
        assertTrue(copy.reverseScrolling)
        assertEquals(scroll, HorizontalScroll(state = state))
    }

    private companion object {
        const val TAG = "horizontalScroll"
    }
}
