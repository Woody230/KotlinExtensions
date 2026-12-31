package com.bselzer.ktx.compose.ui.layout.snackbar

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SnackbarPresenterTests {
    /** Verifies that snackbar presenters merge explicit fields while keeping existing values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = SnackbarPresenter(
            actionOnNewLine = TriState.TRUE,
            shape = RectangleShape,
            backgroundColor = Color.Red,
            contentColor = Color.Blue,
            actionColor = Color.Green,
            elevation = 2.dp
        )
        val second = SnackbarPresenter(
            shape = CircleShape,
            contentColor = Color.Yellow,
            actionColor = Color.Cyan,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(TriState.TRUE, result.actionOnNewLine)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(Color.Cyan, result.actionColor)
        assertEquals(6.dp, result.elevation)
    }
}
