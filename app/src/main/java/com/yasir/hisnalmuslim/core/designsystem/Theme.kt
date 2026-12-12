package com.yasir.hisnalmuslim.core.designsystem

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.core.view.WindowCompat
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.DefaultThemeSeedColor
import com.yasir.hisnalmuslim.core.model.ThemeMode
import com.materialkolor.dynamiccolor.ColorSpec
import com.materialkolor.hct.Hct
import com.materialkolor.rememberDynamicColorScheme

val LocalBlackTheme = staticCompositionLocalOf { false }

@Composable
fun appTopBarColors(): TopAppBarColors {
    return TopAppBarDefaults.topAppBarColors(
        containerColor = appTopBarContainerColor(),
        scrolledContainerColor = appTopBarContainerColor(),
    )
}

/** The page background: a tinted surface, so the theme colour reaches the whole screen. */
@Composable
fun appTopBarContainerColor(): Color {
    val colors = MaterialTheme.colorScheme
    return when {
        LocalBlackTheme.current -> colors.surface
        colors.isLight() -> colors.surfaceContainerHigh
        else -> colors.surfaceContainer
    }
}

@Composable
fun detailTopBarColors(): TopAppBarColors {
    return TopAppBarDefaults.topAppBarColors(
        containerColor = detailTopBarContainerColor(),
        scrolledContainerColor = detailTopBarContainerColor(),
    )
}

@Composable
fun detailTopBarContainerColor(): Color = appTopBarContainerColor()

/**
 * List rows: in light themes a lightly tinted surface one step above the page, so rows sit
 * in the theme rather than as white cards. Pure white is kept for floating controls.
 */
@Composable
fun groupedTileContainerColor(): Color {
    val colors = MaterialTheme.colorScheme
    return when {
        LocalBlackTheme.current -> colors.surfaceContainerHigh
        colors.isLight() -> colors.surfaceContainerLow
        else -> colors.surfaceBright
    }
}

fun ColorScheme.isLight(): Boolean = background.luminance() >= 0.5f

private fun tintedNeutral(hue: Double, chroma: Double): Color =
    Color(Hct.from(hue, chroma, 50.0).toInt())

@Composable
fun HisnulMuslimTheme(
    settings: AppSettings,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    val view = LocalView.current
    val motionPreferences = rememberMotionPreferences()
    val appFonts = appFontsFor(settings.arabicFontFamily)
    val useDarkTheme = when (settings.themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val useBlackTheme = settings.pureBlackThemeEnabled && useDarkTheme
    // Every theme, including the built-in one and wallpaper colours, is generated from a
    // single seed so they all behave the same. The neutral palette (backgrounds and
    // surfaces) is given the seed's hue at a higher chroma than Material's default, so a
    // theme colours the whole screen and not only its accents.
    val seedColor = when {
        settings.themeSeedColor != DefaultThemeSeedColor -> Color(settings.themeSeedColor)
        settings.dynamicColorEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (useDarkTheme) dynamicDarkColorScheme(context).primary else dynamicLightColorScheme(context).primary
        }
        else -> Forest700
    }
    val seedHue = remember(seedColor) { Hct.fromInt(seedColor.toArgb()).hue }
    val scheme = rememberDynamicColorScheme(
        seedColor = seedColor,
        isDark = useDarkTheme,
        neutral = if (useBlackTheme) null else tintedNeutral(seedHue, if (useDarkTheme) 8.0 else 14.0),
        neutralVariant = if (useBlackTheme) null else tintedNeutral(seedHue, if (useDarkTheme) 12.0 else 18.0),
        specVersion = if (useBlackTheme) {
            ColorSpec.SpecVersion.SPEC_2021
        } else {
            ColorSpec.SpecVersion.SPEC_2025
        },
        isAmoled = useBlackTheme,
    )

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !useDarkTheme
                isAppearanceLightNavigationBars = !useDarkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalAppFonts provides appFonts,
        LocalBlackTheme provides useBlackTheme,
        LocalExpressiveShapes provides ExpressiveShapes(),
        LocalMotionPreferences provides motionPreferences,
        LocalDensity provides Density(
            density = density.density,
            fontScale = density.fontScale * settings.fontScale,
        ),
    ) {
        MaterialTheme(
            colorScheme = scheme,
            typography = HisnulMuslimTypography,
            shapes = HisnulMuslimShapes,
            content = content,
        )
    }
}
