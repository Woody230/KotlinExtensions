package com.bselzer.ktx.client

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GenericTypeInfoTests {
    /** Verifies that a simple generic type info has a displayable string. */
    @Test
    fun genericTypeInfo_SimpleType() {
        // Act
        val info = genericTypeInfo<String>()
        val display = info.toDisplayableString().toString()

        // Assert
        assertTrue(display.isNotBlank())
        assertEquals(info.value.toString(), info.toString())
    }

    /** Verifies that a parameterized generic type info has a displayable string. */
    @Test
    fun genericTypeInfo_ParameterizedType() {
        // Act
        val info = genericTypeInfo<List<Int>>()
        val display = info.toDisplayableString().toString()

        // Assert
        assertTrue(display.contains("List"))
        assertTrue(display.contains("Int"))
    }
}
