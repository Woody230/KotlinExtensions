package com.bselzer.ktx.compose.ui.layout.textfield

import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.MaterialTheme
import androidx.compose.material.TextFieldColors
import androidx.compose.material.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.icon.IconPresenter
import com.bselzer.ktx.compose.ui.layout.merge.ComposeMerger
import com.bselzer.ktx.compose.ui.layout.merge.TriState
import com.bselzer.ktx.compose.ui.layout.text.TextPresenter
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotSame
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class TextFieldPresenterTests {
    @get:Rule
    val rule = createComposeRule()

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

    /** Verifies that the localized presenter uses theme and text style defaults. */
    @Test
    fun localized_UsesThemeDefaults() {
        // Arrange
        var localized: TextFieldPresenter? = null
        var expectedTextStyle: TextStyle? = null
        var expectedShape: Shape? = null

        // Act
        rule.setContent {
            MaterialTheme {
                expectedTextStyle = LocalTextStyle.current
                expectedShape = MaterialTheme.shapes.small.copy(
                    bottomEnd = ZeroCornerSize,
                    bottomStart = ZeroCornerSize
                )
                localized = TextFieldPresenter().localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(expectedTextStyle, result.textStyle)
        assertEquals(expectedShape, result.shape)
        assertEquals(VisualTransformation.None, result.visualTransformation)
        assertEquals(TriState.FALSE, result.singleLine)
        assertEquals(Int.MAX_VALUE, result.maxLines)
        assertNotSame(ComposeMerger.textFieldColors.default, result.colors)
    }

    /** Verifies that explicit fields are preserved by localization. */
    @Test
    fun localized_WithExplicitFields_PreservesOverrides() {
        // Arrange
        var localized: TextFieldPresenter? = null
        val colors = TestTextFieldColors(Color.Green)
        val transformation = PasswordVisualTransformation()

        // Act
        rule.setContent {
            MaterialTheme {
                localized = TextFieldPresenter(
                    label = TextPresenter(maxLines = 1),
                    icon = IconPresenter(tint = Color.Red),
                    textStyle = TextStyle(color = Color.Red),
                    visualTransformation = transformation,
                    singleLine = TriState.TRUE,
                    maxLines = 3,
                    shape = CircleShape,
                    colors = colors
                ).localized()
            }
        }
        rule.waitForIdle()

        // Assert
        val result = assertNotNull(localized)
        assertEquals(1, result.label.maxLines)
        assertEquals(Color.Red, result.icon.tint)
        assertEquals(Color.Red, result.textStyle.color)
        assertSame(transformation, result.visualTransformation)
        assertEquals(TriState.TRUE, result.singleLine)
        assertEquals(3, result.maxLines)
        assertEquals(CircleShape, result.shape)
        assertSame(colors, result.colors)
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
