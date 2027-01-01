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

    /** Verifies every logger level overload and the debugging toggle. */
    @Test
    fun logOverloads_CoverAllSignatures() {
        // Arrange
        val throwable = IllegalStateException("failure")

        // Act
        Logger.v(message = "v")
        Logger.v(throwable = throwable)
        Logger.v(throwable = throwable, message = "v")
        Logger.v(throwable = throwable, message = null)
        Logger.v { "v block" }
        Logger.v(throwable) { "v block" }

        Logger.i(message = "i")
        Logger.i(throwable = throwable)
        Logger.i(throwable = throwable, message = "i")
        Logger.i(throwable = throwable, message = null)
        Logger.i { "i block" }
        Logger.i(throwable) { "i block" }

        Logger.d(message = "d")
        Logger.d(throwable = throwable)
        Logger.d(throwable = throwable, message = "d")
        Logger.d(throwable = throwable, message = null)
        Logger.d { "d block" }
        Logger.d(throwable) { "d block" }

        Logger.w(message = "w")
        Logger.w(throwable = throwable)
        Logger.w(throwable = throwable, message = "w")
        Logger.w(throwable = throwable, message = null)
        Logger.w { "w block" }
        Logger.w(throwable) { "w block" }

        Logger.e(message = "e")
        Logger.e(throwable = throwable)
        Logger.e(throwable = throwable, message = "e")
        Logger.e(throwable = throwable, message = null)
        Logger.e { "e block" }
        Logger.e(throwable) { "e block" }

        Logger.wtf(message = "wtf")
        Logger.wtf(throwable = throwable)
        Logger.wtf(throwable = throwable, message = "wtf")
        Logger.wtf(throwable = throwable, message = null)
        Logger.wtf { "wtf block" }
        Logger.wtf(throwable) { "wtf block" }

        Logger.enableDebugging()
        Logger.clear()

        // Assert
        assertEquals(Unit, Unit)
    }
}
