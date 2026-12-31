package com.bselzer.ktx.logging

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class LoggerTests {
    /** Verifies that timing a block returns its result. */
    @Test
    fun time_ReturnsBlockResult() {
        // Act
        val result = Logger.time("Message") { 5 }

        // Assert
        assertEquals(5, result)
    }

    /** Verifies that timing a throwing block propagates the exception. */
    @Test
    fun time_WithThrowingBlock_PropagatesException() {
        // Act / Assert
        assertFailsWith<IllegalStateException> {
            Logger.time({ "Message" }) { error("failure") }
        }
    }

    /** Verifies that logging methods do not throw without an installed logger. */
    @Test
    fun logMethods_DoNotThrow() {
        // Act
        Logger.v("verbose")
        Logger.i(null, "info")
        Logger.d { "debug" }
        Logger.w(IllegalStateException(), "warning")
        Logger.e("error")
        Logger.wtf("failure")
        Logger.clear()

        // Assert
        assertEquals(Unit, Unit)
    }
}
