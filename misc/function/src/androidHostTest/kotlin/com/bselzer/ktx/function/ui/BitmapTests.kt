package com.bselzer.ktx.function.ui

import android.graphics.Bitmap
import android.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotSame

@RunWith(AndroidJUnit4::class)
class BitmapTests {
    /** Verifies that changing the color returns a copy with the same dimensions. */
    @Test
    fun changeColor_ReturnsCopyWithSameDimensions() {
        // Arrange
        val bitmap = Bitmap.createBitmap(2, 3, Bitmap.Config.ARGB_8888)

        // Act
        val result = bitmap.changeColor(Color.RED)

        // Assert
        assertEquals(2, result.width)
        assertEquals(3, result.height)
        assertNotSame(bitmap, result)
    }

    /** Verifies that overlaying a bitmap returns a bitmap with the same dimensions. */
    @Test
    fun overlay_ReturnsBitmapWithSameDimensions() {
        // Arrange
        val background = Bitmap.createBitmap(2, 3, Bitmap.Config.ARGB_8888)
        val foreground = Bitmap.createBitmap(2, 3, Bitmap.Config.ARGB_8888)

        // Act
        val result = background.overlay(foreground)

        // Assert
        assertEquals(2, result.width)
        assertEquals(3, result.height)
        assertNotSame(background, result)
    }
}
