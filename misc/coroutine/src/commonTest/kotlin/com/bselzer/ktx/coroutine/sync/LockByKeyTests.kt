package com.bselzer.ktx.coroutine.sync

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertFailsWith

class LockByKeyTests {
    /** Verifies that actions with the same key execute serially. */
    @Test
    fun withLock_WithSameKey_SerializesExecution() {
        runTest {
            // Arrange
            val lock = LockByKey<String>()
            val firstEntered = CompletableDeferred<Unit>()
            val releaseFirst = CompletableDeferred<Unit>()
            val events = mutableListOf<String>()

            val first = launch {
                lock.withLock(KEY) {
                    events += "first-start"
                    firstEntered.complete(Unit)
                    releaseFirst.await()
                    events += "first-end"
                }
            }
            firstEntered.await()

            // Act
            val second = launch {
                lock.withLock(KEY) {
                    events += "second"
                }
            }
            testScheduler.runCurrent()

            // Assert
            assertFalse(second.isCompleted)

            releaseFirst.complete(Unit)
            first.join()
            second.join()

            assertEquals(listOf("first-start", "first-end", "second"), events)
        }
    }

    /** Verifies that actions with different keys can execute concurrently. */
    @Test
    fun withLock_WithDifferentKeys_AllowsConcurrentExecution() {
        runTest {
            // Arrange
            val lock = LockByKey<String>()
            val firstEntered = CompletableDeferred<Unit>()
            val releaseFirst = CompletableDeferred<Unit>()
            val events = mutableListOf<String>()

            val first = launch {
                lock.withLock("first") {
                    events += "first-start"
                    firstEntered.complete(Unit)
                    releaseFirst.await()
                    events += "first-end"
                }
            }
            firstEntered.await()

            // Act
            val second = launch {
                lock.withLock("second") {
                    events += "second"
                }
            }
            testScheduler.runCurrent()

            // Assert
            assertEquals(listOf("first-start", "second"), events)

            releaseFirst.complete(Unit)
            first.join()
            second.join()

            assertEquals("first-end", events.last())
        }
    }

    /** Verifies that the action result is returned. */
    @Test
    fun withLock_ReturnsActionResult() {
        runTest {
            // Arrange
            val lock = LockByKey<String>()

            // Act
            val result = lock.withLock(KEY) { "result" }

            // Assert
            assertEquals("result", result)
        }
    }

    /** Verifies that an owner token is accepted for debugging. */
    @Test
    fun withLock_WithOwner_ReturnsActionResult() {
        runTest {
            // Arrange
            val lock = LockByKey<String>()

            // Act
            val result = lock.withLock(KEY, owner = "owner") { 5 }

            // Assert
            assertEquals(5, result)
        }
    }

    /** Verifies that a failure inside the action is propagated and the lock is released. */
    @Test
    fun withLock_WithThrowingAction_ReleasesLock() {
        runTest {
            // Arrange
            val lock = LockByKey<String>()

            // Act
            val exception = assertFailsWith<IllegalStateException> {
                lock.withLock(KEY) { error("failure") }
            }

            // Assert
            assertIs<IllegalStateException>(exception)
            assertEquals("ok", lock.withLock(KEY) { "ok" })
        }
    }

    private companion object {
        const val KEY = "key"
    }
}
