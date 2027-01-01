package com.bselzer.ktx.compose.ui.layout.text

import androidx.compose.material.LocalTextStyle
import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class TextPresenterTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies the default text presenter values. */
    @Test
    fun default_HasExpectedValues() {
        // Arrange
        val presenter = TextPresenter.Default

        // Act / Assert
        assertEquals(Color.Unspecified, presenter.color)
        assertEquals(TextOverflow.Clip, presenter.overflow)
        assertEquals(TriState.DEFAULT, presenter.softWrap)
        assertNull(presenter.fontStyle)
        assertNull(presenter.fontWeight)
        assertNull(presenter.textAlign)
    }

    /** Verifies that an explicit other presenter overrides values. */
    @Test
    fun merge_WithExplicitValues_OverridesValues() {
        // Arrange
        val first = TextPresenter(fontStyle = FontStyle.Italic, maxLines = 2)
        val second = TextPresenter(
            color = Color.Red,
            fontStyle = FontStyle.Normal,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            textDecoration = TextDecoration.Underline,
            textAlign = TextAlign.Center,
            overflow = TextOverflow.Ellipsis,
            softWrap = TriState.FALSE,
            maxLines = 5,
            textStyle = TextStyle(color = Color.Red)
        )

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Red, result.color)
        assertEquals(FontStyle.Normal, result.fontStyle)
        assertEquals(FontWeight.Bold, result.fontWeight)
        assertEquals(FontFamily.Monospace, result.fontFamily)
        assertEquals(TextDecoration.Underline, result.textDecoration)
        assertEquals(TextAlign.Center, result.textAlign)
        assertEquals(TextOverflow.Ellipsis, result.overflow)
        assertEquals(TriState.FALSE, result.softWrap)
        assertEquals(5, result.maxLines)
        assertEquals(Color.Red, result.textStyle.color)
    }

    /** Verifies that defaults in the other presenter keep existing values. */
    @Test
    fun merge_WithDefaults_KeepsExistingValues() {
        // Arrange
        val first = TextPresenter(
            color = Color.Red,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            maxLines = 2,
            softWrap = TriState.TRUE
        )

        // Act
        val result = first.merge(TextPresenter())

        // Assert
        assertEquals(Color.Red, result.color)
        assertEquals(FontWeight.Bold, result.fontWeight)
        assertEquals(12.sp, result.fontSize)
        assertEquals(2, result.maxLines)
        assertEquals(TriState.TRUE, result.softWrap)
    }

    /** Verifies that nullable fields prefer the other value. */
    @Test
    fun merge_WithNullFields_PrefersNonNullValue() {
        // Arrange
        val first = TextPresenter(fontStyle = FontStyle.Italic, fontWeight = FontWeight.Bold)
        val second = TextPresenter(fontWeight = FontWeight.Normal)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(FontStyle.Italic, result.fontStyle)
        assertEquals(FontWeight.Normal, result.fontWeight)
    }

    /** Verifies that the localized text uses local text style and defaults. */
    @Test
    fun localized_UsesDefaults() {
        // Arrange
        var localized: TextPresenter? = null
        var expectedTextStyle: TextStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTextStyle = LocalTextStyle.current
                localized = TextPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Unspecified, result.color)
        assertEquals(TextUnit.Unspecified, result.fontSize)
        assertEquals(TextUnit.Unspecified, result.letterSpacing)
        assertEquals(TextUnit.Unspecified, result.lineHeight)
        assertNull(result.fontStyle)
        assertNull(result.fontWeight)
        assertNull(result.fontFamily)
        assertNull(result.textDecoration)
        assertNull(result.textAlign)
        assertEquals(TextOverflow.Clip, result.overflow)
        assertEquals(TriState.TRUE, result.softWrap)
        assertEquals(Int.MAX_VALUE, result.maxLines)
        assertEquals(expectedTextStyle, result.textStyle)
    }

    /** Verifies that explicit text fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: TextPresenter? = null

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TextPresenter(
                    color = Color.Red,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    fontStyle = FontStyle.Italic,
                    textDecoration = TextDecoration.Underline,
                    textAlign = TextAlign.Center,
                    overflow = TextOverflow.Ellipsis,
                    softWrap = TriState.FALSE,
                    maxLines = 2
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(Color.Red, result.color)
        assertEquals(FontWeight.Bold, result.fontWeight)
        assertEquals(12.sp, result.fontSize)
        assertEquals(FontFamily.Monospace, result.fontFamily)
        assertEquals(FontStyle.Italic, result.fontStyle)
        assertEquals(TextDecoration.Underline, result.textDecoration)
        assertEquals(TextAlign.Center, result.textAlign)
        assertEquals(TextOverflow.Ellipsis, result.overflow)
        assertEquals(TriState.FALSE, result.softWrap)
        assertEquals(2, result.maxLines)
    }
}
