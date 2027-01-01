package com.bselzer.ktx.datetime.format

import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.datetime.TimeZone as DateTimeTimeZone
import kotlinx.datetime.toJavaLocalDateTime
import kotlinx.datetime.toJavaZoneId
import kotlinx.datetime.toLocalDateTime
import org.junit.runner.RunWith
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle as JavaFormatStyle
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

    /** Verifies every format style and date/time combination on Android. */
    @Test
    fun formatStyleCombinations() {
        // Arrange
        Locale.setDefault(Locale.US)
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"))
        val instant = Instant.parse("2022-05-12T11:10:54.298Z")
        val timeZone = DateTimeTimeZone.currentSystemDefault()
        val localDateTime = instant
            .toLocalDateTime(timeZone)
            .toJavaLocalDateTime()
            .atZone(timeZone.toJavaZoneId())

        // Act / Assert
        FormatStyle.values().forEach { style ->
            val javaStyle = JavaFormatStyle.valueOf(style.name)

            assertEquals(
                DateTimeFormatter.ofLocalizedDate(javaStyle).format(localDateTime),
                FormatStyleDateTimeFormatter(style, null).format(instant)
            )
            assertEquals(
                DateTimeFormatter.ofLocalizedTime(javaStyle).format(localDateTime),
                FormatStyleDateTimeFormatter(null, style).format(instant)
            )
            assertEquals(
                DateTimeFormatter.ofLocalizedDateTime(javaStyle, javaStyle).format(localDateTime),
                FormatStyleDateTimeFormatter(style, style).format(instant)
            )
        }

        assertEquals(
            DateTimeFormatter.ofLocalizedDateTime(JavaFormatStyle.FULL).format(localDateTime),
            FormatStyleDateTimeFormatter(null, null).format(instant)
        )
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
