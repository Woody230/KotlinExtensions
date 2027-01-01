@file:OptIn(com.russhwolf.settings.ExperimentalSettingsApi::class)

package com.bselzer.ktx.settings.setting

import com.bselzer.ktx.settings.FakeSuspendSettings
import com.bselzer.ktx.settings.assertSettingRoundTrip
import com.bselzer.ktx.value.identifier.DoubleIdentifier
import com.bselzer.ktx.value.identifier.FloatIdentifier
import com.bselzer.ktx.value.identifier.IntIdentifier
import com.bselzer.ktx.value.identifier.LongIdentifier
import com.bselzer.ktx.value.identifier.StringIdentifier
import kotlinx.coroutines.test.runTest
import kotlin.test.Test

class IdentifierSettingTests {
    /** Verifies that an int identifier setting reads, writes, and removes its value. */
    @Test
    fun intIdentifierSetting() {
        runTest {
            // Arrange
            val setting = IntIdentifierSetting(FakeSuspendSettings(), KEY, ::TestIntIdentifier)

            // Act / Assert
            assertSettingRoundTrip(setting, TestIntIdentifier(0), TestIntIdentifier(5))
        }
    }

    /** Verifies that a long identifier setting reads, writes, and removes its value. */
    @Test
    fun longIdentifierSetting() {
        runTest {
            // Arrange
            val setting = LongIdentifierSetting(FakeSuspendSettings(), KEY, ::TestLongIdentifier)

            // Act / Assert
            assertSettingRoundTrip(setting, TestLongIdentifier(0), TestLongIdentifier(5))
        }
    }

    /** Verifies that a float identifier setting reads, writes, and removes its value. */
    @Test
    fun floatIdentifierSetting() {
        runTest {
            // Arrange
            val setting = FloatIdentifierSetting(FakeSuspendSettings(), KEY, ::TestFloatIdentifier)

            // Act / Assert
            assertSettingRoundTrip(setting, TestFloatIdentifier(0f), TestFloatIdentifier(5f))
        }
    }

    /** Verifies that a double identifier setting reads, writes, and removes its value. */
    @Test
    fun doubleIdentifierSetting() {
        runTest {
            // Arrange
            val setting = DoubleIdentifierSetting(FakeSuspendSettings(), KEY, ::TestDoubleIdentifier)

            // Act / Assert
            assertSettingRoundTrip(setting, TestDoubleIdentifier(0.0), TestDoubleIdentifier(5.0))
        }
    }

    /** Verifies that a string identifier setting reads, writes, and removes its value. */
    @Test
    fun stringIdentifierSetting() {
        runTest {
            // Arrange
            val setting = StringIdentifierSetting(FakeSuspendSettings(), KEY, ::TestStringIdentifier)

            // Act / Assert
            assertSettingRoundTrip(setting, TestStringIdentifier(""), TestStringIdentifier("Foo"))
        }
    }

    private data class TestIntIdentifier(override val value: Int) : IntIdentifier

    private data class TestLongIdentifier(override val value: Long) : LongIdentifier

    private data class TestFloatIdentifier(override val value: Float) : FloatIdentifier

    private data class TestDoubleIdentifier(override val value: Double) : DoubleIdentifier

    private data class TestStringIdentifier(override val value: String) : StringIdentifier

    private companion object {
        const val KEY = "key"
    }
}
