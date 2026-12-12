package com.yasir.hisnalmuslim.core.designsystem.theme

import androidx.compose.ui.graphics.Color
import com.materialkolor.PaletteStyle
import com.materialkolor.dynamicColorScheme
import com.materialkolor.dynamiccolor.ColorSpec
import kotlin.math.abs
import org.junit.Assert.assertTrue
import org.junit.Test

class MonochromeThemeTest {

    @Test
    fun monochromeLightSchemeIsNeutral() {
        val scheme = dynamicColorScheme(
            seedColor = Color.Black,
            isDark = false,
            style = PaletteStyle.Monochrome,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            isAmoled = false,
        )
        assertAchromatic(scheme.surface)
        assertAchromatic(scheme.surfaceContainerLow)
        assertAchromatic(scheme.surfaceContainerHigh)
        assertAchromatic(scheme.primary)
        assertAchromatic(scheme.primaryContainer)
        assertTrue(scheme.isLight())
    }

    @Test
    fun monochromeDarkAndAmoledSchemesAreNeutral() {
        val dark = dynamicColorScheme(
            seedColor = Color.Black,
            isDark = true,
            style = PaletteStyle.Monochrome,
            specVersion = ColorSpec.SpecVersion.SPEC_2025,
            isAmoled = false,
        )
        val amoled = dynamicColorScheme(
            seedColor = Color.Black,
            isDark = true,
            style = PaletteStyle.Monochrome,
            specVersion = ColorSpec.SpecVersion.SPEC_2021,
            isAmoled = true,
        )
        assertAchromatic(dark.surface)
        assertAchromatic(dark.primary)
        assertTrue(!dark.isLight())
        assertAchromatic(amoled.surface)
        assertAchromatic(amoled.primary)
        assertTrue(!amoled.isLight())
    }

    private fun assertAchromatic(color: Color) {
        assertTrue("Expected neutral color, got $color", abs(color.red - color.green) < 0.02f)
        assertTrue("Expected neutral color, got $color", abs(color.green - color.blue) < 0.02f)
    }
}
