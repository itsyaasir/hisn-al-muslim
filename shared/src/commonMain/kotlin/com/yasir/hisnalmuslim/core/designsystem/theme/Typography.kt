@file:OptIn(ExperimentalTextApi::class)

package com.yasir.hisnalmuslim.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.yasir.hisnalmuslim.resources.*
import org.jetbrains.compose.resources.Font
import com.yasir.hisnalmuslim.core.model.ArabicFontFamily

private val BaseTypography = Typography()

// Resource fonts load in composition on every platform.
@Composable
private fun googleFlex400(): FontFamily = FontFamily(
    Font(
        Res.font.google_sans_flex,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(400),
        ),
    ),
)

@Composable
private fun googleFlex600(): FontFamily = FontFamily(
    Font(
        Res.font.google_sans_flex,
        weight = FontWeight.Bold,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(600),
            FontVariation.Setting("ROND", 100f),
        ),
    ),
)

@Composable
private fun amiriArabic(): FontFamily = FontFamily(
    Font(Res.font.amiri_regular),
)

@Composable
private fun notoNaskhArabic(): FontFamily = FontFamily(
    Font(Res.font.noto_naskh_arabic_regular),
)

@Composable
private fun scheherazadeArabic(): FontFamily = FontFamily(
    Font(Res.font.scheherazade_new_regular),
)

@Composable
internal fun hisnulMuslimTypography(): Typography {
    val GoogleFlex400 = googleFlex400()
    val GoogleFlex600 = googleFlex600()
    return remember(GoogleFlex400, GoogleFlex600) { Typography(
    displayLarge = BaseTypography.displayLarge.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    displayMedium = BaseTypography.displayMedium.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    displaySmall = BaseTypography.displaySmall.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    headlineLarge = BaseTypography.headlineLarge.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    headlineMedium = BaseTypography.headlineMedium.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    headlineSmall = BaseTypography.headlineSmall.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    titleLarge = BaseTypography.titleLarge.copy(
        fontFamily = GoogleFlex400,
        fontFeatureSettings = "ss02, dlig",
    ),
    titleMedium = BaseTypography.titleMedium.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    titleSmall = BaseTypography.titleSmall.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    bodyLarge = BaseTypography.bodyLarge.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    bodyMedium = BaseTypography.bodyMedium.copy(
        fontFamily = GoogleFlex400,
        fontFeatureSettings = "ss02, dlig",
    ),
    bodySmall = BaseTypography.bodySmall.copy(
        fontFamily = GoogleFlex400,
        fontFeatureSettings = "ss02, dlig",
    ),
    labelLarge = BaseTypography.labelLarge.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    labelMedium = BaseTypography.labelMedium.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
    labelSmall = BaseTypography.labelSmall.copy(
        fontFamily = GoogleFlex600,
        fontFeatureSettings = "ss02, dlig",
    ),
) }
}

@Immutable
data class AppFonts(
    val topBarTitle: FontFamily,
    val arabic: FontFamily,
)

@Composable
private fun topBarTitleFont(): FontFamily = FontFamily(
    Font(
        Res.font.google_sans_flex,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(900),
            FontVariation.width(112.5f),
            FontVariation.Setting("ROND", 35f),
        ),
    ),
)

val LocalAppFonts = staticCompositionLocalOf { AppFonts(topBarTitle = FontFamily.Default, arabic = FontFamily.Default) }

@Composable
fun appFontsFor(arabicFontFamily: ArabicFontFamily): AppFonts {
    val topBarTitle = topBarTitleFont()
    val arabic = when (arabicFontFamily) {
        ArabicFontFamily.AMIRI -> amiriArabic()
        ArabicFontFamily.NOTO_NASKH -> notoNaskhArabic()
        ArabicFontFamily.SCHEHERAZADE -> scheherazadeArabic()
    }
    return remember(topBarTitle, arabic) { AppFonts(topBarTitle = topBarTitle, arabic = arabic) }
}
