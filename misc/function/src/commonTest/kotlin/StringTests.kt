import com.bselzer.ktx.function.objects.capitalize
import com.bselzer.ktx.function.objects.decodeBase64
import com.bselzer.ktx.function.objects.encodeBase64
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

    /** Verifies that leading and trailing underscores become surrounding spaces. */
    @Test
    fun leadingAndTrailingUnderscoresToUserFriendly()
    {
        // Act
        val result = "_PHRASE_WITH_UNDERSCORES_".userFriendly()

        // Assert
        assertEquals(" Phrase With Underscores ", result)
    }

    /** Verifies that repeated underscores become repeated spaces. */
    @Test
    fun repeatedUnderscoresToUserFriendly()
    {
        // Act
        val result = "PHRASE__WITH___UNDERSCORES".userFriendly()

        // Assert
        assertEquals("Phrase  With   Underscores", result)
    }

    /** Verifies that leading and trailing spaces are preserved. */
    @Test
    fun leadingAndTrailingSpacesToUserFriendly()
    {
        // Act
        val result = "  PHRASE  ".userFriendly()

        // Assert
        assertEquals("  Phrase  ", result)
    }

    /** Verifies that repeated spaces are preserved between words. */
    @Test
    fun repeatedSpacesToUserFriendly()
    {
        // Act
        val result = "PHRASE   SPLIT   BY   SPACES".userFriendly()

        // Assert
        assertEquals("Phrase   Split   By   Spaces", result)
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

    /** Verifies that capitalization converts lowercase and leaves uppercase input unchanged. */
    @Test
    fun capitalize_HandlesLowercaseAndUppercase()
    {
        // Act / Assert
        assertEquals("Hello", "hello".capitalize())
        assertEquals("Hello", "Hello".capitalize())
    }

    /** Verifies that strings round trip through base64. */
    @Test
    fun base64_RoundTrips()
    {
        // Act
        val encoded = "Hello".encodeBase64()
        val decoded = encoded.decodeBase64()

        // Assert
        assertEquals("SGVsbG8=", encoded)
        assertEquals("Hello", decoded)
    }
}