package com.bselzer.ktx.compose.ui.intl

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.intl.Locale
import com.bselzer.ktx.intl.Localizer
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class ProvideLocaleTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that ProvideLocale updates when the localizer locale changes. */
    @Test
    fun provideLocale_UpdatesOnLocaleChange() {
        // Arrange
        val localizer = TestLocalizer(Locale("en-US"))
        val observed = mutableListOf<androidx.compose.ui.text.intl.Locale>()

        // Act
        rule.setContent {
            ProvideLocale(localizer) {
                observed += LocalLocale.current
            }
        }
        rule.waitForIdle()
        localizer.locale = Locale("fr-CA")
        rule.waitForIdle()

        // Assert
        assertTrue(observed.isNotEmpty())
        assertEquals(androidx.compose.ui.text.intl.Locale("fr-CA"), observed.last())
    }

    /** Verifies that ProvideLocale removes its listener when disposed. */
    @Test
    fun provideLocale_RemovesListenerOnDispose() {
        // Arrange
        val localizer = TestLocalizer(Locale("en-US"))
        val show = mutableStateOf(true)

        // Act
        rule.setContent {
            if (show.value) {
                ProvideLocale(localizer) {}
            }
        }
        rule.waitForIdle()
        assertEquals(1, localizer.listenerCount)

        show.value = false
        rule.waitForIdle()

        // Assert
        assertEquals(0, localizer.listenerCount)
    }

    private class TestLocalizer(initial: Locale) : Localizer {
        private val listeners = mutableListOf<(Locale) -> Unit>()

        override var locale: Locale = initial
            set(value) {
                field = value
                listeners.toList().forEach { listener -> listener(value) }
            }

        val listenerCount: Int
            get() = listeners.size

        override fun addListener(listener: (Locale) -> Unit) {
            listeners.add(listener)
        }

        override fun removeListener(listener: (Locale) -> Unit) {
            listeners.remove(listener)
        }

        override fun removeListeners() {
            listeners.clear()
        }
    }
}
