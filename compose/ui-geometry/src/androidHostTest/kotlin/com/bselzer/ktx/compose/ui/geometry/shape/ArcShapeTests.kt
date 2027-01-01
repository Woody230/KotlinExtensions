package com.bselzer.ktx.compose.ui.geometry.shape

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class ArcShapeTests {
    /** Verifies that the shape creates a generic outline within the requested bounds. */
    @Test
    fun createOutline_CreatesGenericOutline() {
        // Arrange
        val shape = ArcShape(startAngle = 0f, endAngle = 90f)

        // Act
        val outline = shape.createOutline(Size(100f, 100f), LayoutDirection.Ltr, Density(1f))

        // Assert
        val generic = assertIs<Outline.Generic>(outline)
        assertFalse(generic.path.isEmpty)
        val bounds = generic.path.getBounds()
        assertTrue(bounds.width > 0f)
        assertTrue(bounds.height > 0f)
        assertTrue(bounds.width <= 100f)
        assertTrue(bounds.height <= 100f)
    }
}
