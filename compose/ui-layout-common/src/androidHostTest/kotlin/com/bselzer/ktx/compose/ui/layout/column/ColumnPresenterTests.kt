package com.bselzer.ktx.compose.ui.layout.column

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
class ColumnPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized column uses top-start defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: ColumnPresenter? = null

        // Act
        rule.setContent {
            localized = ColumnPresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.FALSE, result.prepend)
        assertEquals(TriState.FALSE, result.append)
        assertEquals(Arrangement.Top, result.verticalArrangement)
        assertEquals(Alignment.Start, result.horizontalAlignment)
    }

    /** Verifies that explicit column fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: ColumnPresenter? = null

        // Act
        rule.setContent {
            localized = ColumnPresenter(
                prepend = TriState.TRUE,
                append = TriState.TRUE,
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(TriState.TRUE, result.prepend)
        assertEquals(TriState.TRUE, result.append)
        assertEquals(Arrangement.Center, result.verticalArrangement)
        assertEquals(Alignment.CenterHorizontally, result.horizontalAlignment)
    }
}
