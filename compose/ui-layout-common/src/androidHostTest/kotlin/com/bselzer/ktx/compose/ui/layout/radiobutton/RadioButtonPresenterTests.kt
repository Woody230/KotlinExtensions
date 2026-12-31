package com.bselzer.ktx.compose.ui.layout.radiobutton

import androidx.compose.material.MaterialTheme
import androidx.compose.material.RadioButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.ComposeMerger
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertNotSame
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class RadioButtonPresenterTests {
    @get:Rule
    val rule = createComposeRule()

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

    /** Verifies that the localized radio button uses default colors. */
    @Test
    fun localized_UsesDefaultColors() {
        // Arrange
        var localized: RadioButtonPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = RadioButtonPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotSame(
            ComposeMerger.radioButtonColors.default,
            assertNotNull(localized).colors
        )
    }

    /** Verifies that explicit radio button colors are preserved by localization. */
    @Test
    fun localized_WithExplicitColors_PreservesColors() {
        // Arrange
        var localized: RadioButtonPresenter? = null
        val colors = TestRadioButtonColors(Color.Red)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = RadioButtonPresenter(colors = colors).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertSame(colors, assertNotNull(localized).colors)
    }

    private class TestRadioButtonColors(private val color: Color) : RadioButtonColors {
        @Composable
        override fun radioColor(enabled: Boolean, selected: Boolean): State<Color> = mutableStateOf(color)
    }
}
