package com.bselzer.ktx.serialization.context

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class JsonExtensionsTests {
    @Serializable
    private enum class SampleEnum {
        ALPHA,
        BETA
    }

    /** Verifies the element type checks and primitive number conversion. */
    @Test
    fun elementTypeConversions_ReturnTypedValuesOrNull() {
        // Arrange
        val primitive = JsonPrimitive("text")
        val jsonObject = buildJsonObject { put("key", JsonPrimitive("value")) }
        val jsonArray = buildJsonArray { add(JsonPrimitive(1)) }

        // Act / Assert
        assertEquals(primitive, primitive.toPrimitiveOrNull())
        assertNull(jsonObject.toPrimitiveOrNull())
        assertEquals(jsonObject, jsonObject.toObjectOrNull())
        assertNull(primitive.toObjectOrNull())
        assertEquals(jsonArray, jsonArray.toArrayOrNull())
        assertNull(primitive.toArrayOrNull())
        assertEquals(42L, JsonPrimitive("42").toNumberOrNull())
        assertEquals(1.5, JsonPrimitive("1.5").toNumberOrNull())
        assertNull(JsonPrimitive("invalid").toNumberOrNull())
    }

    /** Verifies that primitive element conversions handle valid and invalid content. */
    @Test
    fun elementContentConversions_HandleValidAndInvalidValues() {
        // Arrange
        val element: JsonElement = JsonPrimitive("hello")
        val jsonObject: JsonElement = buildJsonObject { put("key", JsonPrimitive("value")) }

        // Act / Assert
        assertEquals("hello", element.toContent())
        assertEquals("hello", element.toContentOrNull())
        assertEquals(7, JsonPrimitive(7).toInt())
        assertEquals(7, JsonPrimitive(7).toIntOrNull())
        assertEquals(7L, JsonPrimitive(7).toLong())
        assertEquals(7L, JsonPrimitive(7).toLongOrNull())
        assertEquals(1.5f, JsonPrimitive(1.5f).toFloat())
        assertEquals(1.5f, JsonPrimitive(1.5f).toFloatOrNull())
        assertEquals(2.5, JsonPrimitive(2.5).toDouble())
        assertEquals(2.5, JsonPrimitive(2.5).toDoubleOrNull())
        assertEquals(true, JsonPrimitive(true).toBoolean())
        assertEquals(true, JsonPrimitive(true).toBooleanOrNull())
        assertEquals(false, JsonPrimitive(false).toBooleanOrNull())
        assertEquals(42L, JsonPrimitive("42").toNumberOrNull())
        assertNull(JsonPrimitive("invalid").toIntOrNull())
        assertNull(JsonPrimitive("invalid").toLongOrNull())
        assertNull(JsonPrimitive("invalid").toFloatOrNull())
        assertNull(JsonPrimitive("invalid").toDoubleOrNull())
        assertNull(JsonPrimitive("invalid").toBooleanOrNull())
        assertNull(jsonObject.toContentOrNull())
        assertNull(jsonObject.toIntOrNull())
        assertNull(jsonObject.toLongOrNull())
        assertNull(jsonObject.toFloatOrNull())
        assertNull(jsonObject.toDoubleOrNull())
        assertNull(jsonObject.toBooleanOrNull())
        assertNull(jsonObject.toNumberOrNull())
    }

    /** Verifies that object getters read valid values and return null for missing or invalid values. */
    @Test
    fun objectGetters_HandleValidMissingAndInvalidValues() {
        // Arrange
        val jsonObject = buildJsonObject {
            put("content", JsonPrimitive("hello"))
            put("int", JsonPrimitive(7))
            put("long", JsonPrimitive(9L))
            put("float", JsonPrimitive(1.5f))
            put("double", JsonPrimitive(2.5))
            put("true", JsonPrimitive(true))
            put("false", JsonPrimitive(false))
            put("invalid", JsonPrimitive("invalid"))
            put("null", JsonNull)
            put("enum", JsonPrimitive("ALPHA"))
            put("invalidEnum", JsonPrimitive("INVALID"))
        }

        // Act / Assert
        assertEquals("hello", jsonObject.getContent("content"))
        assertEquals("hello", jsonObject.getContentOrNull("content"))
        assertEquals("7", jsonObject.getContentOrNull("int"))
        assertNull(jsonObject.getContentOrNull("missing"))
        assertNull(jsonObject.getContentOrNull("null"))
        assertEquals(7, jsonObject.getInt("int"))
        assertEquals(7, jsonObject.getIntOrNull("int"))
        assertNull(jsonObject.getIntOrNull("invalid"))
        assertNull(jsonObject.getIntOrNull("missing"))
        assertEquals(9L, jsonObject.getLong("long"))
        assertEquals(9L, jsonObject.getLongOrNull("long"))
        assertNull(jsonObject.getLongOrNull("invalid"))
        assertEquals(1.5f, jsonObject.getFloat("float"))
        assertEquals(1.5f, jsonObject.getFloatOrNull("float"))
        assertNull(jsonObject.getFloatOrNull("invalid"))
        assertEquals(2.5, jsonObject.getDouble("double"))
        assertEquals(2.5, jsonObject.getDoubleOrNull("double"))
        assertNull(jsonObject.getDoubleOrNull("invalid"))
        assertEquals(true, jsonObject.getBoolean("true"))
        assertEquals(false, jsonObject.getBoolean("false"))
        assertEquals(true, jsonObject.getBooleanOrNull("true"))
        assertNull(jsonObject.getBooleanOrNull("invalid"))
        assertEquals(true, jsonObject.getBooleanOrFalse("true"))
        assertEquals(false, jsonObject.getBooleanOrFalse("false"))
        assertEquals(false, jsonObject.getBooleanOrFalse("invalid"))
        assertEquals(false, jsonObject.getBooleanOrFalse("missing"))
        assertEquals(7L, jsonObject.getNumberOrNull("int"))
        assertNull(jsonObject.getNumberOrNull("invalid"))
        assertNull(jsonObject.getNumberOrNull("missing"))
        assertEquals(SampleEnum.ALPHA, jsonObject.getEnum<SampleEnum>("enum"))
        assertEquals(SampleEnum.ALPHA, jsonObject.getEnumOrNull<SampleEnum>("enum"))
        assertNull(jsonObject.getEnumOrNull<SampleEnum>("invalidEnum"))
        assertNull(jsonObject.getEnumOrNull<SampleEnum>("missing"))
    }

    /** Verifies that enum element conversions decode valid values and return null for invalid values. */
    @Test
    fun elementEnumConversions_HandleValidAndInvalidValues() {
        // Arrange
        val valid: JsonElement = JsonPrimitive("BETA")
        val invalid: JsonElement = JsonPrimitive("INVALID")
        val notPrimitive: JsonElement = buildJsonObject { put("key", JsonPrimitive("value")) }

        // Act / Assert
        assertEquals(SampleEnum.BETA, valid.toEnum<SampleEnum>())
        assertEquals(SampleEnum.BETA, valid.toEnumOrNull<SampleEnum>())
        assertNull(invalid.toEnumOrNull<SampleEnum>())
        assertNull(notPrimitive.toEnumOrNull<SampleEnum>())
    }

    /** Verifies that array conversions map typed and content lists. */
    @Test
    fun arrayConversions_ReturnTypedLists() {
        // Arrange
        val intArray = buildJsonArray {
            add(JsonPrimitive(1))
            add(JsonPrimitive(2))
        }
        val intElement: JsonElement = intArray
        val boolArray = buildJsonArray {
            add(JsonPrimitive(true))
            add(JsonPrimitive(false))
        }
        val boolElement: JsonElement = boolArray
        val enumArray = buildJsonArray {
            add(JsonPrimitive("ALPHA"))
            add(JsonPrimitive("BETA"))
        }
        val enumElement: JsonElement = enumArray

        // Act / Assert
        assertEquals(listOf("1", "2"), intArray.toContentList())
        assertEquals(listOf(1, 2), intArray.toIntList())
        assertEquals(listOf(1L, 2L), intArray.toLongList())
        assertEquals(listOf(1f, 2f), intArray.toFloatList())
        assertEquals(listOf(1.0, 2.0), intArray.toDoubleList())
        assertEquals(listOf("1", "2"), intArray.toList { it.toContent() })
        assertEquals(listOf(true, false), boolArray.toBooleanList())
        assertEquals(listOf(SampleEnum.ALPHA, SampleEnum.BETA), enumArray.toEnumList<SampleEnum>())
        assertEquals(listOf("1", "2"), intElement.toContentList())
        assertEquals(listOf(1, 2), intElement.toIntList())
        assertEquals(listOf(1L, 2L), intElement.toLongList())
        assertEquals(listOf(1f, 2f), intElement.toFloatList())
        assertEquals(listOf(1.0, 2.0), intElement.toDoubleList())
        assertEquals(listOf(true, false), boolElement.toBooleanList())
        assertEquals(listOf(SampleEnum.ALPHA, SampleEnum.BETA), enumElement.toEnumList<SampleEnum>())
    }

    /** Verifies that object map conversions map typed and content maps. */
    @Test
    fun mapConversions_ReturnTypedMaps() {
        // Arrange
        val contentObject = buildJsonObject {
            put("a", JsonPrimitive("one"))
            put("b", JsonPrimitive("two"))
        }
        val contentElement: JsonElement = contentObject
        val numberObject = buildJsonObject {
            put("a", JsonPrimitive(1))
            put("b", JsonPrimitive(2))
        }
        val numberElement: JsonElement = numberObject
        val boolObject = buildJsonObject {
            put("a", JsonPrimitive(true))
            put("b", JsonPrimitive(false))
        }
        val boolElement: JsonElement = boolObject
        val enumObject = buildJsonObject {
            put("a", JsonPrimitive("ALPHA"))
            put("b", JsonPrimitive("BETA"))
        }
        val enumElement: JsonElement = enumObject

        // Act / Assert
        assertEquals(mapOf("a" to "one", "b" to "two"), contentObject.toContentMap())
        assertEquals(mapOf("a" to "one", "b" to "two"), contentElement.toContentMap())
        assertEquals(mapOf("a" to 1, "b" to 2), numberObject.toIntMap())
        assertEquals(mapOf("a" to 1, "b" to 2), numberElement.toIntMap())
        assertEquals(mapOf("a" to 1L, "b" to 2L), numberObject.toLongMap())
        assertEquals(mapOf("a" to 1L, "b" to 2L), numberElement.toLongMap())
        assertEquals(mapOf("a" to 1f, "b" to 2f), numberObject.toFloatMap())
        assertEquals(mapOf("a" to 1f, "b" to 2f), numberElement.toFloatMap())
        assertEquals(mapOf("a" to 1.0, "b" to 2.0), numberObject.toDoubleMap())
        assertEquals(mapOf("a" to 1.0, "b" to 2.0), numberElement.toDoubleMap())
        assertEquals(mapOf("a" to true, "b" to false), boolObject.toBooleanMap())
        assertEquals(mapOf("a" to true, "b" to false), boolElement.toBooleanMap())
        assertEquals(
            mapOf("a" to SampleEnum.ALPHA, "b" to SampleEnum.BETA),
            enumObject.toEnumMap<SampleEnum>()
        )
        assertEquals(
            mapOf("a" to SampleEnum.ALPHA, "b" to SampleEnum.BETA),
            enumElement.toEnumMap<SampleEnum>()
        )
        assertEquals(
            mapOf("a" to 1, "b" to 2),
            numberObject.toMap { it.toInt() }
        )
    }

    /** Verifies that list and map getters return values or empty collections for missing/invalid data. */
    @Test
    fun getters_ReturnValuesOrEmptyCollections() {
        // Arrange
        val jsonObject = buildJsonObject {
            put("ints", buildJsonArray {
                add(JsonPrimitive(1))
                add(JsonPrimitive("invalid"))
                add(JsonPrimitive(3))
            })
            put("longs", buildJsonArray {
                add(JsonPrimitive(1))
                add(JsonPrimitive(2))
            })
            put("floats", buildJsonArray {
                add(JsonPrimitive(1.5f))
                add(JsonPrimitive(2.5f))
            })
            put("doubles", buildJsonArray {
                add(JsonPrimitive(1.5))
                add(JsonPrimitive(2.5))
            })
            put("booleans", buildJsonArray {
                add(JsonPrimitive(true))
                add(JsonPrimitive(false))
            })
            put("enums", buildJsonArray {
                add(JsonPrimitive("ALPHA"))
                add(JsonPrimitive("BETA"))
            })
            put("objects", buildJsonArray {
                add(buildJsonObject { put("x", JsonPrimitive(1)) })
                add(JsonPrimitive("invalid"))
                add(buildJsonObject { put("x", JsonPrimitive(3)) })
            })
            put("intMap", buildJsonObject {
                put("a", JsonPrimitive(1))
                put("b", JsonPrimitive("invalid"))
                put("c", JsonPrimitive(3))
            })
            put("longMap", buildJsonObject {
                put("a", JsonPrimitive(1))
                put("b", JsonPrimitive(2))
            })
            put("floatMap", buildJsonObject {
                put("a", JsonPrimitive(1.5f))
                put("b", JsonPrimitive(2.5f))
            })
            put("doubleMap", buildJsonObject {
                put("a", JsonPrimitive(1.5))
                put("b", JsonPrimitive(2.5))
            })
            put("boolMap", buildJsonObject {
                put("a", JsonPrimitive(true))
                put("b", JsonPrimitive(false))
            })
            put("enumMap", buildJsonObject {
                put("a", JsonPrimitive("ALPHA"))
                put("b", JsonPrimitive("BETA"))
            })
            put("objectMap", buildJsonObject {
                put("a", buildJsonObject { put("x", JsonPrimitive(1)) })
                put("b", JsonPrimitive("invalid"))
                put("c", buildJsonObject { put("x", JsonPrimitive(3)) })
            })
            put("object", buildJsonObject { put("x", JsonPrimitive(7)) })
            put("element", JsonPrimitive(5))
            put("notArray", JsonPrimitive("invalid"))
            put("notObject", JsonPrimitive("invalid"))
        }

        // Act / Assert
        assertEquals(listOf(1, 3), jsonObject.getIntListOrEmpty("ints"))
        assertEquals(listOf("1", "invalid", "3"), jsonObject.getContentListOrEmpty("ints"))
        assertEquals(listOf(1L, 2L), jsonObject.getLongListOrEmpty("longs"))
        assertEquals(listOf(1.5f, 2.5f), jsonObject.getFloatListOrEmpty("floats"))
        assertEquals(listOf(1.5, 2.5), jsonObject.getDoubleListOrEmpty("doubles"))
        assertEquals(listOf(true, false), jsonObject.getBooleanListOrEmpty("booleans"))
        assertEquals(listOf(SampleEnum.ALPHA, SampleEnum.BETA), jsonObject.getEnumListOrEmpty("enums"))
        assertEquals(emptyList(), jsonObject.getIntListOrEmpty("missing"))
        assertEquals(emptyList(), jsonObject.getIntListOrEmpty("notArray"))
        assertEquals(listOf(1, 3), jsonObject.getListOrEmpty("ints") { it.toIntOrNull() })
        assertEquals(mapOf("a" to 1, "c" to 3), jsonObject.getIntMapOrEmpty("intMap"))
        assertEquals(mapOf("a" to 1L, "b" to 2L), jsonObject.getLongMapOrEmpty("longMap"))
        assertEquals(mapOf("a" to 1.5f, "b" to 2.5f), jsonObject.getFloatMapOrEmpty("floatMap"))
        assertEquals(mapOf("a" to 1.5, "b" to 2.5), jsonObject.getDoubleMapOrEmpty("doubleMap"))
        assertEquals(mapOf("a" to true, "b" to false), jsonObject.getBooleanMapOrEmpty("boolMap"))
        assertEquals(
            mapOf("a" to "1", "b" to "invalid", "c" to "3"),
            jsonObject.getContentMapOrEmpty("intMap")
        )
        assertEquals(
            mapOf("a" to SampleEnum.ALPHA, "b" to SampleEnum.BETA),
            jsonObject.getEnumMapOrEmpty("enumMap")
        )
        assertEquals(emptyMap(), jsonObject.getIntMapOrEmpty("missing"))
        assertEquals(
            mapOf("a" to 1, "c" to 3),
            jsonObject.getMapOrEmpty("intMap") { it.toIntOrNull() }
        )
        assertEquals(7, jsonObject.getObject("object") { it.getInt("x") })
        assertEquals(7, jsonObject.getObjectOrNull("object") { it.getInt("x") })
        assertNull(jsonObject.getObjectOrNull("element") { it.getInt("x") })
        assertNull(jsonObject.getObjectOrNull("missing") { it.getInt("x") })
        assertNull(jsonObject.getObjectOrNull<Int>("object") { null })
        assertEquals(5, jsonObject.getElement("element") { it.toInt() })
        assertEquals(5, jsonObject.getElementOrNull("element") { it.toInt() })
        assertNull(jsonObject.getElementOrNull("missing") { it.toInt() })
        assertEquals(
            mapOf("a" to 1, "c" to 3),
            jsonObject.getObjectMapOrEmpty("objectMap") { it.getInt("x") }
        )
        assertEquals(emptyMap(), jsonObject.getObjectMapOrEmpty("missing") { it.getInt("x") })
        assertEquals(
            listOf(1, 3),
            jsonObject.getObjectListOrEmpty("objects") { it.getInt("x") }
        )
        assertEquals(emptyList(), jsonObject.getObjectListOrEmpty("missing") { it.getInt("x") })
    }
}
