package com.bselzer.ktx.client.connectivity

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class EnumValuesTests {
    /** Verifies that transport types expose their Android codes. */
    @Test
    fun transportTypes_HaveExpectedCodes() {
        // Act / Assert
        assertEquals(0, TransportType.CELLULAR.code)
        assertEquals(1, TransportType.WIFI.code)
        assertEquals(2, TransportType.BLUETOOTH.code)
        assertEquals(3, TransportType.ETHERNET.code)
        assertEquals(4, TransportType.VPN.code)
        assertEquals(5, TransportType.WIFI_AWARE.code)
        assertEquals(6, TransportType.LOWPAN.code)
        assertEquals(7, TransportType.values().size)
    }

    /** Verifies that capability types expose their Android codes. */
    @Test
    fun capabilityTypes_HaveExpectedCodes() {
        // Act / Assert
        assertEquals(12, CapabilityType.INTERNET.code)
        assertEquals(16, CapabilityType.VALIDATED.code)
        assertEquals(32, CapabilityType.HEAD_UNIT.code)
        assertEquals(26, CapabilityType.values().size)
    }
}
