package com.bselzer.ktx.compose.ui.text

import androidx.compose.material.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class AnnotatedStringTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that text is appended with the requested color. */
    @Test
    fun withColor_AppliesColorSpan() {
        // Arrange
        var result: AnnotatedString? = null

        // Act
        rule.setContent {
            result = buildAnnotatedString {
                withColor("Foo", Color.Red)
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(result)
        assertEquals("Foo", result?.text)
        assertEquals(Color.Red, result?.spanStyles?.single()?.item?.color)
    }

    /** Verifies that the current text style is applied as a span style. */
    @Test
    fun withSpanStyle_AppliesCurrentTextStyle() {
        // Arrange
        var result: AnnotatedString? = null

        // Act
        rule.setContent {
            MaterialTheme {
                result = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                        withSpanStyle { append("Foo") }
                    }
                }
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(result)
        assertEquals("Foo", result?.text)
        assertTrue(result?.spanStyles?.isNotEmpty() == true)
    }

    /** Verifies that the current text style is applied as a paragraph style. */
    @Test
    fun withParagraphStyle_AppliesCurrentTextStyle() {
        // Arrange
        var result: AnnotatedString? = null

        // Act
        rule.setContent {
            result = buildAnnotatedString {
                withParagraphStyle { append("Foo") }
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(result)
        assertEquals("Foo", result?.text)
    }

    /** Verifies that a hyperlink is appended to the annotated string. */
    @Test
    fun withHyperlink_AppendsHypertext() {
        // Arrange
        var result: AnnotatedString? = null

        // Act
        rule.setContent {
            MaterialTheme {
                result = buildAnnotatedString {
                    withHyperlink(hypertext = "Foo", hyperlink = "https://example.com")
                }
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(result)
        assertEquals("Foo", result?.text)
    }

    /** Verifies that a hyperlink listener is invoked with the hyperlink. */
    @Test
    fun withHyperlink_WithListener_InvokesListener() {
        // Arrange
        var result: AnnotatedString? = null
        var clicked: String? = null

        // Act
        rule.setContent {
            MaterialTheme {
                result = buildAnnotatedString {
                    withHyperlink(
                        hypertext = "Foo",
                        hyperlink = "https://example.com",
                        listener = HyperlinkListener { clicked = it }
                    )
                }
            }
        }
        rule.waitForIdle()

        val annotation = result
            ?.getLinkAnnotations(0, result!!.length)
            ?.single()
            ?.item as? LinkAnnotation.Url
        annotation?.linkInteractionListener?.onClick(annotation)

        // Assert
        assertNotNull(annotation)
        assertEquals("https://example.com", clicked)
    }

    /** Verifies that the hyperlink span style adds an underline. */
    @Test
    fun hyperlinkSpanStyle_UnderlinesText() {
        // Arrange
        var result: SpanStyle? = null

        // Act
        rule.setContent {
            MaterialTheme {
                result = SpanStyle().hyperlink()
            }
        }
        rule.waitForIdle()

        // Assert
        assertNotNull(result)
        assertEquals(androidx.compose.ui.text.style.TextDecoration.Underline, result?.textDecoration)
    }
}
