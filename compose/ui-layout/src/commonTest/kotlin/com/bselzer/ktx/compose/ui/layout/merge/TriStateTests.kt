package com.bselzer.ktx.compose.ui.layout.merge

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TriStateTests {
    /** Verifies that only TRUE converts to a true boolean. */
    @Test
    fun toBoolean_ConvertsOnlyTrueState() {
        // Act / Assert
        assertTrue(TriState.TRUE.toBoolean())
        assertFalse(TriState.FALSE.toBoolean())
        assertFalse(TriState.DEFAULT.toBoolean())
    }

    /** Verifies the nullable boolean to tri-state conversion. */
    @Test
    fun toTriState_ConvertsBooleanValues() {
        // Act / Assert
        assertEquals(TriState.DEFAULT, (null as Boolean?).toTriState())
        assertEquals(TriState.FALSE, false.toTriState())
        assertEquals(TriState.TRUE, true.toTriState())
    }
}
