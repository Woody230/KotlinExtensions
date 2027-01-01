import com.bselzer.ktx.function.objects.toBits
import com.bselzer.ktx.function.objects.toBoolean
import com.bselzer.ktx.function.objects.toByte
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ByteTests
{
    @Test
    fun byteToBits()
    {
        // Arrange
        val input: Byte = 187.toByte()

        // Act
        val output = input.toBits()

        // Assert
        assertContentEquals(listOf(true, false, true, true, true, false, true, true), output)
    }

    @Test
    fun bitsToByte()
    {
        // Arrange
        val input = listOf(true, false, true, true, true, false, true, true)

        // Act
        val output = input.toByte()

        // Assert
        assertEquals(187.toByte(), output)
    }

    /** Verifies that boolean values convert to bytes and back. */
    @Test
    fun booleanByteConversions()
    {
        // Act / Assert
        assertEquals(1.toByte(), true.toByte())
        assertEquals(0.toByte(), false.toByte())
        assertTrue(1.toByte().toBoolean())
        assertFalse(0.toByte().toBoolean())
    }

    /** Verifies that boolean arrays convert to bytes. */
    @Test
    fun booleanArrayToByte()
    {
        // Arrange
        val bits = booleanArrayOf(true, false, true, true, true, false, true, true)

        // Act
        val output = bits.toByte()

        // Assert
        assertEquals(187.toByte(), output)
    }
}