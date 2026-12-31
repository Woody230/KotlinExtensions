package com.bselzer.ktx.comparator.userfriendly

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EnumComparatorTests {
    /** Verifies that enums compare by their user friendly names. */
    @Test
    fun compare_ComparesUserFriendlyNames() {
        // Arrange
        val comparator = EnumComparator<TestEnum>()

        // Act / Assert
        assertTrue(comparator.compare(TestEnum.ALPHA_ONE, TestEnum.BETA_TWO) < 0)
        assertTrue(comparator.compare(TestEnum.BETA_TWO, TestEnum.ALPHA_ONE) > 0)
        assertEquals(0, comparator.compare(TestEnum.ALPHA_ONE, TestEnum.ALPHA_ONE))
        assertTrue(comparator.compare(TestEnum.ALPHA_ONE, TestEnum.GAMMA) < 0)
    }

    private enum class TestEnum {
        GAMMA,
        BETA_TWO,
        ALPHA_ONE
    }
}
