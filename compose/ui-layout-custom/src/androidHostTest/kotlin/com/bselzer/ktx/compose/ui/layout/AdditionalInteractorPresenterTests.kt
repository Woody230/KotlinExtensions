package com.bselzer.ktx.compose.ui.layout

import androidx.compose.material.DrawerValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.unit.dp
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.drawer.component.DrawerComponentInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.header.DrawerHeaderInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.modal.ModalDrawerInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.modal.ModalDrawerPresenter
import com.bselzer.ktx.compose.ui.layout.drawer.section.DrawerSectionInteractor
import com.bselzer.ktx.compose.ui.layout.image.ImageInteractor
import com.bselzer.ktx.compose.ui.layout.scaffold.ScaffoldInteractor
import com.bselzer.ktx.compose.ui.layout.scaffold.ScaffoldPresenter
import com.bselzer.ktx.compose.ui.layout.snackbarhost.SnackbarHostInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@RunWith(AndroidJUnit4::class)
class AdditionalInteractorPresenterTests {
    /** Verifies the modal drawer interactor defaults and custom state. */
    @Test
    fun modalDrawerInteractor_DefaultsAndState() {
        // Arrange
        val default = ModalDrawerInteractor.Default

        // Act / Assert
        assertNull(default.header)
        assertEquals(emptyList(), default.sections)
        assertTrue(default.gesturesEnabled)
        assertEquals(DrawerValue.Closed, default.state.currentValue)
        assertTrue(default.confirmStateChange(DrawerValue.Open))

        val custom = ModalDrawerInteractor(
            confirmStateChange = { false },
            state = androidx.compose.material.DrawerState(DrawerValue.Open, confirmStateChange = { false }),
            gesturesEnabled = false
        )
        assertFalse(custom.gesturesEnabled)
        assertEquals(DrawerValue.Open, custom.state.currentValue)
    }

    /** Verifies drawer component, section, and header interactor data. */
    @Test
    fun drawerInteractors_ExposeFields() {
        // Arrange
        val painter = ColorPainter(Color.Red)
        val image = ImageInteractor(painter = painter, contentDescription = "Image")
        val text = TextInteractor("Text")
        val component = DrawerComponentInteractor(icon = null, text = text)
        val section = DrawerSectionInteractor(title = text, components = listOf(component))
        val header = DrawerHeaderInteractor(image = image)

        // Act / Assert
        assertEquals(text, component.text)
        assertNull(component.icon)
        assertEquals(listOf(component), section.components)
        assertEquals(text, section.title)
        assertEquals(image, header.image)
    }

    /** Verifies the scaffold interactor defaults and custom values. */
    @Test
    fun scaffoldInteractor_DefaultsAndCustomValues() {
        // Arrange
        val default = ScaffoldInteractor.Default

        // Act / Assert
        assertNull(default.drawer)
        assertEquals(SnackbarHostInteractor.Default, default.snackbarHost)
        assertNull(default.topBar)
        assertNull(default.bottomBar)
        assertNull(default.floatingActionButton)
        assertNull(default.contentWindowInsets)

        val drawer = ModalDrawerInteractor.Default
        val custom = ScaffoldInteractor(drawer = drawer)
        assertEquals(drawer, custom.drawer)
    }

    /** Verifies that modal drawer presenters merge nested and explicit values. */
    @Test
    fun modalDrawerPresenter_Merge() {
        // Arrange
        val first = ModalDrawerPresenter(elevation = 4.dp, backgroundColor = Color.Red)
        val second = ModalDrawerPresenter(backgroundColor = Color.Blue, scrimColor = Color.Green)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(4.dp, result.elevation)
        assertEquals(Color.Blue, result.backgroundColor)
        assertEquals(Color.Green, result.scrimColor)
    }

    /** Verifies that scaffold presenters merge explicit values. */
    @Test
    fun scaffoldPresenter_Merge() {
        // Arrange
        val first = ScaffoldPresenter(
            backgroundColor = Color.Red,
            contentColor = Color.Blue,
            isFloatingActionButtonDocked = com.bselzer.ktx.compose.ui.layout.merge.TriState.TRUE
        )
        val second = ScaffoldPresenter(backgroundColor = Color.Green)

        // Act
        val result = first.merge(second)

        // Assert
        assertEquals(Color.Green, result.backgroundColor)
        assertEquals(Color.Blue, result.contentColor)
        assertEquals(com.bselzer.ktx.compose.ui.layout.merge.TriState.TRUE, result.isFloatingActionButtonDocked)
    }
}
