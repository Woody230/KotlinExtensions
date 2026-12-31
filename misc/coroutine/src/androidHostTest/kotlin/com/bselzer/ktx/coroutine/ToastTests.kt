package com.bselzer.ktx.coroutine

import android.content.Context
import android.widget.Toast
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.runner.RunWith
import org.robolectric.shadows.ShadowToast
import kotlin.coroutines.CoroutineContext
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(AndroidJUnit4::class)
class ToastTests {
    private val mainDispatcher = RecordingDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(mainDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    /** Verifies that the toast is shown on the main dispatcher with its text and duration. */
    @Test
    fun showToast_OnMainDispatcher_ShowsToast() = runTest {
        // Arrange
        val context = ApplicationProvider.getApplicationContext<Context>()

        // Act
        showToast(context, "Hello", Toast.LENGTH_LONG)

        // Assert
        val toast = assertNotNull(ShadowToast.getLatestToast())
        assertEquals("Hello", ShadowToast.getTextOfLatestToast())
        assertEquals(Toast.LENGTH_LONG, toast.duration)
        assertEquals(1, mainDispatcher.dispatchCount)
    }

    /** Verifies that the short duration is forwarded to the toast. */
    @Test
    fun showToast_WithShortDuration_ForwardsDuration() = runTest {
        // Arrange
        val context = ApplicationProvider.getApplicationContext<Context>()

        // Act
        showToast(context, "Bye", Toast.LENGTH_SHORT)

        // Assert
        assertEquals("Bye", ShadowToast.getTextOfLatestToast())
        assertEquals(Toast.LENGTH_SHORT, ShadowToast.getLatestToast().duration)
        assertEquals(1, mainDispatcher.dispatchCount)
    }

    private class RecordingDispatcher : CoroutineDispatcher() {
        var dispatchCount: Int = 0
            private set

        override fun dispatch(context: CoroutineContext, block: Runnable) {
            dispatchCount++
            block.run()
        }
    }
}
