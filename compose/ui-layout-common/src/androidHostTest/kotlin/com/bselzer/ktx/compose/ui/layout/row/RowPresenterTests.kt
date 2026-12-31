package com.bselzer.ktx.compose.ui.layout.row

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class RowPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized row uses start-top defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: RowPresenter? = null

        // Act
        rule.setContent {
            localized = RowPresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.FALSE, result.prepend)
        assertEquals(TriState.FALSE, result.append)
        assertEquals(Arrangement.Start, result.horizontalArrangement)
        assertEquals(Alignment.Top, result.verticalAlignment)
    }

    /** Verifies that explicit row fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: RowPresenter? = null

        // Act
        rule.setContent {
            localized = RowPresenter(
                prepend = TriState.TRUE,
                append = TriState.TRUE,
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.TRUE, result.prepend)
        assertEquals(TriState.TRUE, result.append)
        assertEquals(Arrangement.Center, result.horizontalArrangement)
        assertEquals(Alignment.CenterVertically, result.verticalAlignment)
    }
}
