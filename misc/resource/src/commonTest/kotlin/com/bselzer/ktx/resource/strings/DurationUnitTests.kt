package com.bselzer.ktx.resource.strings

import com.bselzer.ktx.resource.KtxResources
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.DurationUnit

class DurationUnitTests {
    /** Verifies that every duration unit maps to its string resource. */
    @Test
    fun stringResource_MapsEveryUnit() {
        // Act / Assert
        assertEquals(KtxResources.strings.nanoseconds, DurationUnit.NANOSECONDS.stringResource())
        assertEquals(KtxResources.strings.microseconds, DurationUnit.MICROSECONDS.stringResource())
        assertEquals(KtxResources.strings.milliseconds, DurationUnit.MILLISECONDS.stringResource())
        assertEquals(KtxResources.strings.seconds, DurationUnit.SECONDS.stringResource())
        assertEquals(KtxResources.strings.minutes, DurationUnit.MINUTES.stringResource())
        assertEquals(KtxResources.strings.hours, DurationUnit.HOURS.stringResource())
        assertEquals(KtxResources.strings.days, DurationUnit.DAYS.stringResource())
    }
}
