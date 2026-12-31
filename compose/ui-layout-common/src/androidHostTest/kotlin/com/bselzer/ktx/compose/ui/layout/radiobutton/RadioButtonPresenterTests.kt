package com.bselzer.ktx.compose.ui.layout.radiobutton

import androidx.compose.material.RadioButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class RadioButtonPresenterTests {
    /** Verifies that radio button presenters merge explicit colors. */
    @Test
    fun merge_MergesExplicitColors() {
        // Arrange
        val firstColors = TestRadioButtonColors(Color.Red)
        val secondColors = TestRadioButtonColors(Color.Blue)
        val first = RadioButtonPresenter(colors = firstColors)
        val second = RadioButtonPresenter(colors = secondColors)

        // Act
        val merged = first.merge(second)
        val mergedWithDefault = first.merge(RadioButtonPresenter())

        // Assert
        assertSame(secondColors, merged.colors)
        assertSame(firstColors, mergedWithDefault.colors)
    }

    private class TestRadioButtonColors(private val color: Color) : RadioButtonColors {
        @Composable
        override fun radioColor(enabled: Boolean, selected: Boolean): State<Color> = mutableStateOf(color)
    }
}
