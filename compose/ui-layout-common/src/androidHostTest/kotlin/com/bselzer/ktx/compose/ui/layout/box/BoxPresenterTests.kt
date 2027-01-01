package com.bselzer.ktx.compose.ui.layout.box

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
class BoxPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized box uses top-start alignment and propagates min constraints. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: BoxPresenter? = null

        // Act
        rule.setContent {
            localized = BoxPresenter().localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Alignment.TopStart, result.contentAlignment)
        assertEquals(TriState.TRUE, result.propagateMinConstraints)
    }

    /** Verifies that explicit box fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: BoxPresenter? = null

        // Act
        rule.setContent {
            localized = BoxPresenter(
                contentAlignment = Alignment.Center,
                propagateMinConstraints = TriState.FALSE
            ).localized()
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Alignment.Center, result.contentAlignment)
        assertEquals(TriState.FALSE, result.propagateMinConstraints)
    }
}
