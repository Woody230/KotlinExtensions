package com.bselzer.ktx.compose.ui.layout.picker

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class PickerInteractorTests {
    private val icon = IconInteractor(painter = ColorPainter(Color.Black), contentDescription = null)

    /** Verifies that an integer picker exposes its selected value as its index. */
    @Test
    fun integerPicker_ExposesSelection() {
        // Arrange
        val changed = mutableListOf<Int>()
        val picker = IntegerPickerInteractor(
            selected = 3,
            range = 1..5,
            onSelectionChanged = { changed += it },
            upIcon = icon,
            downIcon = icon
        )

        // Act / Assert
        assertEquals(3, picker.selectedIndex)
        assertEquals(1..5, picker.range)
        assertEquals(3, picker.getValue(3))
        assertEquals(6, picker.getValue(6))
        assertEquals("3", picker.getLabel(3))
        picker.onSelectionChanged(4)
        assertEquals(listOf(4), changed)
    }

    /** Verifies that a value picker maps its selected value to an index. */
    @Test
    fun valuePicker_MapsSelectionToIndex() {
        // Arrange
        val changed = mutableListOf<String>()
        val picker = ValuePickerInteractor(
            selected = "b",
            values = listOf("a", "b", "c"),
            getLabel = { it.uppercase() },
            onSelectionChanged = { changed += it },
            upIcon = icon,
            downIcon = icon
        )

        // Act / Assert
        assertEquals(1, picker.selectedIndex)
        assertEquals(0..2, picker.range)
        assertEquals("a", picker.getValue(0))
        assertNull(picker.getValue(3))
        assertEquals("B", picker.getLabel("b"))
        picker.onSelectionChanged("c")
        assertEquals(listOf("c"), changed)
    }

    /** Verifies that a value picker reports a missing selection as index -1. */
    @Test
    fun valuePicker_WithUnknownSelection_ReturnsNegativeOne() {
        // Arrange
        val picker = ValuePickerInteractor(
            selected = "z",
            values = listOf("a", "b"),
            getLabel = { it },
            onSelectionChanged = {},
            upIcon = icon,
            downIcon = icon
        )

        // Act
        val index = picker.selectedIndex

        // Assert
        assertEquals(-1, index)
    }

    /** Verifies the picker presenter merge behavior. */
    @Test
    fun pickerPresenter_Merge() {
        // Arrange
        val first = PickerPresenter(animationOffset = androidx.compose.ui.unit.Dp.Hairline)
        val second = PickerPresenter(text = com.bselzer.ktx.compose.ui.layout.text.TextPresenter(maxLines = 2))

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(2, result.text.maxLines)
        assertEquals(androidx.compose.ui.unit.Dp.Hairline, result.animationOffset)
    }
}
