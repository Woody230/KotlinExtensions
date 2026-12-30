@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.setting

import com.bselzer.ktx.settings.FakeSuspendSettings
import com.bselzer.ktx.settings.assertSettingRoundTrip
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SerializableSettingTests {
    /** Verifies that a serializable setting reads, writes, and removes its value. */
    @Test
    fun serializableSetting() {
        runTest {
            // Arrange
            val setting = SerializableSetting(FakeSuspendSettings(), KEY, TestSerializable(0, "Foo"), serializer())

            // Act / Assert
            assertSettingRoundTrip(setting, TestSerializable(0, "Foo"), TestSerializable(5, "Bar"))
        }
    }

    /** Verifies that a serializable setting persists the JSON representation. */
    @Test
    fun serializableSetting_StoresJson() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val setting = SerializableSetting(settings, KEY, TestSerializable(0, "Foo"), serializer())
            val value = TestSerializable(5, "Bar")

            // Act
            setting.set(value)

            // Assert
            assertEquals(Json.encodeToString(value), settings.getStringOrNull(KEY))
        }
    }

    /** Verifies that invalid stored JSON resolves to the default value. */
    @Test
    fun serializableSetting_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")
            val setting = SerializableSetting(settings, KEY, TestSerializable(0, "Foo"), serializer())

            // Act / Assert
            assertEquals(TestSerializable(0, "Foo"), setting.get())
            assertNull(setting.getOrNull())
        }
    }

    private companion object {
        const val KEY = "key"
    }
}

@Serializable
private data class TestSerializable(val value: Int, val name: String)
