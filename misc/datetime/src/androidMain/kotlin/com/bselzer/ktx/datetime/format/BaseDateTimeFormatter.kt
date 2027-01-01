package com.bselzer.ktx.datetime.format

import kotlin.time.Instant
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toJavaLocalDateTime
import kotlinx.datetime.toJavaZoneId
import kotlinx.datetime.toLocalDateTime

abstract class BaseDateTimeFormatter : DateTimeFormatter {
    protected abstract val formatter: java.time.format.DateTimeFormatter

    override fun format(instant: Instant): String {
        val timeZone = TimeZone.currentSystemDefault()
        val dateTime = instant.toLocalDateTime(timeZone).toJavaLocalDateTime().atZone(timeZone.toJavaZoneId())
        return formatter.format(dateTime)
    }
}