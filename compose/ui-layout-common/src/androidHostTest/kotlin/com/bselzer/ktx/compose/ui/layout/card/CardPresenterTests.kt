package com.bselzer.ktx.compose.ui.layout.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class CardPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the localized card uses theme surface defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: CardPresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = CardPresenter().localized()
                expectedBackground = MaterialTheme.colors.surface
                expectedContent = contentColorFor(MaterialTheme.colors.surface)
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(RectangleShape, result.shape)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertNull(result.border)
        assertEquals(0.dp, result.elevation)
    }

    /** Verifies that explicit card fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: CardPresenter? = null
        val border = BorderStroke(1.dp, Color.Black)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = CardPresenter(
                    shape = CircleShape,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue,
                    border = border,
                    elevation = 4.dp
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(CircleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(border, result.border)
        assertEquals(4.dp, result.elevation)
    }
}
