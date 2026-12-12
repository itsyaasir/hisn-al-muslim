@file:OptIn(ExperimentalTextApi::class)

package com.yasir.hisnalmuslim.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.core.model.ArabicFontFamily

private val BaseTypography = Typography()

private val GoogleFlex400 = FontFamily(
    Font(
        R.font.google_sans_flex,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(400),
        ),
    ),
)

private val GoogleFlex600 = FontFamily(
    Font(
        R.font.google_sans_flex,
        weight = FontWeight.Bold,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(600),
            FontVariation.Setting("ROND", 100f),
        ),
    ),
)

private val AmiriArabic = FontFamily(
    Font(R.font.amiri_regular),
)

private val NotoNaskhArabic = FontFamily(
    Font(R.font.noto_naskh_arabic_regular),
)

private val ScheherazadeArabic = FontFamily(
    Font(R.font.scheherazade_new_regular),
)

val HisnulMuslimTypography = Typography(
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
)

@Immutable
data class AppFonts(
    val topBarTitle: FontFamily,
    val arabic: FontFamily,
)

private val TopBarTitleFont = FontFamily(
    Font(
        R.font.google_sans_flex,
        variationSettings = FontVariation.Settings(
            FontVariation.weight(900),
            FontVariation.width(112.5f),
            FontVariation.Setting("ROND", 35f),
        ),
    ),
)

private val AmiriAppFonts = AppFonts(topBarTitle = TopBarTitleFont, arabic = AmiriArabic)
private val NotoNaskhAppFonts = AppFonts(topBarTitle = TopBarTitleFont, arabic = NotoNaskhArabic)
private val ScheherazadeAppFonts = AppFonts(topBarTitle = TopBarTitleFont, arabic = ScheherazadeArabic)

val LocalAppFonts = staticCompositionLocalOf { AmiriAppFonts }

fun appFontsFor(arabicFontFamily: ArabicFontFamily): AppFonts = when (arabicFontFamily) {
    ArabicFontFamily.AMIRI -> AmiriAppFonts
    ArabicFontFamily.NOTO_NASKH -> NotoNaskhAppFonts
    ArabicFontFamily.SCHEHERAZADE -> ScheherazadeAppFonts
}
