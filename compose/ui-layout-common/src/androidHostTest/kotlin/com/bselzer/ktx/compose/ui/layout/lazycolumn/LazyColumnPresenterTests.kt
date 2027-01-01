package com.bselzer.ktx.compose.ui.layout.lazycolumn

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.Alignment
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class LazyColumnPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized lazy column uses top-start defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: LazyColumnPresenter? = null

        // Act
        rule.setContent {
            localized = LazyColumnPresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.FALSE, result.prepend)
        assertEquals(TriState.FALSE, result.append)
        assertEquals(TriState.FALSE, result.reverseLayout)
        assertEquals(Arrangement.Top, result.verticalArrangement)
        assertEquals(Alignment.Start, result.horizontalAlignment)
        assertEquals(0.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
    }

    /** Verifies that reverse layout defaults the vertical arrangement to the bottom. */
    @Test
    fun localized_WithReverseLayout_UsesBottomArrangement() {
        // Arrange
        var localized: LazyColumnPresenter? = null

        // Act
        rule.setContent {
            localized = LazyColumnPresenter(reverseLayout = TriState.TRUE).localized()
        }
        rule.waitForIdle()

        // Assert
        assertEquals(Arrangement.Bottom, assertNotNull(localized).verticalArrangement)
    }

    /** Verifies that explicit lazy column fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: LazyColumnPresenter? = null

        // Act
        rule.setContent {
            localized = LazyColumnPresenter(
                prepend = TriState.TRUE,
                append = TriState.TRUE,
                contentPadding = PaddingValues(4.dp),
                reverseLayout = TriState.TRUE,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.TRUE, result.prepend)
        assertEquals(TriState.TRUE, result.append)
        assertEquals(TriState.TRUE, result.reverseLayout)
        assertEquals(Arrangement.Center, result.verticalArrangement)
        assertEquals(Alignment.CenterHorizontally, result.horizontalAlignment)
        assertEquals(4.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
    }
}
