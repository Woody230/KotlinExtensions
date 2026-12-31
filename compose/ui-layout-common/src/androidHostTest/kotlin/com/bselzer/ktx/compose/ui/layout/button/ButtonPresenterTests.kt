package com.bselzer.ktx.compose.ui.layout.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class ButtonPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that explicit button type and shape values override defaults. */
    @Test
    fun merge_WithExplicitValues_OverridesValues() {
        // Arrange
        val first = ButtonPresenter()
        val second = ButtonPresenter(type = ButtonType.TEXT, shape = RectangleShape)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(ButtonType.TEXT, result.type)
        assertEquals(RectangleShape, result.shape)
    }

    /** Verifies that defaults in the other presenter keep existing values. */
    @Test
    fun merge_WithDefaults_KeepsExistingValues() {
        // Arrange
        val first = ButtonPresenter(type = ButtonType.OUTLINED, shape = RectangleShape)

        // Act
        val result = first.merge(ButtonPresenter())

        // Assert
        assertEquals(ButtonType.OUTLINED, result.type)
        assertEquals(RectangleShape, result.shape)
    }

    /** Verifies that localization applies the defaults for each button type. */
    @Test
    fun localized_ByType_UsesTypeDefaults() {
        // Arrange
        var contained: ButtonPresenter? = null
        var outlined: ButtonPresenter? = null
        var text: ButtonPresenter? = null
        var expectedShape: Shape? = null
        var expectedContentPadding: PaddingValues? = null
        var expectedTextPadding: PaddingValues? = null
        var expectedOutlinedBorder: BorderStroke? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedShape = MaterialTheme.shapes.small
                expectedContentPadding = ButtonDefaults.ContentPadding
                expectedTextPadding = ButtonDefaults.TextButtonContentPadding
                expectedOutlinedBorder = ButtonDefaults.outlinedBorder
                contained = ButtonPresenter().localized()
                outlined = ButtonPresenter(type = ButtonType.OUTLINED).localized()
                text = ButtonPresenter(type = ButtonType.TEXT).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val containedResult = assertNotNull(contained)
        assertEquals(expectedShape, containedResult.shape)
        assertNull(containedResult.border)
        assertEquals(expectedContentPadding, containedResult.contentPadding)
        assertNotNull(containedResult.elevation)

        val outlinedResult = assertNotNull(outlined)
        assertEquals(expectedShape, outlinedResult.shape)
        assertEquals(expectedOutlinedBorder, outlinedResult.border)
        assertEquals(expectedContentPadding, outlinedResult.contentPadding)
        assertNull(outlinedResult.elevation)

        val textResult = assertNotNull(text)
        assertEquals(expectedShape, textResult.shape)
        assertNull(textResult.border)
        assertEquals(expectedTextPadding, textResult.contentPadding)
        assertNull(textResult.elevation)
    }

    /** Verifies that explicit button fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: ButtonPresenter? = null
        val border = BorderStroke(1.dp, Color.Red)

        // Act
        rule.setContent {
            MaterialTheme {
                localized = ButtonPresenter(
                    type = ButtonType.OUTLINED,
                    shape = RectangleShape,
                    border = border,
                    contentPadding = PaddingValues(4.dp)
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(ButtonType.OUTLINED, result.type)
        assertEquals(RectangleShape, result.shape)
        assertEquals(border, result.border)
        assertEquals(4.dp, result.contentPadding.calculateLeftPadding(LayoutDirection.Ltr))
    }
}
