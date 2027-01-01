package com.bselzer.ktx.compose.ui.layout.progress.indicator

import androidx.compose.material.MaterialTheme
import androidx.compose.material.ProgressIndicatorDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class ProgressIndicatorPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that circular indicators merge their explicit fields. */
    @Test
    fun merge_CircularIndicators_MergesFields() {
        // Arrange
        val first = CircularIndicatorPresenter(color = Color.Red, strokeWidth = 1.dp)
        val second = CircularIndicatorPresenter(color = Color.Blue)

        // Act
        val result = (first as ProgressIndicatorPresenter<*>).merge(second)
        val indicator = assertIs<CircularIndicatorPresenter>(result)

        // Assert
        assertEquals(Color.Blue, indicator.color)
        assertEquals(1.dp, indicator.strokeWidth)
    }

    /** Verifies that linear indicators merge their explicit fields. */
    @Test
    fun merge_LinearIndicators_MergesFields() {
        // Arrange
        val first = LinearIndicatorPresenter(color = Color.Red, backgroundColor = Color.Yellow)
        val second = LinearIndicatorPresenter(color = Color.Blue)

        // Act
        val result = (first as ProgressIndicatorPresenter<*>).merge(second)
        val indicator = assertIs<LinearIndicatorPresenter>(result)

        // Assert
        assertEquals(Color.Blue, indicator.color)
        assertEquals(Color.Yellow, indicator.backgroundColor)
    }

    /** Verifies that mismatched progress indicators use the other presenter. */
    @Test
    fun merge_MismatchedIndicators_UsesOther() {
        // Arrange
        val circular = CircularIndicatorPresenter(color = Color.Red)
        val linear = LinearIndicatorPresenter(color = Color.Blue)

        // Act
        val firstResult = (circular as ProgressIndicatorPresenter<*>).merge(linear)
        val secondResult = (linear as ProgressIndicatorPresenter<*>).merge(circular)

        // Assert
        assertIs<LinearIndicatorPresenter>(firstResult)
        assertIs<CircularIndicatorPresenter>(secondResult)
    }

    /** Verifies that the localized circular indicator uses theme defaults. */
    @Test
    fun localized_Circular_UsesThemeDefaults() {
        // Arrange
        var localized: CircularIndicatorPresenter? = null
        var expectedColor: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedColor = MaterialTheme.colors.primary
                localized = CircularIndicatorPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedColor, result.color)
        assertEquals(ProgressIndicatorDefaults.StrokeWidth, result.strokeWidth)
    }

    /** Verifies that explicit circular indicator fields are preserved by localization. */
    @Test
    fun localized_Circular_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: CircularIndicatorPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = CircularIndicatorPresenter(
                    color = Color.Red,
                    strokeWidth = 4.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.color)
        assertEquals(4.dp, result.strokeWidth)
    }

    /** Verifies that the localized linear indicator uses theme defaults. */
    @Test
    fun localized_Linear_UsesThemeDefaults() {
        // Arrange
        var localized: LinearIndicatorPresenter? = null
        var expectedColor: Color? = null
        var expectedBackground: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedColor = MaterialTheme.colors.primary
                expectedBackground = expectedColor!!.copy(
                    alpha = ProgressIndicatorDefaults.IndicatorBackgroundOpacity
                )
                localized = LinearIndicatorPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedColor, result.color)
        assertEquals(expectedBackground, result.backgroundColor)
    }

    /** Verifies that a custom color without a background derives the background from the color. */
    @Test
    fun localized_Linear_WithCustomColor_DerivesBackground() {
        // Arrange
        var localized: LinearIndicatorPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = LinearIndicatorPresenter(color = Color.Red).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.color)
        assertEquals(
            Color.Red.copy(alpha = ProgressIndicatorDefaults.IndicatorBackgroundOpacity),
            result.backgroundColor
        )
    }

    /** Verifies that explicit linear indicator fields are preserved by localization. */
    @Test
    fun localized_Linear_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: LinearIndicatorPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = LinearIndicatorPresenter(
                    color = Color.Red,
                    backgroundColor = Color.Blue
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.color)
        assertEquals(Color.Blue, result.backgroundColor)
    }
}
