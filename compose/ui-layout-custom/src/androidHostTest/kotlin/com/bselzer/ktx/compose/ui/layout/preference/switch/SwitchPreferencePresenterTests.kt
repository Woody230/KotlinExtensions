package com.bselzer.ktx.compose.ui.layout.preference.switch

import androidx.compose.material.SwitchColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.description.DescriptionPresenter
import com.bselzer.ktx.compose.ui.layout.preference.PreferencePresenter
import com.bselzer.ktx.compose.ui.layout.switch.SwitchPresenter
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class SwitchPreferencePresenterTests {
    /** Verifies that switch preference presenters merge nested presenters. */
    @Test
    fun merge_MergesNestedPresenters() {
        // Arrange
        val firstColors = TestSwitchColors(Color.Red)
        val secondColors = TestSwitchColors(Color.Blue)
        val first = SwitchPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 1))
            ),
            switch = SwitchPresenter(colors = firstColors)
        )
        val second = SwitchPreferencePresenter(
            preference = PreferencePresenter(
                description = DescriptionPresenter(title = TextPresenter(maxLines = 3))
            ),
            switch = SwitchPresenter(colors = secondColors)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(3, result.preference.description.title.maxLines)
        assertSame(secondColors, result.switch.colors)
    }

    /** Verifies that switch preference presenters expose the expected default. */
    @Test
    fun default_MatchesDefaultInstance() {
        // Act / Assert
        assertEquals(SwitchPreferencePresenter.Default, SwitchPreferencePresenter())
    }

    private class TestSwitchColors(private val color: Color) : SwitchColors {
        @Composable
        override fun thumbColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun trackColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(color)
    }
}
