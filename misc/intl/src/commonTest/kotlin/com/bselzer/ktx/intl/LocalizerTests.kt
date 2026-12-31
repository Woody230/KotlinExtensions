package com.bselzer.ktx.intl

import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class LocalizerTests {
    private lateinit var originalLocale: Locale

    @BeforeTest
    fun setup() {
        originalLocale = Localizer.locale
        Localizer.removeListeners()
    }

    @AfterTest
    fun tearDown() {
        Localizer.removeListeners()
        Localizer.locale = originalLocale
    }

    /** Verifies that changing the locale notifies registered listeners. */
    @Test
    fun locale_WithListener_NotifiesOfNewLocale() {
        // Arrange
        val notified = mutableListOf<Locale>()
        Localizer.addListener { locale -> notified += locale }

        // Act
        Localizer.locale = Localizer.FRENCH

        // Assert
        assertEquals(listOf(Localizer.FRENCH), notified)
        assertEquals(Localizer.FRENCH, Localizer.locale)
    }

    /** Verifies that removed listeners are no longer notified. */
    @Test
    fun removeListener_StopsNotifications() {
        // Arrange
        val notified = mutableListOf<Locale>()
        val listener: (Locale) -> Unit = { locale -> notified += locale }
        Localizer.addListener(listener)

        // Act
        Localizer.removeListener(listener)
        Localizer.locale = Localizer.GERMAN

        // Assert
        assertEquals(emptyList(), notified)
    }

    /** Verifies that removing all listeners stops notifications. */
    @Test
    fun removeListeners_StopsAllNotifications() {
        // Arrange
        val notified = mutableListOf<Locale>()
        Localizer.addListener { locale -> notified += locale }
        Localizer.addListener { locale -> notified += locale }

        // Act
        Localizer.removeListeners()
        Localizer.locale = Localizer.SPANISH

        // Assert
        assertEquals(emptyList(), notified)
    }

    /** Verifies that the listener notification uses the new locale value. */
    @Test
    fun locale_WithMultipleListeners_NotifiesAll() {
        // Arrange
        val first = mutableListOf<Locale>()
        val second = mutableListOf<Locale>()
        Localizer.addListener { locale -> first += locale }
        Localizer.addListener { locale -> second += locale }

        // Act
        Localizer.locale = Localizer.ENGLISH

        // Assert
        assertEquals(listOf(Localizer.ENGLISH), first)
        assertEquals(listOf(Localizer.ENGLISH), second)
    }
}
