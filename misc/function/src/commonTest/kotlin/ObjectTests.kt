import com.bselzer.ktx.function.objects.nullMerge
import com.bselzer.ktx.function.objects.safeMerge
import com.bselzer.ktx.function.objects.safeTake
import com.bselzer.ktx.function.objects.toBoolean
import com.bselzer.ktx.function.objects.toInt
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ObjectTests {
    /** Verifies boolean and int conversions. */
    @Test
    fun booleanConversions() {
        // Act / Assert
        assertEquals(1, true.toInt())
        assertEquals(0, false.toInt())
        assertTrue(1.toBoolean())
        assertTrue((-1).toBoolean())
        assertFalse(0.toBoolean())
        assertTrue(1.toByte().toBoolean())
        assertFalse(0.toByte().toBoolean())
    }

    /** Verifies safe merge favors the other value when it is not the default. */
    @Test
    fun safeMerge() {
        // Act / Assert
        assertEquals(2, 1.safeMerge(2, default = 0))
        assertEquals(1, 1.safeMerge(0, default = 0))
        assertEquals(2, 0.safeMerge(2, default = 0))
        assertEquals(0, 0.safeMerge(0, default = 0))
    }

    /** Verifies nullable merge favors the other value when non-null. */
    @Test
    fun nullMerge() {
        // Act / Assert
        assertEquals(1, 1.nullMerge(null))
        assertEquals(2, null.nullMerge(2))
        assertEquals(2, 1.nullMerge(2))
        assertNull(null.nullMerge(null))
    }

    /** Verifies safe take uses the receiver when it is not the default. */
    @Test
    fun safeTake() {
        // Act / Assert
        assertEquals(1, 1.safeTake(2, default = 0))
        assertEquals(2, 0.safeTake(2, default = 0))
    }
}
