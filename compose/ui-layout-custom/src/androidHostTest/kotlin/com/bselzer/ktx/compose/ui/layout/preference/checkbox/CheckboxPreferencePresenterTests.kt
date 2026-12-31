package com.bselzer.ktx.compose.ui.layout.preference.checkbox

import androidx.compose.material.CheckboxColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.state.ToggleableState
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.checkbox.CheckboxPresenter
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.preference.PreferencePresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class CheckboxPreferencePresenterTests {
    /** Verifies that checkbox preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val firstColors = TestCheckboxColors(Color.Red)
        val secondColors = TestCheckboxColors(Color.Blue)
        val first = CheckboxPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 1))
            ),
            checkbox = CheckboxPresenter(colors = firstColors)
        )
        val second = CheckboxPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 3))
            ),
            checkbox = CheckboxPresenter(colors = secondColors)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.preference.description.title.maxLines)
        assertSame(secondColors, result.checkbox.colors)
    }

    /** Verifies that checkbox preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(CheckboxPreferencePresenter.Default, CheckboxPreferencePresenter())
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
