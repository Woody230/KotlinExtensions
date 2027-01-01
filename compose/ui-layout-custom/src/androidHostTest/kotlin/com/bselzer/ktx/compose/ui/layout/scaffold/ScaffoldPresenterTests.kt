package com.bselzer.ktx.compose.ui.layout.scaffold

import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class ScaffoldPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: ScaffoldPresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                val background = MaterialTheme.colors.background
                localized = ScaffoldPresenter().localized()
                expectedBackground = background
                expectedContent = contentColorFor(background)
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertEquals(TriState.FALSE, result.isFloatingActionButtonDocked)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: ScaffoldPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = ScaffoldPresenter(
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    isFloatingActionButtonDocked = TriState.TRUE
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(TriState.TRUE, result.isFloatingActionButtonDocked)
    }
}
