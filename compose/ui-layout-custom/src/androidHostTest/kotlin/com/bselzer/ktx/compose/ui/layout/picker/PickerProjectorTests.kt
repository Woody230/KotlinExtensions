package com.bselzer.ktx.compose.ui.layout.picker

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeUp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.modifier.interactable.InteractableModifier
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class PickerProjectorTests {
    @get:Rule
    val rule = createComposeRule()

    private val upIcon = IconInteractor(painter = ColorPainter(Color.Black), contentDescription = "Up")
    private val downIcon = IconInteractor(painter = ColorPainter(Color.Black), contentDescription = "Down")

    /** Verifies that clicking the directional buttons invokes selection callbacks. */
    @Test
    fun projection_ClickingUpAndDown_ChangesSelection() {
        // Arrange
        val changed = mutableListOf<Int>()
        val interactor = IntegerPickerInteractor(
            selected = 2,
            range = 1..3,
            onSelectionChanged = { changed += it },
            upIcon = upIcon,
            downIcon = downIcon
        )
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Up").performClick()
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Down").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(listOf(3, 1), changed)
    }

    /** Verifies that selecting below the minimum value is ignored. */
    @Test
    fun projection_AtMinimum_DownIsIgnored() {
        // Arrange
        val changed = mutableListOf<String>()
        val interactor = ValuePickerInteractor(
            selected = "a",
            values = listOf("a", "b"),
            getLabel = { it },
            onSelectionChanged = { changed += it },
            upIcon = upIcon,
            downIcon = downIcon
        )
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Down").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(emptyList(), changed)
    }

    /** Verifies that selecting above the maximum value is ignored. */
    @Test
    fun projection_AtMaximum_UpIsIgnored() {
        // Arrange
        val changed = mutableListOf<String>()
        val interactor = ValuePickerInteractor(
            selected = "c",
            values = listOf("a", "b", "c"),
            getLabel = { it },
            onSelectionChanged = { changed += it },
            upIcon = upIcon,
            downIcon = downIcon
        )
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Up").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(emptyList(), changed)
    }

    /** Verifies that selecting within bounds invokes the selection callback. */
    @Test
    fun projection_WithinBounds_SelectsAdjacentValue() {
        // Arrange
        val changed = mutableListOf<String>()
        val interactor = ValuePickerInteractor(
            selected = "b",
            values = listOf("a", "b", "c"),
            getLabel = { it },
            onSelectionChanged = { changed += it },
            upIcon = upIcon,
            downIcon = downIcon
        )
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Down").performClick()
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Up").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(listOf("a", "c"), changed)
    }

    /** Verifies that a picker without a range allows directional selection. */
    @Test
    fun projection_WithoutRange_AllowsSelection() {
        // Arrange
        val changed = mutableListOf<Int>()
        val interactor = object : PickerInteractor<Int>(InteractableModifier) {
            override val selectedIndex: Int = 0
            override val range: IntRange? = null
            override val getValue: (Int) -> Int? = { it }
            override val getLabel: (Int) -> String = { it.toString() }
            override val onSelectionChanged: (Int) -> Unit = { changed += it }
            override val upIcon: IconInteractor = this@PickerProjectorTests.upIcon
            override val downIcon: IconInteractor = this@PickerProjectorTests.downIcon
        }
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection()
            }
        }
        rule.waitForIdle()
        rule.onNodeWithContentDescription("Up").performClick()
        rule.waitForIdle()

        // Assert
        assertEquals(listOf(1), changed)
    }

    /** Verifies that dragging the picker invokes the selection callback. */
    @Test
    fun projection_Dragging_InvokesCallback() {
        // Arrange
        val changed = mutableListOf<Int>()
        val interactor = IntegerPickerInteractor(
            selected = 2,
            range = 1..5,
            onSelectionChanged = { changed += it },
            upIcon = upIcon,
            downIcon = downIcon
        )
        val projector = PickerProjector(interactor)

        // Act
        rule.setContent {
            MaterialTheme {
                projector.Projection(Modifier.testTag(TAG))
            }
        }
        rule.waitForIdle()
        rule.onNodeWithTag(TAG).performTouchInput { swipeUp() }
        rule.waitForIdle()

        // Assert
        assertTrue(changed.isNotEmpty())
    }

    private companion object {
        const val TAG = "picker"
    }
}
