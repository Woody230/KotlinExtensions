package com.bselzer.ktx.compose.ui.layout.appbar.bottom

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.iconbutton.IconButtonPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class BottomAppBarPresenterTests {
    /** Verifies that bottom app bar presenters merge explicit values. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val first = BottomAppBarPresenter(
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Red)),
            backgroundColor = Color.Red,
            elevation = 2.dp,
            contentPadding = PaddingValues(1.dp),
            cutoutShape = RectangleShape
        )
        val second = BottomAppBarPresenter(
            icon = IconButtonPresenter(icon = IconPresenter(tint = Color.Blue)),
            contentPadding = PaddingValues(2.dp),
            cutoutShape = CircleShape,
            contentColor = Color.Yellow,
            elevation = 6.dp
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Blue, result.icon.icon.tint)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Yellow, result.contentColor)
        assertEquals(6.dp, result.elevation)
        assertEquals(2.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
        assertEquals(CircleShape, result.cutoutShape)
    }
}
