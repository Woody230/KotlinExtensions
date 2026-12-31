package com.bselzer.ktx.compose.ui.layout.progress.indicator

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

@RunWith(AndroidJUnit4::class)
class ProgressIndicatorPresenterTests {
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
}
