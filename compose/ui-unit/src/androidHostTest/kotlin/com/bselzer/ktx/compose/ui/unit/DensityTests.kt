package com.bselzer.ktx.compose.ui.unit

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class DensityTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that pixel values convert to dp using the current density. */
    @Test
    fun toDp_UsesLocalDensity() {
        // Arrange
        var intDp: Dp? = null
        var floatDp: Dp? = null
        var doubleDp: Dp? = null

        // Act
        rule.setContent {
            CompositionLocalProvider(LocalDensity provides Density(2f)) {
                intDp = 5.toDp()
                floatDp = 5f.toDp()
                doubleDp = 5.0.toDp()
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(2.5.dp, intDp)
        assertEquals(2.5.dp, floatDp)
        assertEquals(2.5.dp, doubleDp)
    }

    /** Verifies that dp converts to pixels using the current density. */
    @Test
    fun toPx_UsesLocalDensity() {
        // Arrange
        var px: Float? = null

        // Act
        rule.setContent {
            CompositionLocalProvider(LocalDensity provides Density(2f)) {
                px = 0.5.dp.toPx()
            }
        }
        rule.waitForIdle()

        // Assert
        assertEquals(1f, px)
    }
}
