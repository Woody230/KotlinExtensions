package com.bselzer.ktx.serialization.merge

import com.bselzer.ktx.serialization.context.YamlContext
import net.mamoe.yamlkt.YamlElement
import net.mamoe.yamlkt.YamlList
import net.mamoe.yamlkt.YamlLiteral
import net.mamoe.yamlkt.YamlMap
import net.mamoe.yamlkt.YamlNull
import kotlin.test.Test
import kotlin.test.assertEquals

class MergeHandlingTests {
    /** Verifies that default options merge arrays by index and ignore nulls. */
    @Test
    fun defaultOptions_MergeArraysAndIgnoreNulls() {
        // Arrange
        val left = YamlMap(
            mapOf(
                "values" to YamlList(listOf(YamlLiteral("1"), YamlLiteral("2"))),
                "name" to YamlLiteral("left")
            )
        )
        val right = YamlMap(
            mapOf(
                "values" to YamlList(listOf(YamlLiteral("9"))),
                "name" to YamlNull
            )
        )

        // Act
        val result = with(YamlContext.Default) { left.merge(right) }

        // Assert
        assertEquals(YamlMergeOptions(ArrayMergeHandling.MERGE, NullMergeHandling.IGNORE), YamlMergeOptions.Default)
        assertEquals(
            YamlMap(
                mapOf(
                    "values" to YamlList(listOf(YamlLiteral("9"), YamlLiteral("2"))),
                    "name" to YamlLiteral("left")
                )
            ),
            result
        )
    }

    /** Verifies how each array merge handling option transforms an array merge. */
    @Test
    fun arrayMergeHandling_AppliesExpectedStrategy() {
        // Arrange
        val left = YamlList(listOf(YamlLiteral("1"), YamlLiteral("2"), YamlLiteral("2")))
        val right = YamlList(listOf(YamlLiteral("2"), YamlLiteral("3")))
        val expected = mapOf(
            ArrayMergeHandling.CONCAT to listOf("1", "2", "2", "2", "3"),
            ArrayMergeHandling.UNION to listOf("1", "2", "3"),
            ArrayMergeHandling.REPLACE to listOf("2", "3"),
            ArrayMergeHandling.MERGE to listOf("2", "3", "2")
        )

        // Act / Assert
        expected.forEach { (handling, values) ->
            val result = with(YamlContext.Default) {
                left.merge(right, YamlMergeOptions(arrayHandling = handling))
            }
            assertEquals(
                YamlList(values.map(::YamlLiteral)),
                result,
                "Unexpected result for $handling"
            )
        }
    }

    /** Verifies how each null merge handling option transforms null values. */
    @Test
    fun nullMergeHandling_AppliesExpectedStrategy() {
        // Arrange
        val left = YamlMap(
            mapOf(
                "value" to YamlLiteral("1"),
                "nested" to YamlMap(mapOf("inner" to YamlLiteral("2")))
            )
        )
        val right = YamlMap(
            mapOf(
                "value" to YamlNull,
                "nested" to YamlNull
            )
        )

        // Act
        val ignored = with(YamlContext.Default) {
            left.merge(right, YamlMergeOptions(nullHandling = NullMergeHandling.IGNORE))
        }
        val merged = with(YamlContext.Default) {
            left.merge(right, YamlMergeOptions(nullHandling = NullMergeHandling.MERGE))
        }
        val element: YamlElement = left
        val ignoredRoot = with(YamlContext.Default) {
            element.merge(null, YamlMergeOptions(nullHandling = NullMergeHandling.IGNORE))
        }
        val mergedRoot = with(YamlContext.Default) {
            element.merge(null, YamlMergeOptions(nullHandling = NullMergeHandling.MERGE))
        }

        // Assert
        assertEquals(left, ignored)
        assertEquals(
            YamlMap(mapOf("value" to YamlNull, "nested" to YamlNull)),
            merged
        )
        assertEquals(left, ignoredRoot)
        assertEquals(YamlNull, mergedRoot)
    }

    /** Verifies array and null handling options combine when merging nested structures. */
    @Test
    fun combinedOptions_ApplyRecursively() {
        // Arrange
        val left = YamlMap(
            mapOf(
                "items" to YamlList(
                    listOf(
                        YamlMap(
                            mapOf(
                                "name" to YamlLiteral("first"),
                                "value" to YamlLiteral("1")
                            )
                        ),
                        YamlMap(mapOf("name" to YamlLiteral("second")))
                    )
                )
            )
        )
        val right = YamlMap(
            mapOf(
                "items" to YamlList(
                    listOf(
                        YamlMap(mapOf("value" to YamlNull))
                    )
                )
            )
        )

        // Act
        val defaultResult = with(YamlContext.Default) { left.merge(right) }
        val mergeNullsResult = with(YamlContext.Default) {
            left.merge(
                right,
                YamlMergeOptions(
                    arrayHandling = ArrayMergeHandling.MERGE,
                    nullHandling = NullMergeHandling.MERGE
                )
            )
        }

        // Assert
        assertEquals(
            YamlMap(
                mapOf(
                    "items" to YamlList(
                        listOf(
                            YamlMap(
                                mapOf(
                                    "name" to YamlLiteral("first"),
                                    "value" to YamlLiteral("1")
                                )
                            ),
                            YamlMap(mapOf("name" to YamlLiteral("second")))
                        )
                    )
                )
            ),
            defaultResult
        )
        assertEquals(
            YamlMap(
                mapOf(
                    "items" to YamlList(
                        listOf(
                            YamlMap(
                                mapOf(
                                    "name" to YamlNull,
                                    "value" to YamlNull
                                )
                            ),
                            YamlNull
                        )
                    )
                )
            ),
            mergeNullsResult
        )
    }
}
