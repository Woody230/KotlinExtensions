package com.bselzer.ktx.compose.ui.layout.alertdialog

import androidx.compose.material.MaterialTheme
import androidx.compose.material.contentColorFor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import com.bselzer.ktx.compose.ui.layout.textbutton.TextButtonPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class AlertDialogPresenterTests {
    @get:Rule
    val rule = createComposeRule()
    /** Verifies the default dialog presenter values. */
    @Test
    fun default_HasExpectedValues() {
        // Arrange
        val presenter = AlertDialogPresenter.Default

        // Act / Assert
        assertEquals(TextButtonPresenter.Default, presenter.button)
        assertEquals(TextPresenter.Default, presenter.title)
        assertEquals(Color.Unspecified, presenter.backgroundColor)
        assertEquals(Color.Unspecified, presenter.contentColor)
    }

    /** Verifies that explicit values from another presenter override the defaults. */
    @Test
    fun merge_WithExplicitValues_OverridesValues() {
        // Arrange
        val first = AlertDialogPresenter()
        val second = AlertDialogPresenter(
            button = TextButtonPresenter(text = TextPresenter(maxLines = 2)),
            title = TextPresenter(maxLines = 3),
            shape = RectangleShape,
            backgroundColor = Color.Red,
            contentColor = Color.Blue
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(2, result.button.text.maxLines)
        assertEquals(3, result.title.maxLines)
        assertEquals(RectangleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }

    /** Verifies that merging with defaults keeps existing values. */
    @Test
    fun merge_WithDefaults_KeepsExistingValues() {
        // Arrange
        val first = AlertDialogPresenter(
            title = TextPresenter(maxLines = 3),
            backgroundColor = Color.Red,
            contentColor = Color.Blue
        )

        // Act
        val result = first.merge(AlertDialogPresenter())

        // Assert
        assertEquals(3, result.title.maxLines)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }

    /** Verifies the dialog state boolean conversions. */
    @Test
    fun dialogState_Conversions() {
        // Act / Assert
        assertEquals(DialogState.OPENED, DialogState(true))
        assertEquals(DialogState.CLOSED, DialogState(false))
        assertEquals(DialogState.CLOSED, DialogState(null))
        assertEquals(true, DialogState.OPENED.toBoolean())
        assertEquals(false, DialogState.CLOSED.toBoolean())
        assertNull(DialogState.values().firstOrNull { it.name == "INVALID" })
    }

    /** Verifies that the localized presenter uses theme defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: AlertDialogPresenter? = null
        var expectedBackground: Color? = null
        var expectedContent: Color? = null
        var expectedShape: Shape? = null
        var expectedTitleStyle: TextStyle? = null
        var expectedButtonStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = AlertDialogPresenter().localized()
                expectedBackground = MaterialTheme.colors.surface
                expectedContent = contentColorFor(MaterialTheme.colors.surface)
                expectedShape = MaterialTheme.shapes.medium
                expectedTitleStyle = MaterialTheme.typography.h6
                expectedButtonStyle = MaterialTheme.typography.button
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedBackground, result.backgroundColor)
        assertEquals(expectedContent, result.contentColor)
        assertEquals(expectedShape, result.shape)
        assertEquals(FontWeight.Bold, result.title.fontWeight)
        assertEquals(expectedTitleStyle, result.title.textStyle)
        assertEquals(FontWeight.SemiBold, result.button.text.fontWeight)
        assertEquals(expectedButtonStyle, result.button.text.textStyle)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: AlertDialogPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = AlertDialogPresenter(
                    title = TextPresenter(fontWeight = FontWeight.Normal, maxLines = 2),
                    shape = RectangleShape,
                    backgroundColor = Color.Red,
                    contentColor = Color.Blue
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(FontWeight.Normal, result.title.fontWeight)
        assertEquals(2, result.title.maxLines)
        assertEquals(RectangleShape, result.shape)
        assertEquals(Color.Red, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
    }
}
