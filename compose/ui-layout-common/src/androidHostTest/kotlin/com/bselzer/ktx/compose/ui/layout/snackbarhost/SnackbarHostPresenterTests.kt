package com.bselzer.ktx.compose.ui.layout.snackbarhost

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.snackbar.SnackbarPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SnackbarHostPresenterTests {
    /** Verifies that snackbar host presenters merge their nested snackbar presenter. */
    @Test
    fun merge_MergesNestedSnackbarPresenter() {
        // Arrange
        val first = SnackbarHostPresenter(
            snackbar = SnackbarPresenter(backgroundColor = Color.Red, elevation = 2.dp)
        )
        val second = SnackbarHostPresenter(
            snackbar = SnackbarPresenter(contentColor = Color.Blue, elevation = 6.dp)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Red, result.snackbar.backgroundColor)
        assertEquals(Color.Blue, result.snackbar.contentColor)
        assertEquals(6.dp, result.snackbar.elevation)
    }
}
