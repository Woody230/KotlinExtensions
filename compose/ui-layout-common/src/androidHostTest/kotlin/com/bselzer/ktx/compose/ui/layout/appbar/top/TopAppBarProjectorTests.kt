package com.bselzer.ktx.compose.ui.layout.appbar.top

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

@RunWith(AndroidJUnit4::class)
class TopAppBarProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the top app bar renders its title and actions. */
    @Test
    fun projection_RendersTitleAndActions() {
        // Arrange
        var navigationClicks = 0
        val interactor = TopAppBarInteractor(
            title = TextInteractor("Title"),
            navigation = IconButtonInteractor(
                icon = IconInteractor(painter = ColorPainter(Color.Red), contentDescription = "Navigation"),
                onClick = { navigationClicks++ }
            ),
            actions = listOf(
                IconButtonInteractor(
                    icon = IconInteractor(painter = ColorPainter(Color.Blue), contentDescription = "Action"),
                    onClick = {}
                )
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TopAppBarProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithText("Title").assertExists()
        rule.onNodeWithContentDescription("Action").assertExists()
        rule.onNodeWithContentDescription("Navigation").performClick()
        rule.waitForIdle()
        assertEquals(1, navigationClicks)
    }

    /** Verifies that actions overflow into a dropdown menu when space is limited. */
    @Test
    @Config(qualifiers = "w320dp-h480dp")
    fun projection_WithOverflowActions_DisplayDropdown() {
        // Arrange
        var actionClicks = 0
        fun action(name: String) = IconButtonInteractor(
            icon = IconInteractor(painter = ColorPainter(Color.Blue), contentDescription = name),
            onClick = { actionClicks++ }
        )
        val interactor = TopAppBarInteractor(
            title = TextInteractor("Title"),
            actions = listOf(action("First"), action("Second"), action("Third")),
            dropdown = IconInteractor(
                painter = ColorPainter(Color.Green),
                contentDescription = "More"
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TopAppBarProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("First").assertExists()
        assertFalse(
            rule.onAllNodesWithContentDescription("Second").fetchSemanticsNodes().isNotEmpty()
        )
        rule.onNodeWithContentDescription("More").performClick()
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Second").assertExists()
        rule.onNodeWithContentDescription("Third").assertExists()
        rule.onNodeWithContentDescription("Third").performClick()
        rule.waitForIdle()
        assertEquals(1, actionClicks)
    }

    /** Verifies that a dropdown icon is not shown when all actions fit on the bar. */
    @Test
    @Config(qualifiers = "w320dp-h480dp")
    fun projection_WithDropdownButNoOverflow_HidesDropdown() {
        // Arrange
        fun action(name: String) = IconButtonInteractor(
            icon = IconInteractor(painter = ColorPainter(Color.Blue), contentDescription = name),
            onClick = {}
        )
        val interactor = TopAppBarInteractor(
            title = TextInteractor("Title"),
            actions = listOf(action("First"), action("Second")),
            dropdown = IconInteractor(
                painter = ColorPainter(Color.Green),
                contentDescription = "More"
            )
        )

        // Act
        rule.setContent {
            MaterialTheme {
                TopAppBarProjector(interactor).Projection()
            }
        }
        rule.waitForIdle()

        // Assert
        rule.onNodeWithContentDescription("First").assertExists()
        rule.onNodeWithContentDescription("Second").assertExists()
        assertFalse(
            rule.onAllNodesWithContentDescription("More").fetchSemanticsNodes().isNotEmpty()
        )
    }
}

