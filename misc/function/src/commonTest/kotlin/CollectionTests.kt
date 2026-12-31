import com.bselzer.ktx.function.collection.addTo
import com.bselzer.ktx.function.collection.buildArray
import com.bselzer.ktx.function.collection.exactSize
import com.bselzer.ktx.function.collection.fill
import com.bselzer.ktx.function.collection.isOneOf
import com.bselzer.ktx.function.collection.plusElementIf
import com.bselzer.ktx.function.collection.pushAll
import com.bselzer.ktx.function.collection.putInto
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CollectionTests {
    /** Verifies that an item is one of the provided values. */
    @Test
    fun isOneOf_WithMatchingValue_ReturnsTrue() {
        // Act / Assert
        assertTrue("Foo".isOneOf("Bar", "Foo", null))
        assertFalse("Bar".isOneOf("Foo", "Fizz"))
    }

    /** Verifies that a nullable receiver is never one of the provided values. */
    @Test
    fun isOneOf_WithNullReceiver_ReturnsFalse() {
        // Arrange
        val value: String? = null

        // Act
        val result = value.isOneOf("Foo", null)

        // Assert
        assertFalse(result)
    }

    /** Verifies that an array is built from the builder block. */
    @Test
    fun buildArray_BuildsElements() {
        // Act
        val result = buildArray { add("Foo"); add("Bar") }

        // Assert
        assertContentEquals(arrayOf("Foo", "Bar"), result)
    }

    /** Verifies that an element is only added when the condition passes. */
    @Test
    fun plusElementIf_WithCondition() {
        // Arrange
        val collection = listOf("Foo")

        // Act
        val added = collection.plusElementIf("Bar") { startsWith("B") }
        val skipped = collection.plusElementIf("Baz") { startsWith("F") }

        // Assert
        assertEquals(listOf("Foo", "Bar"), added)
        assertEquals(listOf("Foo"), skipped)
    }

    /** Verifies that a collection is filled to the requested capacity. */
    @Test
    fun fill_AddsMissingElements() {
        // Arrange
        var next = 0
        val collection = listOf("Foo")

        // Act
        val result = collection.fill(capacity = 3) { "Item${next++}" }

        // Assert
        assertEquals(listOf("Foo", "Item0", "Item1"), result)
    }

    /** Verifies that filling a collection at or above capacity keeps it unchanged. */
    @Test
    fun fill_WithEnoughElements_KeepsElements() {
        // Act
        val result = listOf("Foo", "Bar").fill(capacity = 1) { "Baz" }

        // Assert
        assertEquals(listOf("Foo", "Bar"), result)
    }

    /** Verifies that an element is added to a mutable collection. */
    @Test
    fun addTo_AddsElement() {
        // Arrange
        val collection = mutableListOf("Foo")

        // Act
        val result = "Bar".addTo(collection)

        // Assert
        assertTrue(result)
        assertEquals(listOf("Foo", "Bar"), collection)
    }

    /** Verifies that map entries are copied into another map. */
    @Test
    fun putInto_CopiesEntries() {
        // Arrange
        val source = mapOf("a" to 1, "b" to 2)
        val target = mutableMapOf("c" to 3)

        // Act
        source.putInto(target)

        // Assert
        assertEquals(mapOf("c" to 3, "a" to 1, "b" to 2), target)
    }

    /** Verifies that pushAll inserts items at the start in order. */
    @Test
    fun pushAll_InsertsAtStart() {
        // Arrange
        val list = mutableListOf("Foo", "Bar")

        // Act
        list.pushAll(listOf("Fizz", "Buzz"))

        // Assert
        assertEquals(listOf("Fizz", "Buzz", "Foo", "Bar"), list)
    }

    /** Verifies that exactSize truncates or fills a list as needed. */
    @Test
    fun exactSize_AdjustsList() {
        // Arrange
        val list = listOf(1, 2, 3)

        // Act / Assert
        assertEquals(list, list.exactSize(3) { 0 })
        assertEquals(listOf(1, 2), list.exactSize(2) { 0 })
        assertEquals(listOf(1, 2, 3, 0, 0), list.exactSize(5) { 0 })
    }
}
