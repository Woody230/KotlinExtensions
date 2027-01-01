package com.bselzer.ktx.compose.ui.layout.badge

import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@RunWith(AndroidJUnit4::class)
class BadgePresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized badge uses the error color default. */
    @Test
    fun localized_UsesErrorDefault() {
        // Arrange
        var localized: BadgePresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = BadgePresenter().localized()
                expectedBackground = MaterialTheme.colors.error
                expectedContent = contentColorFor(MaterialTheme.colors.error)
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
    }

    /** Verifies that explicit badge colors are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: BadgePresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = BadgePresenter(
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }
}
