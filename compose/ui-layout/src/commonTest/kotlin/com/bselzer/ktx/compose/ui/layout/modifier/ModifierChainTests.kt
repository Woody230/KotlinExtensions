package com.bselzer.ktx.compose.ui.layout.modifier

import androidx.compose.ui.unit.dp
import com.bselzer.ktx.compose.ui.layout.modifier.interactable.Clickable
import com.bselzer.ktx.compose.ui.layout.modifier.interactable.InteractableModifier
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.PresentableModifier
import com.bselzer.ktx.compose.ui.layout.modifier.presentable.PreferredHeight
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotSame
import kotlin.test.assertSame

class ModifierChainTests {
    /** Verifies that chaining a presentable modifier with the default returns the original. */
    @Test
    fun presentableModifier_ThenDefault_ReturnsOriginal() {
        // Arrange
        val modifier = PreferredHeight(1.dp)

        // Act
        val result = modifier then PresentableModifier

        // Assert
        assertSame(modifier, result)
    }

    /** Verifies that chaining two presentable modifiers creates a combined modifier. */
    @Test
    fun presentableModifier_ThenCustom_Combines() {
        // Arrange
        val first = PreferredHeight(1.dp)
        val second = PreferredHeight(2.dp)

        // Act
        val result = first then second

        // Assert
        assertNotSame(first, result)
        assertNotSame(second, result)
        assertEquals(first.modifier.then(second.modifier), result.modifier)
        assertSame(result, result then PresentableModifier)
    }

    /** Verifies that merging a presentable modifier with the default keeps the original. */
    @Test
    fun presentableModifier_Merge_WithDefault() {
        // Arrange
        val modifier = PreferredHeight(1.dp)

        // Act / Assert
        assertSame(modifier, modifier merge PresentableModifier)
        assertSame(modifier, PresentableModifier merge modifier)
    }

    /** Verifies that merging a presentable modifier with a custom value prefers the custom value. */
    @Test
    fun presentableModifier_Merge_WithCustom() {
        // Arrange
        val first = PreferredHeight(1.dp)
        val second = PreferredHeight(2.dp)

        // Act
        val result = first merge second

        // Assert
        assertSame(second, result)
    }

    /** Verifies that chaining an interactable modifier with the default returns the original. */
    @Test
    fun interactableModifier_ThenDefault_ReturnsOriginal() {
        // Arrange
        val modifier = InteractableModifier

        // Act
        val result = modifier then InteractableModifier

        // Assert
        assertSame(modifier, result)
    }

    /** Verifies that chaining three presentable modifiers preserves the modifier order. */
    @Test
    fun presentableModifier_ThenThreeModifiers_PreservesOrder() {
        // Arrange
        val first = PreferredHeight(1.dp)
        val second = PreferredHeight(2.dp)
        val third = PreferredHeight(3.dp)

        // Act
        val result = (first then second) then third

        // Assert
        assertEquals(first.modifier.then(second.modifier).then(third.modifier), result.modifier)
    }

    /** Verifies that chaining two interactable modifiers combines their modifiers. */
    @Test
    fun interactableModifier_ThenCustom_CombinesModifiers() {
        // Arrange
        val first = Clickable {}
        val second = Clickable {}

        // Act
        val result = first then second

        // Assert
        assertNotSame(first, result)
        assertNotSame(second, result)
        assertEquals(first.modifier.then(second.modifier), result.modifier)
        assertSame(result, result then InteractableModifier)
    }

    /** Verifies that chaining three interactable modifiers preserves the modifier order. */
    @Test
    fun interactableModifier_ThenThreeModifiers_PreservesOrder() {
        // Arrange
        val first = Clickable {}
        val second = Clickable {}
        val third = Clickable {}

        // Act
        val result = (first then second) then third

        // Assert
        assertEquals(first.modifier.then(second.modifier).then(third.modifier), result.modifier)
    }
}
