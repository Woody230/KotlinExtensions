package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.isSelectable
import androidx.compose.ui.test.isSelected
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
import kotlin.test.assertTrue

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

    /** Verifies that the selected choice is marked as selected. */
    @Test
    fun projection_SelectedValue_MarksRadioButtonSelected() {
        // Arrange
        val projector = SingleChoiceProjector(
            interactor = SingleChoiceInteractor(
                selected = "a",
                values = listOf("a", "b"),
                getLabel = { it },
                onSelection = {}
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
        rule.onNode(isSelected()).assertIsSelected()
        assertEquals(1, rule.onAllNodes(isSelected()).fetchSemanticsNodes().size)
    }

    /** Verifies that clicking a radio button invokes the selection callback. */
    @Test
    fun projection_ClickingRadioButton_InvokesCallback() {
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
        rule.onAllNodes(isSelectable())[1].performClick()
        rule.waitForIdle()

        // Assert
        assertEquals("b", selected)
    }

    /** Verifies that a single choice with no values renders without selectable rows. */
    @Test
    fun projection_WithNoValues_RendersNothing() {
        // Arrange
        val projector = SingleChoiceProjector(
            interactor = SingleChoiceInteractor(
                selected = null,
                values = emptyList(),
                getLabel = { it },
                onSelection = {}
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
        assertTrue(rule.onAllNodes(hasClickAction()).fetchSemanticsNodes().isEmpty())
        assertTrue(rule.onAllNodes(isSelectable()).fetchSemanticsNodes().isEmpty())
    }
}
