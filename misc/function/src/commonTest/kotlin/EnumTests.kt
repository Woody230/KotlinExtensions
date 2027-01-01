import com.bselzer.ktx.function.objects.enumValue
import com.bselzer.ktx.function.objects.enumValueOrNull
import com.bselzer.ktx.function.objects.isOneOf
import com.bselzer.ktx.function.objects.userFriendly
import com.bselzer.ktx.function.objects.validEnumValues
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class EnumTests
{
    private enum class TestEnum
    {
        A,
        B,
        C
    }

    @Test
    fun map_StringToEnum()
    {
        // Arrange
        val map1 = mapOf("C" to 3, "B" to 2, "E" to 5, "D" to 4, "A" to 1, "F" to 6)
        val map2 = mapOf("A" to "4", "C" to "7")

        // Act
        val output1 = map1.validEnumValues<TestEnum, Int>()
        val output2 = map2.validEnumValues<TestEnum, String>()

        // Assert
        assertEquals(3, output1.count())
        assertEquals(1, output1[TestEnum.A])
        assertEquals(2, output1[TestEnum.B])
        assertEquals(3, output1[TestEnum.C])

        assertEquals(2, output2.count())
        assertEquals("4", output2[TestEnum.A])
        assertEquals("7", output2[TestEnum.C])
    }

    /** Verifies that enum user friendly conversion preserves names. */
    @Test
    fun userFriendly_ConvertsName()
    {
        // Act / Assert
        assertEquals("A", TestEnum.A.userFriendly())
    }

    /** Verifies that null and enum membership checks work. */
    @Test
    fun isOneOf_ChecksMembership()
    {
        // Arrange
        val value: TestEnum? = TestEnum.A
        val missing: TestEnum? = null

        // Act / Assert
        assertTrue(value.isOneOf(TestEnum.A, TestEnum.B))
        assertFalse(value.isOneOf(TestEnum.B, TestEnum.C))
        assertFalse(missing.isOneOf(TestEnum.A))
    }

    /** Verifies that string enum conversions handle valid and invalid values. */
    @Test
    fun stringEnumConversions()
    {
        // Act / Assert
        assertEquals(TestEnum.B, "B".enumValue<TestEnum>())
        assertEquals(TestEnum.B, "B".enumValueOrNull<TestEnum>())
        assertNull("INVALID".enumValueOrNull<TestEnum>())
    }

    /** Verifies that collections of strings convert to valid enum values. */
    @Test
    fun collectionValidEnumValues_FiltersInvalidValues()
    {
        // Act
        val result = listOf("A", "INVALID", "C", null).validEnumValues<TestEnum>()

        // Assert
        assertEquals(listOf(TestEnum.A, TestEnum.C), result)
    }
}