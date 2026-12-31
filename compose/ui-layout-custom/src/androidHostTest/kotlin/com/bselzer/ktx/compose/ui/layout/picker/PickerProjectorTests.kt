package com.bselzer.ktx.compose.ui.layout.picker

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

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
}
