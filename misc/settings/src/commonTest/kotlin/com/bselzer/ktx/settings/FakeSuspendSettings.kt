package com.bselzer.ktx.settings

import com.bselzer.ktx.settings.setting.Setting
import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.coroutines.SuspendSettings
import kotlin.test.assertEquals
import kotlin.test.assertNull

/**
 * An in-memory [SuspendSettings] implementation for tests.
 */
@OptIn(ExperimentalSettingsApi::class)
internal class FakeSuspendSettings : SuspendSettings {
    private val values: MutableMap<String, Any> = mutableMapOf()

    override suspend fun keys(): Set<String> = values.keys.toSet()

    override suspend fun size(): Int = values.size

    override suspend fun clear() {
        values.clear()
    }

    override suspend fun remove(key: String) {
        values.remove(key)
    }

    override suspend fun hasKey(key: String): Boolean = values.containsKey(key)

    override suspend fun putInt(key: String, value: Int) {
        values[key] = value
    }

    override suspend fun getInt(key: String, defaultValue: Int): Int = getIntOrNull(key) ?: defaultValue

    override suspend fun getIntOrNull(key: String): Int? = values[key] as? Int

    override suspend fun putLong(key: String, value: Long) {
        values[key] = value
    }

    override suspend fun getLong(key: String, defaultValue: Long): Long = getLongOrNull(key) ?: defaultValue

    override suspend fun getLongOrNull(key: String): Long? = values[key] as? Long

    override suspend fun putString(key: String, value: String) {
        values[key] = value
    }

    override suspend fun getString(key: String, defaultValue: String): String = getStringOrNull(key) ?: defaultValue

    override suspend fun getStringOrNull(key: String): String? = values[key] as? String

    override suspend fun putFloat(key: String, value: Float) {
        values[key] = value
    }

    override suspend fun getFloat(key: String, defaultValue: Float): Float = getFloatOrNull(key) ?: defaultValue

    override suspend fun getFloatOrNull(key: String): Float? = values[key] as? Float

    override suspend fun putDouble(key: String, value: Double) {
        values[key] = value
    }

    override suspend fun getDouble(key: String, defaultValue: Double): Double = getDoubleOrNull(key) ?: defaultValue

    override suspend fun getDoubleOrNull(key: String): Double? = values[key] as? Double

    override suspend fun putBoolean(key: String, value: Boolean) {
        values[key] = value
    }

    override suspend fun getBoolean(key: String, defaultValue: Boolean): Boolean = getBooleanOrNull(key) ?: defaultValue

    override suspend fun getBooleanOrNull(key: String): Boolean? = values[key] as? Boolean
}

/**
 * Verifies the default read, update, and remove behavior of a [Setting].
 */
internal suspend fun <T> assertSettingRoundTrip(setting: Setting<T>, defaultValue: T, updatedValue: T) {
    assertEquals(defaultValue, setting.get())
    assertNull(setting.getOrNull())

    setting.set(updatedValue)
    assertEquals(updatedValue, setting.get())
    assertEquals(updatedValue, setting.getOrNull())

    setting.remove()
    assertEquals(defaultValue, setting.get())
    assertNull(setting.getOrNull())
}
