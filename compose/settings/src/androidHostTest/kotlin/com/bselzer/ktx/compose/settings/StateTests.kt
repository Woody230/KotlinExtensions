@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.compose.settings

import androidx.compose.runtime.MutableState
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.settings.setting.StringSetting
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class StateTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the safe state starts with the default value when the setting is missing. */
    @Test
    fun safeState_WhenMissing_UsesDefaultValue() {
        // Arrange
        val setting = StringSetting(FakeSuspendSettings(), KEY, DEFAULT)
        var state: MutableState<String>? = null

        // Act
        rule.setContent {
            state = setting.safeState()
        }
        rule.waitForIdle()

        // Assert
        assertEquals(DEFAULT, state?.value)
    }

    /** Verifies that the safe state observes a stored value. */
    @Test
    fun safeState_WhenStored_UsesStoredValue() {
        // Arrange
        val settings = FakeSuspendSettings()
        runBlocking { settings.putString(KEY, STORED) }
        val setting = StringSetting(settings, KEY, DEFAULT)
        var state: MutableState<String>? = null

        // Act
        rule.setContent {
            state = setting.safeState()
        }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }

        // Assert
        assertEquals(STORED, state?.value)
    }

    /** Verifies that writing the safe state persists the value and updates the state. */
    @Test
    fun safeState_WritingValue_PersistsValue() {
        // Arrange
        val settings = FakeSuspendSettings()
        val setting = StringSetting(settings, KEY, DEFAULT)
        var state: MutableState<String>? = null
        rule.setContent {
            state = setting.safeState()
        }
        rule.waitForIdle()

        // Act
        rule.runOnIdle { state!!.value = STORED }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }

        // Assert
        assertEquals(STORED, state?.value)
        assertEquals(STORED, runBlocking { settings.getStringOrNull(KEY) })
    }

    /** Verifies that an external setting change flows back into the safe state. */
    @Test
    fun safeState_ExternalChange_UpdatesState() {
        // Arrange
        val setting = StringSetting(FakeSuspendSettings(), KEY, DEFAULT)
        var state: MutableState<String>? = null
        rule.setContent {
            state = setting.safeState()
        }
        rule.waitForIdle()

        // Act
        runBlocking { setting.set(STORED) }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }

        // Assert
        assertEquals(STORED, state?.value)
    }

    /** Verifies that the default state falls back to the default and removes the key when cleared. */
    @Test
    fun defaultState_WhenCleared_RemovesKeyAndFallsBackToDefault() {
        // Arrange
        val settings = FakeSuspendSettings()
        val setting = StringSetting(settings, KEY, DEFAULT)
        var state: MutableState<String?>? = null
        rule.setContent {
            state = setting.defaultState()
        }
        rule.waitForIdle()
        assertEquals(DEFAULT, state?.value)

        // Act
        rule.runOnIdle { state!!.value = STORED }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }
        assertEquals(STORED, runBlocking { settings.getStringOrNull(KEY) })

        rule.runOnIdle { state!!.value = null }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == DEFAULT }

        // Assert
        assertNull(runBlocking { settings.getStringOrNull(KEY) })
        assertEquals(DEFAULT, state?.value)
    }

    /** Verifies that the null state persists a value and removes it when set to null. */
    @Test
    fun nullState_RoundTripsValueAndNull() {
        // Arrange
        val settings = FakeSuspendSettings()
        val setting = StringSetting(settings, KEY, DEFAULT)
        var state: MutableState<String?>? = null
        rule.setContent {
            state = setting.nullState()
        }
        rule.waitForIdle()
        assertNull(state?.value)

        // Act
        rule.runOnIdle { state!!.value = STORED }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }
        assertEquals(STORED, runBlocking { settings.getStringOrNull(KEY) })

        rule.runOnIdle { state!!.value = null }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == null }

        // Assert
        assertNull(runBlocking { settings.getStringOrNull(KEY) })
        assertNull(state?.value)
    }

    /** Verifies that the null state observes a stored value. */
    @Test
    fun nullState_WhenStored_ObservesStoredValue() {
        // Arrange
        val settings = FakeSuspendSettings()
        runBlocking { settings.putString(KEY, STORED) }
        val setting = StringSetting(settings, KEY, DEFAULT)
        var state: MutableState<String?>? = null

        // Act
        rule.setContent {
            state = setting.nullState()
        }
        rule.waitUntil(timeoutMillis = TIMEOUT) { state?.value == STORED }

        // Assert
        assertEquals(STORED, state?.value)
    }

    private companion object {
        const val KEY = "key"
        const val DEFAULT = "default"
        const val STORED = "stored"
        const val TIMEOUT = 5000L
    }
}
