import com.bselzer.ktx.function.collection.to
import com.bselzer.ktx.function.collection.toExclusive
import kotlin.test.Test
import kotlin.test.assertEquals

class RangeTests {
    /** Verifies that ascending inclusive progressions include both endpoints. */
    @Test
    fun to_Ascending() {
        // Act
        val range = 1 to 4

        // Assert
        assertEquals(listOf(1, 2, 3, 4), range.toList())
    }

    /** Verifies that descending inclusive progressions include both endpoints. */
    @Test
    fun to_Descending() {
        // Act
        val range = 4 to 1

        // Assert
        assertEquals(listOf(4, 3, 2, 1), range.toList())
    }

    /** Verifies that equal endpoints produce a single value. */
    @Test
    fun to_EqualEndpoints() {
        // Act
        val range = 2 to 2

        // Assert
        assertEquals(listOf(2), range.toList())
    }

    /** Verifies that ascending exclusive progressions exclude the end. */
    @Test
    fun toExclusive_Ascending() {
        // Act
        val range = 1 toExclusive 4

        // Assert
        assertEquals(listOf(1, 2, 3), range.toList())
    }

    /** Verifies that descending exclusive progressions exclude the end. */
    @Test
    fun toExclusive_Descending() {
        // Act
        val range = 4 toExclusive 1

        // Assert
        assertEquals(listOf(4, 3, 2), range.toList())
    }

    /** Verifies that equal exclusive endpoints produce an empty progression. */
    @Test
    fun toExclusive_EqualEndpoints() {
        // Act
        val range = 2 toExclusive 2

        // Assert
        assertEquals(emptyList(), range.toList())
    }
}
