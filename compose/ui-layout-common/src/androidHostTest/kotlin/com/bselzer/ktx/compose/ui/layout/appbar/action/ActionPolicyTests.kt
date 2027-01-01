package com.bselzer.ktx.compose.ui.layout.appbar.action

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ActionPolicyTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the number of actions increases with screen width. */
    @Test
    @Config(qualifiers = "w800dp-h1280dp")
    fun maxActions_WithLargeScreen_ReturnsFive() {
        // Arrange
        var maxActions = 0

        // Act
        rule.setContent { maxActions = AdjustableActionPolicy().maxActions }
        rule.waitForIdle()

        // Assert
        assertEquals(5, maxActions)
    }

    /** Verifies that the number of actions decreases on a small screen. */
    @Test
    @Config(qualifiers = "w320dp-h480dp")
    fun maxActions_WithSmallScreen_ReturnsTwo() {
        // Arrange
        var maxActions = 0

        // Act
        rule.setContent { maxActions = AdjustableActionPolicy().maxActions }
        rule.waitForIdle()

        // Assert
        assertEquals(2, maxActions)
    }

    /** Verifies that the number of actions is four on a medium screen. */
    @Test
    @Config(qualifiers = "w550dp-h800dp")
    fun maxActions_WithMediumScreen_ReturnsFour() {
        // Arrange
        var maxActions = 0

        // Act
        rule.setContent { maxActions = AdjustableActionPolicy().maxActions }
        rule.waitForIdle()

        // Assert
        assertEquals(4, maxActions)
    }

    /** Verifies that the number of actions is three on a compact screen. */
    @Test
    @Config(qualifiers = "w400dp-h800dp")
    fun maxActions_WithCompactScreen_ReturnsThree() {
        // Arrange
        var maxActions = 0

        // Act
        rule.setContent { maxActions = AdjustableActionPolicy().maxActions }
        rule.waitForIdle()

        // Assert
        assertEquals(3, maxActions)
    }
}
