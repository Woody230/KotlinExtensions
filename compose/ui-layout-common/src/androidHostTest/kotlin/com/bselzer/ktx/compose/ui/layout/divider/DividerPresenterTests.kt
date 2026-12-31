package com.bselzer.ktx.compose.ui.layout.divider

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.LayoutOrientation
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class DividerPresenterTests {
    /** Verifies that divider presenters merge explicit fields. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = DividerPresenter(
            color = Color.Red,
            thickness = 2.dp,
            startIndent = 1.dp,
            orientation = LayoutOrientation.VERTICAL
        )
        val second = DividerPresenter(
            thickness = 4.dp,
            startIndent = 3.dp,
            orientation = LayoutOrientation.HORIZONTAL
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Red, result.color)
        assertEquals(4.dp, result.thickness)
        assertEquals(3.dp, result.startIndent)
        assertEquals(LayoutOrientation.HORIZONTAL, result.orientation)
    }
}
