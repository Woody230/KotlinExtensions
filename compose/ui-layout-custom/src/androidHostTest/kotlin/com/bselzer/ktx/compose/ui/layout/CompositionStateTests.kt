package com.bselzer.ktx.compose.ui.layout

import androidx.compose.material.DrawerState
import androidx.compose.material.DrawerValue
import androidx.compose.material.SnackbarHostState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.drawer.LocalDrawerState
import com.bselzer.ktx.compose.ui.layout.drawer.modal.ModalDrawerInteractor
import com.bselzer.ktx.compose.ui.layout.drawer.modal.rememberState
import com.bselzer.ktx.compose.ui.layout.scaffold.ScaffoldInteractor
import com.bselzer.ktx.compose.ui.layout.scaffold.scaffoldInteractor
import com.bselzer.ktx.compose.ui.layout.snackbarhost.LocalSnackbarHostState
import com.bselzer.ktx.compose.ui.layout.snackbarhost.SnackbarHostInteractor
import com.bselzer.ktx.compose.ui.layout.snackbarhost.rememberState
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertSame

@RunWith(AndroidJUnit4::class)
class CompositionStateTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the modal drawer rememberState provides its state and keeps it across recomposition. */
    @Test
    fun modalDrawerRememberState_ProvidesStateAcrossRecomposition() {
        // Arrange
        val interactor = ModalDrawerInteractor(state = DrawerState(initialValue = DrawerValue.Open))
        val trigger = mutableStateOf(0)
        var provided: DrawerState? = null

        // Act
        rule.setContent {
            trigger.value
            interactor.rememberState {
                provided = LocalDrawerState.current
            }
        }
        rule.waitForIdle()

        val state = assertNotNull(provided)
        assertEquals(DrawerValue.Open, state.currentValue)
        assertSame(interactor.state, state)

        rule.runOnIdle { trigger.value++ }
        rule.waitForIdle()

        // Assert
        assertSame(state, provided)
    }

    /** Verifies that the snackbar host rememberState provides its state across recomposition. */
    @Test
    fun snackbarHostRememberState_ProvidesStateAcrossRecomposition() {
        // Arrange
        val interactor = SnackbarHostInteractor()
        val trigger = mutableStateOf(0)
        var provided: SnackbarHostState? = null

        // Act
        rule.setContent {
            trigger.value
            interactor.rememberState {
                provided = LocalSnackbarHostState.current
            }
        }
        rule.waitForIdle()

        val state = assertNotNull(provided)
        assertSame(interactor.state, state)

        rule.runOnIdle { trigger.value++ }
        rule.waitForIdle()

        // Assert
        assertSame(state, provided)
    }

    /** Verifies that scaffoldInteractor provides the drawer state, snackbar state, and interactor. */
    @Test
    fun scaffoldInteractor_ProvidesStatesAndInteractor() {
        // Arrange
        val drawer = ModalDrawerInteractor(state = DrawerState(initialValue = DrawerValue.Open))
        val snackbarHost = SnackbarHostInteractor()
        val trigger = mutableStateOf(0)
        var drawerState: DrawerState? = null
        var snackbarState: SnackbarHostState? = null
        var interactor: ScaffoldInteractor? = null

        // Act
        rule.setContent {
            trigger.value
            scaffoldInteractor(drawer = drawer, snackbarHost = snackbarHost) { scaffold ->
                interactor = scaffold
                drawerState = LocalDrawerState.current
                snackbarState = LocalSnackbarHostState.current
            }
        }
        rule.waitForIdle()

        val firstDrawerState = assertNotNull(drawerState)
        val firstSnackbarState = assertNotNull(snackbarState)
        assertEquals(drawer, interactor?.drawer)
        assertEquals(snackbarHost, interactor?.snackbarHost)
        assertSame(drawer.state, firstDrawerState)
        assertSame(snackbarHost.state, firstSnackbarState)

        rule.runOnIdle { trigger.value++ }
        rule.waitForIdle()

        // Assert
        assertSame(firstDrawerState, drawerState)
        assertSame(firstSnackbarState, snackbarState)
    }
}
