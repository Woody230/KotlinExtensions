package com.bselzer.ktx.serialization.merge

import kotlin.test.Test
import kotlin.test.assertEquals

class MergeHandlingTests {
    /** Verifies the available array merge handling options. */
    @Test
    fun arrayMergeHandling_ExposesValues() {
        // Act / Assert
        assertEquals(
            listOf("CONCAT", "UNION", "REPLACE", "MERGE"),
            ArrayMergeHandling.values().map { it.name }
        )
    }

    /** Verifies the available null merge handling options. */
    @Test
    fun nullMergeHandling_ExposesValues() {
        // Act / Assert
        assertEquals(
            listOf("IGNORE", "MERGE"),
            NullMergeHandling.values().map { it.name }
        )
    }
}
