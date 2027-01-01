package com.bselzer.ktx.coroutine.scope

import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds

class RepeatTests {
    /** Verifies that preRepeat executes the block before waiting for the interval. */
    @Test
    fun preRepeat_ExecutesBlockBeforeDelay() {
        runTest {
            // Arrange
            val calls = mutableListOf<Int>()
            val job = launch { preRepeat(1.seconds) { calls += calls.size } }
            testScheduler.runCurrent()

            // Act
            testScheduler.advanceTimeBy(1.seconds)
            testScheduler.runCurrent()

            // Assert
            assertEquals(listOf(0, 1), calls)

            job.cancelAndJoin()
        }
    }

    /** Verifies that postRepeat waits for the interval before executing the block. */
    @Test
    fun postRepeat_ExecutesBlockAfterDelay() {
        runTest {
            // Arrange
            val calls = mutableListOf<Int>()
            val job = launch { postRepeat(1.seconds) { calls += calls.size } }
            testScheduler.runCurrent()

            // Assert
            assertEquals(emptyList(), calls)

            // Act
            testScheduler.advanceTimeBy(1.seconds)
            testScheduler.runCurrent()

            // Assert
            assertEquals(listOf(0), calls)

            job.cancelAndJoin()
        }
    }

    /** Verifies that repeated execution receives the scope receiver. */
    @Test
    fun preRepeat_ProvidesScopeReceiver() {
        runTest {
            // Arrange
            val calls = mutableListOf<Int>()
            val job = launch { preRepeat(2.seconds) { calls += calls.size } }
            testScheduler.runCurrent()

            // Act
            testScheduler.advanceTimeBy(4.seconds)
            testScheduler.runCurrent()

            // Assert
            assertEquals(listOf(0, 1, 2), calls)

            job.cancelAndJoin()
        }
    }
}
