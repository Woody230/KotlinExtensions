package com.bselzer.ktx.compose.resource.strings

import android.content.Context
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.resource.KtxResources
import dev.icerock.moko.resources.desc.CompositionStringDesc
import dev.icerock.moko.resources.desc.PluralFormattedStringDesc
import dev.icerock.moko.resources.desc.PluralStringDesc
import dev.icerock.moko.resources.desc.RawStringDesc
import dev.icerock.moko.resources.desc.ResourceFormattedStringDesc
import dev.icerock.moko.resources.desc.ResourceStringDesc
import dev.icerock.moko.resources.desc.StringDesc
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class StringDescLocalizerTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that formatted string resources localize and format their arguments. */
    @Test
    fun resourceFormattedStringDesc_LocalizesArguments() {
        // Arrange
        var localized: String? = null

        // Act
        rule.setContent {
            localized = ResourceFormattedStringDesc(
                KtxResources.strings.formatted_message,
                listOf(RawStringDesc("World"))
            ).toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Hello World", localized)
    }

    /** Verifies that composition string descriptions join their localized arguments. */
    @Test
    fun compositionStringDesc_LocalizesWithAndWithoutSeparator() {
        // Arrange
        var withSeparator: String? = null
        var withoutSeparator: String? = null
        val args = listOf(RawStringDesc("A"), ResourceStringDesc(KtxResources.strings.ok))

        // Act
        rule.setContent {
            withSeparator = CompositionStringDesc(args, separator = ", ").toLocalizedString()
            withoutSeparator = CompositionStringDesc(args).toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("A, Ok", withSeparator)
        assertEquals("AOk", withoutSeparator)
    }

    /** Verifies that plural string descriptions localize by quantity. */
    @Test
    fun pluralStringDesc_LocalizesByQuantity() {
        // Arrange
        var one: String? = null
        var other: String? = null

        // Act
        rule.setContent {
            one = PluralStringDesc(KtxResources.plurals.item_count, 1).toLocalizedString()
            other = PluralStringDesc(KtxResources.plurals.item_count, 2).toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("One item", one)
        assertEquals("Many items", other)
    }

    /** Verifies that formatted plural string descriptions localize and format their arguments. */
    @Test
    fun pluralFormattedStringDesc_LocalizesArguments() {
        // Arrange
        var one: String? = null
        var other: String? = null

        // Act
        rule.setContent {
            one = PluralFormattedStringDesc(
                KtxResources.plurals.labeled_item_count,
                1,
                listOf(RawStringDesc("Red"))
            ).toLocalizedString()
            other = PluralFormattedStringDesc(
                KtxResources.plurals.labeled_item_count,
                2,
                listOf(RawStringDesc("Red"))
            ).toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Red item", one)
        assertEquals("Red items", other)
    }

    /** Verifies that formatted string descriptions localize plain arguments. */
    @Test
    fun formattedStringDescs_LocalizePlainArguments() {
        // Arrange
        var resource: String? = null
        var plural: String? = null

        // Act
        rule.setContent {
            resource = ResourceFormattedStringDesc(
                KtxResources.strings.formatted_message,
                listOf("World")
            ).toLocalizedString()
            plural = PluralFormattedStringDesc(
                KtxResources.plurals.labeled_item_count,
                2,
                listOf(42)
            ).toLocalizedString()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Hello World", resource)
        assertEquals("42 items", plural)
    }

    /** Verifies that an unsupported string description throws a not implemented error. */
    @Test
    fun unsupportedStringDesc_ThrowsNotImplementedError() {
        // Arrange
        val unsupported = object : StringDesc {
            override fun toString(context: Context): String = "unsupported"
        }

        // Act
        val failure = runCatching {
            rule.setContent {
                unsupported.toLocalizedString()
            }
            rule.waitForIdle()
        }.exceptionOrNull()

        // Assert
        val notImplemented = generateSequence(failure) { it.cause }
            .filterIsInstance<NotImplementedError>()
            .firstOrNull()
        assertNotNull(notImplemented)
        assertTrue(notImplemented.message?.contains("unsupported") == true)
    }
}
