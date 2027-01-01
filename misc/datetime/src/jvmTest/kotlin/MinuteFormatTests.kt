import com.bselzer.ktx.datetime.format.minuteFormat
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.hours
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds

class MinuteFormatTests {
    /** Verifies that zero formats as zero minutes and seconds. */
    @Test
    fun zero() {
        // Act / Assert
        assertEquals("0:00", 0.seconds.minuteFormat())
    }

    /** Verifies that seconds are padded and included in the output. */
    @Test
    fun seconds() {
        // Act / Assert
        assertEquals("0:05", 5.seconds.minuteFormat())
        assertEquals("0:59", 59.seconds.minuteFormat())
    }

    /** Verifies that minutes and seconds format together. */
    @Test
    fun minutes() {
        // Act / Assert
        assertEquals("1:00", 1.minutes.minuteFormat())
        assertEquals("1:05", (1.minutes + 5.seconds).minuteFormat())
        assertEquals("60:00", 1.hours.minuteFormat())
    }

    /** Verifies that partial seconds are truncated. */
    @Test
    fun partialSeconds() {
        // Act / Assert
        assertEquals("0:01", 1.9.seconds.minuteFormat())
    }
}
