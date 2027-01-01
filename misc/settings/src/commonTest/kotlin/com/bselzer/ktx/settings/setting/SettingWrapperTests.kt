@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.setting

import com.bselzer.ktx.settings.FakeSuspendSettings
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class SettingWrapperTests {
    /** Verifies that the setting exposes its key and default value. */
    @Test
    fun properties() {
        // Arrange
        val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)

        // Act / Assert
        assertEquals(KEY, setting.key)
        assertEquals(DEFAULT, setting.defaultValue)
    }

    /** Verifies that a missing value resolves to the default value. */
    @Test
    fun get_WhenMissing_ReturnsDefault() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)

            // Act
            val value = setting.get()

            // Assert
            assertEquals(DEFAULT, value)
        }
    }

    /** Verifies that a missing value resolves to null. */
    @Test
    fun getOrNull_WhenMissing_ReturnsNull() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)

            // Act
            val value = setting.getOrNull()

            // Assert
            assertNull(value)
        }
    }

    /** Verifies that a stored value is returned instead of the default value. */
    @Test
    fun get_WhenPresent_ReturnsStoredValue() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)
            setting.set(2)

            // Act
            val value = setting.get()
            val nullableValue = setting.getOrNull()

            // Assert
            assertEquals(2, value)
            assertEquals(2, nullableValue)
        }
    }

    /** Verifies that removing a setting reverts it to the default value. */
    @Test
    fun remove_WhenPresent_RevertsToDefault() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)
            setting.set(2)

            // Act
            setting.remove()

            // Assert
            assertEquals(DEFAULT, setting.get())
            assertNull(setting.getOrNull())
        }
    }

    /** Verifies that existence reflects the storage state. */
    @Test
    fun exists_ReflectsStorage() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)

            // Act / Assert
            assertFalse(setting.exists())

            setting.set(2)
            assertTrue(setting.exists())

            setting.remove()
            assertFalse(setting.exists())
        }
    }

    /** Verifies that initialization stores a value when the setting is missing. */
    @Test
    fun initialize_WhenMissing_StoresValueAndReturnsTrue() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)

            // Act
            val initialized = setting.initialize(2)

            // Assert
            assertTrue(initialized)
            assertEquals(2, setting.get())
        }
    }

    /** Verifies that initialization keeps an existing value. */
    @Test
    fun initialize_WhenPresent_KeepsValueAndReturnsFalse() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)
            setting.set(2)

            // Act
            val initialized = setting.initialize(3)

            // Assert
            assertFalse(initialized)
            assertEquals(2, setting.get())
        }
    }

    /** Verifies that observing emits the initial value and subsequent updates. */
    @Test
    fun observe_WithChanges_EmitsValues() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)
            val (values, job) = collectValues(setting.observe(), 3)

            // Act
            setting.set(5)
            setting.remove()
            job.join()

            // Assert
            assertEquals(listOf(DEFAULT, 5, DEFAULT), values)
        }
    }

    /** Verifies that observing nullable values emits null, updates, and removals. */
    @Test
    fun observeOrNull_WithChanges_EmitsValues() {
        runTest {
            // Arrange
            val setting = IntSetting(FakeSuspendSettings(), KEY, DEFAULT)
            val (values, job) = collectValues(setting.observeOrNull(), 3)

            // Act
            setting.set(5)
            setting.remove()
            job.join()

            // Assert
            assertEquals(listOf(null, 5, null), values)
        }
    }

    private fun <T> TestScope.collectValues(flow: Flow<T>, count: Int): Pair<MutableList<T>, Job> {
        val values = mutableListOf<T>()
        val job = launch(UnconfinedTestDispatcher(testScheduler)) {
            flow.take(count).toList(values)
        }
        return values to job
    }

    private companion object {
        const val KEY = "key"
        const val DEFAULT = 1
    }
}
