import com.bselzer.ktx.function.objects.userFriendly
import kotlin.test.Test
import kotlin.test.assertEquals

class StringTests
{
    @Test
    fun stringToUserFriendly()
    {
        // Arrange
        val input = "PHRASE_SPLIT_BY_UNDERSCORE"
        val expected = "Phrase Split By Underscore"

        // Act
        val result = input.userFriendly()

        // Assert
        assertEquals(result, expected)
    }

    /** Verifies that an empty string converts without throwing. */
    @Test
    fun emptyStringToUserFriendly()
    {
        // Act
        val result = "".userFriendly()

        // Assert
        assertEquals("", result)
    }

    /** Verifies that a blank string converts without throwing. */
    @Test
    fun blankStringToUserFriendly()
    {
        // Act
        val result = "   ".userFriendly()

        // Assert
        assertEquals("", result)
    }

    /** Verifies that an underscore-only string converts without throwing. */
    @Test
    fun underscoreStringToUserFriendly()
    {
        // Act
        val result = "_".userFriendly()

        // Assert
        assertEquals("", result)
    }

    @Test
    fun classToUserFriendly()
    {
        // Arrange
        val input = this::class
        val expected = "String Tests"

        // Act
        val result = input.userFriendly()

        // Assert
        assertEquals(result, expected)
    }
}