package com.bselzer.ktx.datetime.format

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith
import java.util.Locale
import java.util.TimeZone
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.minutes
import kotlin.time.Duration.Companion.seconds
import kotlin.time.Instant

@RunWith(AndroidJUnit4::class)
class AndroidFormattersTests {
    private lateinit var timeZone: TimeZone
    private lateinit var locale: Locale

    @BeforeTest
    fun setup() {
        timeZone = TimeZone.getDefault()
        locale = Locale.getDefault()
    }

    @AfterTest
    fun tearDown() {
        TimeZone.setDefault(timeZone)
        Locale.setDefault(locale)
    }

    /** Verifies that the Android pattern formatter formats using the default time zone. */
    @Test
    fun patternDateTimeFormatter() {
        // Arrange
        TimeZone.setDefault(TimeZone.getTimeZone("Etc/GMT+12"))
        val instant = Instant.parse("2022-05-12T11:00:00.000Z")
        val formatter = PatternDateTimeFormatter("MM/dd/yyyy")

        // Act
        val result = formatter.format(instant)

        // Assert
        assertEquals("05/11/2022", result)
    }

    /** Verifies that the Android format style formatter uses the default locale and time zone. */
    @Test
    fun formatStyleDateTimeFormatter() {
        // Arrange
        Locale.setDefault(Locale.US)
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Dacca"))
        val instant = Instant.parse("2022-05-12T11:10:54.298Z")
        val formatter = FormatStyleDateTimeFormatter(FormatStyle.SHORT, FormatStyle.SHORT)

        // Act
        val result = formatter.format(instant)

        // Assert
        assertEquals("5/12/22, 5:10\u202FPM", result)
    }

    /** Verifies that the Android minute formatter formats minutes and seconds. */
    @Test
    fun minuteFormat() {
        // Act
        val result = (1.minutes + 5.seconds).minuteFormat()

        // Assert
        assertEquals("1:05", result)
    }
}
