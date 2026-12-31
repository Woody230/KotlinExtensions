package com.bselzer.ktx.intl

import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultLocaleTests {
    private lateinit var originalLocale: java.util.Locale

    @BeforeTest
    fun setup() {
        originalLocale = java.util.Locale.getDefault()
    }

    @AfterTest
    fun tearDown() {
        java.util.Locale.setDefault(originalLocale)
    }

    /** Verifies that setting DefaultLocale updates the platform default locale. */
    @Test
    fun defaultLocale_WithLanguageTag_SetsJavaLocale() {
        // Act
        DefaultLocale = Locale("fr-CA")

        // Assert
        assertEquals(java.util.Locale.forLanguageTag("fr-CA"), java.util.Locale.getDefault())
        assertEquals("fr-CA", DefaultLocale.languageTag)
    }

    /** Verifies that DefaultLocale reflects changes to the platform default locale. */
    @Test
    fun defaultLocale_WithPlatformChange_ReadsCurrentLanguageTag() {
        // Arrange
        java.util.Locale.setDefault(java.util.Locale.forLanguageTag("de-DE"))

        // Act
        val locale = DefaultLocale

        // Assert
        assertEquals("de-DE", locale.languageTag)
    }
}
