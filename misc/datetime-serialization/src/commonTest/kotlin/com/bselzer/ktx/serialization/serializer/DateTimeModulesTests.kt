package com.bselzer.ktx.serialization.serializer

import kotlin.time.Duration
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertNotNull

class DateTimeModulesTests {
    /** Verifies that the combined module resolves the lenient duration serializer. */
    @Test
    fun all_WithDuration_ResolvesLenientSerializer() {
        // Act
        val serializer = DateTimeModules.ALL.getContextual(Duration::class)

        // Assert
        val resolved = assertNotNull(serializer)
        assertIs<LenientDurationSerializer>(resolved)
        assertEquals(LenientDurationSerializer().descriptor, resolved.descriptor)
    }
}
