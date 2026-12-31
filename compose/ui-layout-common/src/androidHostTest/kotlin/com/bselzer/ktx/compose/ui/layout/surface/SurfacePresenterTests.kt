package com.bselzer.ktx.compose.ui.layout.surface

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SurfacePresenterTests {
    /** Verifies that surface presenters merge explicit values while keeping existing ones. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = SurfacePresenter(
            shape = RectangleShape,
            color = Color.Red,
            contentColor = Color.Blue,
            border = BorderStroke(1.dp, Color.Black),
            elevation = 2.dp
        )
        val second = SurfacePresenter(
            shape = CircleShape,
            contentColor = Color.Yellow,
            border = BorderStroke(2.dp, Color.Magenta),
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.color)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(BorderStroke(2.dp, Color.Magenta), result.border)
        assertEquals(6.dp, result.elevation)
    }
}
