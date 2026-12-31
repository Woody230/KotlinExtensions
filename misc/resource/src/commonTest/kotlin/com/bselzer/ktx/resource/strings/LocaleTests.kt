package com.bselzer.ktx.resource.strings

import com.bselzer.ktx.intl.Locale
import com.bselzer.ktx.intl.Localizer
import com.bselzer.ktx.resource.KtxResources
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class LocaleTests {
    /** Verifies that known locales map to their string resources. */
    @Test
    fun stringResourceOrNull_WithKnownLocale_ReturnsResource() {
        // Act / Assert
        assertEquals(KtxResources.strings.locale_en, Localizer.ENGLISH.stringResourceOrNull())
        assertEquals(KtxResources.strings.locale_fr, Localizer.FRENCH.stringResourceOrNull())
        assertEquals(KtxResources.strings.locale_de, Localizer.GERMAN.stringResourceOrNull())
        assertEquals(KtxResources.strings.locale_es, Localizer.SPANISH.stringResourceOrNull())
    }

    /** Verifies that an unknown locale does not map to a string resource. */
    @Test
    fun stringResourceOrNull_WithUnknownLocale_ReturnsNull() {
        // Act
        val resource = Locale("xx").stringResourceOrNull()

        // Assert
        assertNull(resource)
    }

    /** Verifies that requesting a string resource for an unknown locale throws. */
    @Test
    fun stringResource_WithUnknownLocale_ThrowsNotImplementedError() {
        // Act
        val exception = assertFailsWith<NotImplementedError> {
            Locale("xx").stringResource()
        }

        // Assert
        assertEquals("StringResource not found for locale xx", exception.message)
    }

    /** Verifies that a known locale returns its string resource. */
    @Test
    fun stringResource_WithKnownLocale_ReturnsResource() {
        // Act / Assert
        assertEquals(KtxResources.strings.locale_fr, Localizer.FRENCH.stringResource())
    }
}
