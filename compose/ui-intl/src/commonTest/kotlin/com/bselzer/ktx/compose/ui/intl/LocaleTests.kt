package com.bselzer.ktx.compose.ui.intl

import com.bselzer.ktx.intl.Locale
import kotlin.test.Test
import kotlin.test.assertEquals

class LocaleTests {
    /** Verifies that a language tag converts to the corresponding Compose locale. */
    @Test
    fun toComposeLocale_ConvertsLanguageTag() {
        // Arrange
        val locale = Locale("fr-CA")

        // Act
        val composeLocale = locale.toComposeLocale()

        // Assert
        assertEquals(androidx.compose.ui.text.intl.Locale("fr-CA"), composeLocale)
    }

    /** Verifies that a blank language tag converts to an empty Compose locale. */
    @Test
    fun toComposeLocale_WithEmptyTag() {
        // Act
        val composeLocale = Locale("").toComposeLocale()

        // Assert
        assertEquals(androidx.compose.ui.text.intl.Locale(""), composeLocale)
    }
}
