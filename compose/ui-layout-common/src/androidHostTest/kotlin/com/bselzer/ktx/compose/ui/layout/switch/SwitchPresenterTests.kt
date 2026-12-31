package com.bselzer.ktx.compose.ui.layout.switch

import androidx.compose.material.MaterialTheme
import androidx.compose.material.SwitchColors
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
class SwitchPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized switch uses default colors. */
    @Test
    fun localized_UsesDefaultColors() {
        // Arrange
        var localized: SwitchPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SwitchPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotSame(
            ComposeMerger.switchColors.default,
            assertNotNull(localized).colors
        )
    }

    /** Verifies that explicit switch colors are preserved by localization. */
    @Test
    fun localized_WithExplicitColors_PreservesColors() {
        // Arrange
        var localized: SwitchPresenter? = null
        val colors = TestSwitchColors(Color.Red)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = SwitchPresenter(colors = colors).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        assertSame(colors, assertNotNull(localized).colors)
    }

    private class TestSwitchColors(private val color: Color) : SwitchColors {
        @Composable
        override fun thumbColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun trackColor(enabled: Boolean, checked: Boolean): State<Color> = mutableStateOf(color)
    }
}
