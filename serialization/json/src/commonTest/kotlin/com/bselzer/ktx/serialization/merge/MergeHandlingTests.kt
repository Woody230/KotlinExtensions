package com.bselzer.ktx.serialization.merge

import com.bselzer.ktx.serialization.context.JsonContext
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlin.test.Test
import kotlin.test.assertEquals

class MergeHandlingTests {
    /** Verifies that default options merge arrays by index and ignore nulls. */
    @Test
    fun defaultOptions_MergeArraysAndIgnoreNulls() {
        // Arrange
        val left = JsonObject(
            mapOf(
                "values" to JsonArray(listOf(JsonPrimitive(1), JsonPrimitive(2))),
                "name" to JsonPrimitive("left")
            )
        )
        val right = JsonObject(
            mapOf(
                "values" to JsonArray(listOf(JsonPrimitive(9))),
                "name" to JsonNull
            )
        )

        // Act
        val result = with(JsonContext.Default) { left.merge(right) }

        // Assert
        assertEquals(JsonMergeOptions(ArrayMergeHandling.MERGE, NullMergeHandling.IGNORE), JsonMergeOptions.Default)
        assertEquals(
            JsonObject(
                mapOf(
                    "values" to JsonArray(listOf(JsonPrimitive(9), JsonPrimitive(2))),
                    "name" to JsonPrimitive("left")
                )
            ),
            result
        )
    }

    /** Verifies how each array merge handling option transforms an array merge. */
    @Test
    fun arrayMergeHandling_AppliesExpectedStrategy() {
        // Arrange
        val left = JsonArray(listOf(JsonPrimitive(1), JsonPrimitive(2), JsonPrimitive(2)))
        val right = JsonArray(listOf(JsonPrimitive(2), JsonPrimitive(3)))
        val expected = mapOf(
            ArrayMergeHandling.CONCAT to listOf(1, 2, 2, 2, 3),
            ArrayMergeHandling.UNION to listOf(1, 2, 3),
            ArrayMergeHandling.REPLACE to listOf(2, 3),
            ArrayMergeHandling.MERGE to listOf(2, 3, 2)
        )

        // Act / Assert
        expected.forEach { (handling, values) ->
            val result = with(JsonContext.Default) {
                left.merge(right, JsonMergeOptions(arrayHandling = handling))
            }
            assertEquals(
                JsonArray(values.map(::JsonPrimitive)),
                result,
                "Unexpected result for $handling"
            )
        }
    }

    /** Verifies how each null merge handling option transforms null values. */
    @Test
    fun nullMergeHandling_AppliesExpectedStrategy() {
        // Arrange
        val left = JsonObject(
            mapOf(
                "value" to JsonPrimitive(1),
                "nested" to JsonObject(mapOf("inner" to JsonPrimitive(2)))
            )
        )
        val right = JsonObject(
            mapOf(
                "value" to JsonNull,
                "nested" to JsonNull
            )
        )

        // Act
        val ignored = with(JsonContext.Default) {
            left.merge(right, JsonMergeOptions(nullHandling = NullMergeHandling.IGNORE))
        }
        val merged = with(JsonContext.Default) {
            left.merge(right, JsonMergeOptions(nullHandling = NullMergeHandling.MERGE))
        }
        val element: JsonElement = left
        val ignoredRoot = with(JsonContext.Default) {
            element.merge(null, JsonMergeOptions(nullHandling = NullMergeHandling.IGNORE))
        }
        val mergedRoot = with(JsonContext.Default) {
            element.merge(null, JsonMergeOptions(nullHandling = NullMergeHandling.MERGE))
        }

        // Assert
        assertEquals(left, ignored)
        assertEquals(JsonObject(mapOf("value" to JsonNull, "nested" to JsonNull)), merged)
        assertEquals(left, ignoredRoot)
        assertEquals(JsonNull, mergedRoot)
    }

    /** Verifies array and null handling options combine when merging nested structures. */
    @Test
    fun combinedOptions_ApplyRecursively() {
        // Arrange
        val left = JsonObject(
            mapOf(
                "items" to JsonArray(
                    listOf(
                        JsonObject(
                            mapOf(
                                "name" to JsonPrimitive("first"),
                                "value" to JsonPrimitive(1)
                            )
                        ),
                        JsonObject(mapOf("name" to JsonPrimitive("second")))
                    )
                )
            )
        )
        val right = JsonObject(
            mapOf(
                "items" to JsonArray(
                    listOf(
                        JsonObject(mapOf("value" to JsonNull))
                    )
                )
            )
        )

        // Act
        val defaultResult = with(JsonContext.Default) { left.merge(right) }
        val mergeNullsResult = with(JsonContext.Default) {
            left.merge(
                right,
                JsonMergeOptions(
                    arrayHandling = ArrayMergeHandling.MERGE,
                    nullHandling = NullMergeHandling.MERGE
                )
            )
        }

        // Assert
        assertEquals(
            JsonObject(
                mapOf(
                    "items" to JsonArray(
                        listOf(
                            JsonObject(
                                mapOf(
                                    "name" to JsonPrimitive("first"),
                                    "value" to JsonPrimitive(1)
                                )
                            ),
                            JsonObject(mapOf("name" to JsonPrimitive("second")))
                        )
                    )
                )
            ),
            defaultResult
        )
        assertEquals(
            JsonObject(
                mapOf(
                    "items" to JsonArray(
                        listOf(
                            JsonObject(
                                mapOf(
                                    "name" to JsonNull,
                                    "value" to JsonNull
                                )
                            ),
                            JsonNull
                        )
                    )
                )
            ),
            mergeNullsResult
        )
    }
}
