package com.bselzer.ktx.logging

import io.github.aakira.napier.Antilog
import io.github.aakira.napier.LogLevel
import io.github.aakira.napier.Napier
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class LoggerTests {
    private data class LogEntry(
        val priority: LogLevel,
        val message: String?,
        val throwable: Throwable?
    )

    private class RecordingAntilog : Antilog() {
        val entries = mutableListOf<LogEntry>()

        override fun performLog(
            priority: LogLevel,
            tag: String?,
            throwable: Throwable?,
            message: String?
        ) {
            entries += LogEntry(priority, message, throwable)
        }
    }

    private val recorder = RecordingAntilog()

    @BeforeTest
    fun setup() {
        Logger.clear()
        Napier.base(recorder)
    }

    @AfterTest
    fun tearDown() {
        Logger.clear()
    }

    /** Verifies that timing a block returns its result and logs the debug duration message. */
    @Test
    fun time_ReturnsBlockResult() {
        // Act
        val result = Logger.time("Message") { 5 }

        // Assert
        assertEquals(5, result)
        val entry = recorder.entries.single()
        assertEquals(LogLevel.DEBUG, entry.priority)
        assertNull(entry.throwable)
        assertTrue(entry.message?.startsWith("Message Executed for ") == true)
        assertTrue(entry.message?.endsWith(".") == true)
    }

    /** Verifies that the message provider overload is evaluated and logged at debug level. */
    @Test
    fun time_WithMessageProvider_LogsProvidedMessage() {
        // Act
        val result = Logger.time({ "Timed" }) { 7 }

        // Assert
        assertEquals(7, result)
        val entry = recorder.entries.single()
        assertEquals(LogLevel.DEBUG, entry.priority)
        assertTrue(entry.message?.startsWith("Timed Executed for ") == true)
    }

    /** Verifies that timing a throwing block propagates the exception without logging. */
    @Test
    fun time_WithThrowingBlock_PropagatesException() {
        // Act / Assert
        assertFailsWith<IllegalStateException> {
            Logger.time({ "Message" }) { error("failure") }
        }
        assertTrue(recorder.entries.isEmpty())
    }

    /** Verifies that each logger method logs with its matching Napier priority and payload. */
    @Test
    fun logMethods_LogWithExpectedPriority() {
        // Arrange
        val throwable = IllegalStateException("failure")

        // Act
        Logger.v("verbose")
        Logger.i(throwable, "info")
        Logger.d { "debug" }
        Logger.w(throwable, "warning")
        Logger.e(throwable) { "error" }
        Logger.wtf("failure")

        // Assert
        assertEquals(
            listOf(
                LogEntry(LogLevel.VERBOSE, "verbose", null),
                LogEntry(LogLevel.INFO, "info", throwable),
                LogEntry(LogLevel.DEBUG, "debug", null),
                LogEntry(LogLevel.WARNING, "warning", throwable),
                LogEntry(LogLevel.ERROR, "error", throwable),
                LogEntry(LogLevel.ASSERT, "failure", null)
            ),
            recorder.entries
        )
    }

    /** Verifies that null messages are logged as the empty default message. */
    @Test
    fun logMethods_WithNullMessage_LogEmptyMessage() {
        // Arrange
        val throwable = IllegalStateException("failure")

        // Act
        Logger.v(message = null)
        Logger.i(throwable = throwable, message = null)
        Logger.d(throwable = throwable)
        Logger.w(message = null)
        Logger.e(throwable = throwable, message = null)
        Logger.wtf(throwable = throwable)

        // Assert
        assertEquals(
            listOf(
                LogEntry(LogLevel.VERBOSE, "", null),
                LogEntry(LogLevel.INFO, "", throwable),
                LogEntry(LogLevel.DEBUG, "", throwable),
                LogEntry(LogLevel.WARNING, "", null),
                LogEntry(LogLevel.ERROR, "", throwable),
                LogEntry(LogLevel.ASSERT, "", throwable)
            ),
            recorder.entries
        )
    }

    /** Verifies that every logger overload forwards its value and throwable at the right priority. */
    @Test
    fun logOverloads_CoverAllSignatures() {
        // Arrange
        val throwable = IllegalStateException("failure")

        fun verify(
            priority: LogLevel,
            message: String,
            expectedThrowable: Throwable?,
            log: () -> Unit
        ) {
            val before = recorder.entries.size
            log()
            assertEquals(before + 1, recorder.entries.size)
            assertEquals(
                LogEntry(priority, message, expectedThrowable),
                recorder.entries.last()
            )
        }

        // Act / Assert
        verify(LogLevel.VERBOSE, "v", null) { Logger.v(message = "v") }
        verify(LogLevel.VERBOSE, "", throwable) { Logger.v(throwable = throwable) }
        verify(LogLevel.VERBOSE, "v2", throwable) { Logger.v(throwable = throwable, message = "v2") }
        verify(LogLevel.VERBOSE, "", throwable) { Logger.v(throwable = throwable, message = null) }
        verify(LogLevel.VERBOSE, "v block", null) { Logger.v { "v block" } }
        verify(LogLevel.VERBOSE, "v block", throwable) { Logger.v(throwable) { "v block" } }

        verify(LogLevel.INFO, "i", null) { Logger.i(message = "i") }
        verify(LogLevel.INFO, "", throwable) { Logger.i(throwable = throwable) }
        verify(LogLevel.INFO, "i2", throwable) { Logger.i(throwable = throwable, message = "i2") }
        verify(LogLevel.INFO, "", throwable) { Logger.i(throwable = throwable, message = null) }
        verify(LogLevel.INFO, "i block", null) { Logger.i { "i block" } }
        verify(LogLevel.INFO, "i block", throwable) { Logger.i(throwable) { "i block" } }

        verify(LogLevel.DEBUG, "d", null) { Logger.d(message = "d") }
        verify(LogLevel.DEBUG, "", throwable) { Logger.d(throwable = throwable) }
        verify(LogLevel.DEBUG, "d2", throwable) { Logger.d(throwable = throwable, message = "d2") }
        verify(LogLevel.DEBUG, "", throwable) { Logger.d(throwable = throwable, message = null) }
        verify(LogLevel.DEBUG, "d block", null) { Logger.d { "d block" } }
        verify(LogLevel.DEBUG, "d block", throwable) { Logger.d(throwable) { "d block" } }

        verify(LogLevel.WARNING, "w", null) { Logger.w(message = "w") }
        verify(LogLevel.WARNING, "", throwable) { Logger.w(throwable = throwable) }
        verify(LogLevel.WARNING, "w2", throwable) { Logger.w(throwable = throwable, message = "w2") }
        verify(LogLevel.WARNING, "", throwable) { Logger.w(throwable = throwable, message = null) }
        verify(LogLevel.WARNING, "w block", null) { Logger.w { "w block" } }
        verify(LogLevel.WARNING, "w block", throwable) { Logger.w(throwable) { "w block" } }

        verify(LogLevel.ERROR, "e", null) { Logger.e(message = "e") }
        verify(LogLevel.ERROR, "", throwable) { Logger.e(throwable = throwable) }
        verify(LogLevel.ERROR, "e2", throwable) { Logger.e(throwable = throwable, message = "e2") }
        verify(LogLevel.ERROR, "", throwable) { Logger.e(throwable = throwable, message = null) }
        verify(LogLevel.ERROR, "e block", null) { Logger.e { "e block" } }
        verify(LogLevel.ERROR, "e block", throwable) { Logger.e(throwable) { "e block" } }

        verify(LogLevel.ASSERT, "wtf", null) { Logger.wtf(message = "wtf") }
        verify(LogLevel.ASSERT, "", throwable) { Logger.wtf(throwable = throwable) }
        verify(LogLevel.ASSERT, "wtf2", throwable) { Logger.wtf(throwable = throwable, message = "wtf2") }
        verify(LogLevel.ASSERT, "", throwable) { Logger.wtf(throwable = throwable, message = null) }
        verify(LogLevel.ASSERT, "wtf block", null) { Logger.wtf { "wtf block" } }
        verify(LogLevel.ASSERT, "wtf block", throwable) { Logger.wtf(throwable) { "wtf block" } }
    }

    /** Verifies that clearing removes installed loggers so later logs are not delivered. */
    @Test
    fun clear_RemovesInstalledLoggers() {
        // Arrange
        Logger.v("before")
        assertEquals(1, recorder.entries.size)

        // Act
        Logger.clear()
        Logger.i("after")

        // Assert
        assertEquals(1, recorder.entries.size)
        assertFalse(Napier.isEnable(LogLevel.INFO, null))
    }

    /** Verifies that enabling debugging installs a Napier logger. */
    @Test
    fun enableDebugging_InstallsLogger() {
        // Arrange
        Logger.clear()
        assertFalse(Napier.isEnable(LogLevel.INFO, null))

        // Act
        Logger.enableDebugging()

        // Assert
        assertTrue(Napier.isEnable(LogLevel.INFO, null))
    }
}
