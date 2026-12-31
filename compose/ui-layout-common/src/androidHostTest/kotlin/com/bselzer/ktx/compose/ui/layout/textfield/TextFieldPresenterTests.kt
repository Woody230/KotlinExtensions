package com.bselzer.ktx.compose.ui.layout.textfield

import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class TextFieldPresenterTests {
    /** Verifies that text field presenters merge explicit values and preserve existing ones. */
    @Test
    fun merge_MergesExplicitFields() {
        // Arrange
        val firstColors = TestTextFieldColors(Color.Red)
        val secondColors = TestTextFieldColors(Color.Blue)
        val transformation = PasswordVisualTransformation()
        val first = TextFieldPresenter(
            label = TextPresenter(maxLines = 1),
            icon = IconPresenter(tint = Color.Red),
            textStyle = TextStyle(color = Color.Red),
            singleLine = TriState.FALSE,
            maxLines = 1,
            shape = RectangleShape,
            colors = firstColors
        )
        val second = TextFieldPresenter(
            label = TextPresenter(maxLines = 2),
            icon = IconPresenter(tint = Color.Blue),
            textStyle = TextStyle(color = Color.Blue),
            visualTransformation = transformation,
            singleLine = TriState.TRUE,
            maxLines = 5,
            shape = CircleShape,
            colors = secondColors
        )

        // Act
        val merged = first.merge(second)
        val mergedWithDefault = first.merge(TextFieldPresenter())

        // Assert
        assertEquals(2, merged.label.maxLines)
        assertEquals(Color.Blue, merged.icon.tint)
        assertEquals(Color.Blue, merged.textStyle.color)
        assertSame(transformation, merged.visualTransformation)
        assertEquals(TriState.TRUE, merged.singleLine)
        assertEquals(5, merged.maxLines)
        assertEquals(CircleShape, merged.shape)
        assertSame(secondColors, merged.colors)
        assertEquals(1, mergedWithDefault.label.maxLines)
        assertEquals(TriState.FALSE, mergedWithDefault.singleLine)
        assertEquals(1, mergedWithDefault.maxLines)
        assertEquals(RectangleShape, mergedWithDefault.shape)
        assertSame(firstColors, mergedWithDefault.colors)
    }

    private class TestTextFieldColors(private val color: Color) : TextFieldColors {
        @Composable
        override fun backgroundColor(enabled: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun cursorColor(isError: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun indicatorColor(
            enabled: Boolean,
            isError: Boolean,
            interactionSource: InteractionSource
        ): State<Color> = mutableStateOf(color)

        @Composable
        override fun labelColor(
            enabled: Boolean,
            error: Boolean,
            interactionSource: InteractionSource
        ): State<Color> = mutableStateOf(color)

        @Composable
        override fun leadingIconColor(enabled: Boolean, isError: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun placeholderColor(enabled: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun textColor(enabled: Boolean): State<Color> = mutableStateOf(color)

        @Composable
        override fun trailingIconColor(enabled: Boolean, isError: Boolean): State<Color> = mutableStateOf(color)
    }
}
