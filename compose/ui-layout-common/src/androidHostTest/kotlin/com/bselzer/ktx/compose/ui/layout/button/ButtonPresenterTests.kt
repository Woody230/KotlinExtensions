package com.bselzer.ktx.compose.ui.layout.button

import androidx.compose.ui.graphics.RectangleShape
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ButtonPresenterTests {
    /** Verifies that explicit button type and shape values override defaults. */
    @Test
    fun merge_WithExplicitValues_OverridesValues() {
        // Arrange
        val first = ButtonPresenter()
        val second = ButtonPresenter(type = ButtonType.TEXT, shape = RectangleShape)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(ButtonType.TEXT, result.type)
        assertEquals(RectangleShape, result.shape)
    }

    /** Verifies that defaults in the other presenter keep existing values. */
    @Test
    fun merge_WithDefaults_KeepsExistingValues() {
        // Arrange
        val first = ButtonPresenter(type = ButtonType.OUTLINED, shape = RectangleShape)

        // Act
        val result = first.merge(ButtonPresenter())

        // Assert
        assertEquals(ButtonType.OUTLINED, result.type)
        assertEquals(RectangleShape, result.shape)
    }
}
