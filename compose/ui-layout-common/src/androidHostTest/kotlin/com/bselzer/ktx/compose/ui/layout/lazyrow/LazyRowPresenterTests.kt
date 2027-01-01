package com.bselzer.ktx.compose.ui.layout.lazyrow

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
class LazyRowPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized lazy row uses start-top defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: LazyRowPresenter? = null

        // Act
        rule.setContent {
            localized = LazyRowPresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.FALSE, result.prepend)
        assertEquals(TriState.FALSE, result.append)
        assertEquals(TriState.FALSE, result.reverseLayout)
        assertEquals(Arrangement.Start, result.horizontalArrangement)
        assertEquals(Alignment.Top, result.verticalAlignment)
        assertEquals(0.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
    }

    /** Verifies that reverse layout defaults the horizontal arrangement to the end. */
    @Test
    fun localized_WithReverseLayout_UsesEndArrangement() {
        // Arrange
        var localized: LazyRowPresenter? = null

        // Act
        rule.setContent {
            localized = LazyRowPresenter(reverseLayout = TriState.TRUE).localized()
        }
        rule.waitForIdle()

        // Assert
        assertEquals(Arrangement.End, assertNotNull(localized).horizontalArrangement)
    }

    /** Verifies that explicit lazy row fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: LazyRowPresenter? = null

        // Act
        rule.setContent {
            localized = LazyRowPresenter(
                prepend = TriState.TRUE,
                append = TriState.TRUE,
                contentPadding = PaddingValues(4.dp),
                reverseLayout = TriState.TRUE,
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.TRUE, result.prepend)
        assertEquals(TriState.TRUE, result.append)
        assertEquals(TriState.TRUE, result.reverseLayout)
        assertEquals(Arrangement.Center, result.horizontalArrangement)
        assertEquals(Alignment.CenterVertically, result.verticalAlignment)
        assertEquals(4.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
    }
}
