package com.bselzer.ktx.compose.ui.layout.tristatecheckbox

import androidx.compose.material.CheckboxColors
import androidx.compose.material.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.state.ToggleableState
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
class TriStateCheckboxPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized tri-state checkbox uses default colors. */
    @Test
    fun localized_UsesDefaultColors() {
        // Arrange
        var localized: TriStateCheckboxPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TriStateCheckboxPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotSame(
            ComposeMerger.checkboxColors.default,
            assertNotNull(localized).colors
        )
    }

    /** Verifies that explicit tri-state checkbox colors are preserved by localization. */
    @Test
    fun localized_WithExplicitColors_PreservesColors() {
        // Arrange
        var localized: TriStateCheckboxPresenter? = null
        val colors = TestCheckboxColors(Color.Red)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TriStateCheckboxPresenter(colors = colors).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertSame(colors, assertNotNull(localized).colors)
    }

    private class TestCheckboxColors(private val color: Color) : CheckboxColors {
        @Composable
        override fun borderColor(enabled: Boolean, state: ToggleableState): State<Color> = mutableStateOf(color)

        @Composable
        override fun boxColor(enabled: Boolean, state: ToggleableState): State<Color> = mutableStateOf(color)

        @Composable
        override fun checkmarkColor(state: ToggleableState): State<Color> = mutableStateOf(color)
    }
}
