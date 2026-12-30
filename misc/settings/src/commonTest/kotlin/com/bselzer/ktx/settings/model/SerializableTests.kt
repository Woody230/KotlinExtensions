@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.model

import com.bselzer.ktx.settings.FakeSuspendSettings
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.serializer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SerializableTests {
    /** Verifies that a missing serializable value resolves to the default value. */
    @Test
    fun getSerializable_WhenMissing_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val defaultValue = TestModel(0, "Foo")

            // Act / Assert
            assertNull(settings.getSerializableOrNull<TestModel>(KEY))
            assertEquals(defaultValue, settings.getSerializable(KEY, defaultValue))
            assertEquals(defaultValue, settings.getSerializable(serializer(), KEY, defaultValue))
        }
    }

    /** Verifies that a serializable value round trips using reified serialization. */
    @Test
    fun putSerializable_RoundTripsReified() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val value = TestModel(5, "Bar")

            // Act
            settings.putSerializable(KEY, value)

            // Assert
            assertEquals(Json.encodeToString(value), settings.getStringOrNull(KEY))
            assertEquals(value, settings.getSerializableOrNull<TestModel>(KEY))
        }
    }

    /** Verifies that a serializable value round trips using an explicit serializer. */
    @Test
    fun putSerializable_RoundTripsWithSerializer() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            val value = TestModel(5, "Bar")
            val serializer = serializer<TestModel>()

            // Act
            settings.putSerializable(serializer, KEY, value)

            // Assert
            assertEquals(Json.encodeToString(serializer, value), settings.getStringOrNull(KEY))
            assertEquals(value, settings.getSerializable(serializer, KEY, TestModel(0, "Foo")))
        }
    }

    /** Verifies that invalid stored JSON resolves to null or the default value. */
    @Test
    fun getSerializable_WithInvalidStoredValue_ReturnsDefault() {
        runTest {
            // Arrange
            val settings = FakeSuspendSettings()
            settings.putString(KEY, "invalid")
            val defaultValue = TestModel(0, "Foo")

            // Act / Assert
            assertNull(settings.getSerializableOrNull<TestModel>(KEY))
            assertNull(settings.getSerializableOrNull(serializer<TestModel>(), KEY))
            assertEquals(defaultValue, settings.getSerializable(KEY, defaultValue))
            assertEquals(defaultValue, settings.getSerializable(serializer<TestModel>(), KEY, defaultValue))
        }
    }

    private companion object {
        const val KEY = "key"
    }
}

@Serializable
private data class TestModel(val value: Int, val name: String)
