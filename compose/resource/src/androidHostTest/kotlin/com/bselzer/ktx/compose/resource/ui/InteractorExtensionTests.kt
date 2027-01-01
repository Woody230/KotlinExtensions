package com.bselzer.ktx.compose.resource.ui

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.bselzer.ktx.compose.ui.layout.alertdialog.AlertDialogInteractor
import com.bselzer.ktx.compose.ui.layout.alertdialog.DialogState
import com.bselzer.ktx.compose.ui.layout.alertdialog.biText
import com.bselzer.ktx.compose.ui.layout.alertdialog.triText
import com.bselzer.ktx.compose.ui.layout.alertdialog.uniText
import com.bselzer.ktx.compose.ui.layout.icon.IconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.aboutAppIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.cachedIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.colorPickerIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.deleteIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.downIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.drawerNavigationIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.dropdownIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.expansionIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.languageIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.leftIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.licenseIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.refreshIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.rightIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.settingsIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.triStateCheckboxIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.upIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.upNavigationIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.zoomInMapIconInteractor
import com.bselzer.ktx.compose.ui.layout.icon.zoomOutMapIconInteractor
import com.bselzer.ktx.compose.ui.layout.text.TextInteractor
import com.bselzer.ktx.compose.ui.layout.text.textInteractor
import com.bselzer.ktx.resource.KtxResources
import dev.icerock.moko.resources.desc.RawStringDesc
import org.junit.Rule
import org.junit.runner.RunWith
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@RunWith(AndroidJUnit4::class)
class InteractorExtensionTests {
    @get:Rule
    val rule = createComposeRule()

    /** Verifies that the dialog text extensions localize and set the expected button text. */
    @Test
    fun dialogTextExtensions_SetLocalizedButtonTexts() {
        // Arrange
        var uni: AlertDialogInteractor.Builder? = null
        var bi: AlertDialogInteractor.Builder? = null
        var tri: AlertDialogInteractor.Builder? = null

        // Act
        rule.setContent {
            uni = AlertDialogInteractor.Builder(state = mutableStateOf(DialogState.OPENED)).apply { uniText() }
            bi = AlertDialogInteractor.Builder(state = mutableStateOf(DialogState.OPENED)).apply { biText() }
            tri = AlertDialogInteractor.Builder(state = mutableStateOf(DialogState.OPENED)).apply { triText() }
        }
        rule.waitForIdle()

        // Assert
        val uniBuilder = assertNotNull(uni)
        assertEquals("Ok", uniBuilder.positiveText)
        assertNull(uniBuilder.negativeText)
        assertNull(uniBuilder.neutralText)

        val biBuilder = assertNotNull(bi)
        assertEquals("Ok", biBuilder.positiveText)
        assertEquals("Cancel", biBuilder.negativeText)
        assertNull(biBuilder.neutralText)

        val triBuilder = assertNotNull(tri)
        assertEquals("Ok", triBuilder.positiveText)
        assertEquals("Cancel", triBuilder.negativeText)
        assertEquals("Reset", triBuilder.neutralText)
    }

    /** Verifies that string descriptions and resources convert to localized text interactors. */
    @Test
    fun textInteractorExtensions_LocalizeText() {
        // Arrange
        var descInteractor: TextInteractor? = null
        var resourceInteractor: TextInteractor? = null

        // Act
        rule.setContent {
            descInteractor = RawStringDesc("Hello").textInteractor()
            resourceInteractor = KtxResources.strings.ok.textInteractor()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Hello", descInteractor?.text?.text)
        assertEquals("Ok", resourceInteractor?.text?.text)
    }

    /** Verifies that representative icon factories localize their content descriptions. */
    @Test
    fun iconFactories_LocalizeDescriptions() {
        // Arrange
        var delete: IconInteractor? = null
        var expanded: IconInteractor? = null
        var collapsed: IconInteractor? = null
        var on: IconInteractor? = null
        var off: IconInteractor? = null
        var indeterminate: IconInteractor? = null

        // Act
        rule.setContent {
            delete = deleteIconInteractor()
            expanded = expansionIconInteractor(isExpanded = true)
            collapsed = expansionIconInteractor(isExpanded = false)
            on = triStateCheckboxIconInteractor(ToggleableState.On)
            off = triStateCheckboxIconInteractor(ToggleableState.Off)
            indeterminate = triStateCheckboxIconInteractor(ToggleableState.Indeterminate)
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Delete", assertNotNull(delete).contentDescription)
        assertEquals("Expand", assertNotNull(expanded).contentDescription)
        assertEquals("Condense", assertNotNull(collapsed).contentDescription)
        assertEquals("Selected", assertNotNull(on).contentDescription)
        assertEquals("Not selected", assertNotNull(off).contentDescription)
        assertEquals("Partially selected", assertNotNull(indeterminate).contentDescription)
        assertNotNull(delete?.painter)
        assertNotNull(expanded?.painter)
        assertNotNull(collapsed?.painter)
        assertNotNull(on?.painter)
        assertNotNull(off?.painter)
        assertNotNull(indeterminate?.painter)
    }

    /** Verifies that all icon factories localize their content descriptions. */
    @Test
    fun allIconFactories_LocalizeDescriptions() {
        // Arrange
        val icons = mutableMapOf<String, IconInteractor>()

        // Act
        rule.setContent {
            icons["up"] = upIconInteractor()
            icons["down"] = downIconInteractor()
            icons["left"] = leftIconInteractor()
            icons["right"] = rightIconInteractor()
            icons["dropdown"] = dropdownIconInteractor()
            icons["upNavigation"] = upNavigationIconInteractor()
            icons["drawerNavigation"] = drawerNavigationIconInteractor()
            icons["refresh"] = refreshIconInteractor()
            icons["cached"] = cachedIconInteractor()
            icons["settings"] = settingsIconInteractor()
            icons["zoomInMap"] = zoomInMapIconInteractor()
            icons["zoomOutMap"] = zoomOutMapIconInteractor()
            icons["license"] = licenseIconInteractor()
            icons["aboutApp"] = aboutAppIconInteractor()
            icons["language"] = languageIconInteractor()
            icons["colorPicker"] = colorPickerIconInteractor()
        }
        rule.waitForIdle()

        // Assert
        assertEquals("Up", icons["up"]?.contentDescription)
        assertEquals("Down", icons["down"]?.contentDescription)
        assertEquals("Left", icons["left"]?.contentDescription)
        assertEquals("Right", icons["right"]?.contentDescription)
        assertEquals("More Options", icons["dropdown"]?.contentDescription)
        assertEquals("Up", icons["upNavigation"]?.contentDescription)
        assertEquals("Menu", icons["drawerNavigation"]?.contentDescription)
        assertEquals("Refresh", icons["refresh"]?.contentDescription)
        assertEquals("Cache", icons["cached"]?.contentDescription)
        assertEquals("Settings", icons["settings"]?.contentDescription)
        assertEquals("Zoom In", icons["zoomInMap"]?.contentDescription)
        assertEquals("Zoom Out", icons["zoomOutMap"]?.contentDescription)
        assertEquals("Licenses", icons["license"]?.contentDescription)
        assertEquals("About the App", icons["aboutApp"]?.contentDescription)
        assertEquals("Language", icons["language"]?.contentDescription)
        assertEquals("Color", icons["colorPicker"]?.contentDescription)
        icons.values.forEach { icon -> assertNotNull(icon.painter) }
    }
}
