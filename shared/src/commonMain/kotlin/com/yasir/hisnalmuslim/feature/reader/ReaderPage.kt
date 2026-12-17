package com.yasir.hisnalmuslim.feature.reader

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toUpperCase
import androidx.compose.ui.platform.LocalLayoutDirection
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.designsystem.component.ContentDirection
import com.yasir.hisnalmuslim.core.designsystem.component.buildRubElHizbPath
import com.yasir.hisnalmuslim.core.designsystem.component.drawRubElHizb
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.Dhikr

/**
 * One page of the reader, laid out like a printed Hisn al-Muslim page: the Arabic as plain text
 * across the full width, its source as a footnote, then the transliteration and meaning under
 * small ornamental dividers.
 */
@Composable
internal fun ReaderPage(
    dhikr: Dhikr,
    settings: AppSettings,
    arabicFont: FontFamily,
    palette: ReaderPalette,
    scrollState: ScrollState,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    val transliteration = dhikr.transliteration?.takeIf { settings.showTransliteration && it.isNotBlank() }
    val translation = dhikr.translation?.takeIf { settings.showTranslation && it.isNotBlank() }

    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 760.dp)
                .verticalScroll(scrollState)
                .padding(contentPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ArabicText(
                dhikr = dhikr,
                settings = settings,
                arabicFont = arabicFont,
                palette = palette,
            )

            AnimatedVisibility(visible = transliteration != null) {
                ReaderSection(
                    label = stringResource(Res.string.detail_transliteration),
                    palette = palette,
                ) {
                    val text = transliteration.orEmpty()
                    ContentDirection(text) {
                        Text(
                            text = text,
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontStyle = FontStyle.Italic,
                                fontSize = 15.sp * settings.transliterationFontScale,
                                lineHeight = 1.6.em,
                            ),
                            color = palette.muted,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }

            AnimatedVisibility(visible = translation != null) {
                ReaderSection(
                    label = stringResource(Res.string.reader_meaning),
                    palette = palette,
                ) {
                    val text = translation.orEmpty()
                    ContentDirection(text) {
                        Text(
                            text = text,
                            modifier = Modifier.fillMaxWidth(),
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontFamily = FontFamily.Serif,
                                fontSize = 17.sp * settings.translationFontScale,
                                lineHeight = 1.6.em,
                            ),
                            color = palette.ink,
                        )
                    }
                }
            }

            dhikr.notes?.takeIf { it.isNotBlank() }?.let { notes ->
                ContentDirection(notes) {
                    Text(
                        text = notes,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 18.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.muted,
                    )
                }
            }
        }
    }
}

@Composable
private fun ArabicText(
    dhikr: Dhikr,
    settings: AppSettings,
    arabicFont: FontFamily,
    palette: ReaderPalette,
) {
    val arabicSource = dhikr.sourceReferenceArabic?.takeIf { settings.showReference && it.isNotBlank() }
    val englishSource = dhikr.sourceReference?.takeIf { settings.showReference && it.isNotBlank() }
    val hasSource = arabicSource != null || englishSource != null
    val text = remember(dhikr.arabicText, hasSource, palette.muted) {
        arabicWithFootnote(dhikr.arabicText, hasSource, palette)
    }

    // No frame: the Arabic uses the page's full width, like the meaning below it.
    Box(modifier = Modifier.fillMaxWidth()) {
        Column {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                SelectionContainer {
                    // Justified like the printed book: every line but the last runs edge to
                    // edge, so short lines don't leave a gap that looks like missing text.
                    Text(
                        text = text,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Justify,
                        style = TextStyle(
                            fontFamily = arabicFont,
                            fontSize = 28.sp * settings.arabicFontScale,
                            lineHeight = 52.sp * settings.arabicFontScale,
                            color = palette.ink,
                        ),
                    )
                }
            }
            if (hasSource) {
                val source = arabicSource ?: englishSource.orEmpty()
                val isArabic = arabicSource != null
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr,
                ) {
                    Column(modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.4f)
                                .height(1.dp)
                                .background(palette.goldSoft),
                        )
                        Text(
                            text = if (isArabic) "١ - $source" else "1 · $source",
                            modifier = Modifier.padding(top = 6.dp),
                            style = if (isArabic) {
                                TextStyle(fontFamily = arabicFont, fontSize = 16.sp, lineHeight = 1.7.em)
                            } else {
                                MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic)
                            },
                            color = palette.muted,
                        )
                    }
                }
            }
        }
    }
}

/** The Arabic text with a superscript footnote marker before its final full stop, as in print. */
internal fun arabicWithFootnote(text: String, hasSource: Boolean, palette: ReaderPalette): AnnotatedString {
    if (!hasSource) return AnnotatedString(text)
    val trimmed = text.trimEnd()
    val endsWithStop = trimmed.endsWith(".") || trimmed.endsWith("۔")
    val body = if (endsWithStop) trimmed.dropLast(1) else trimmed
    return buildAnnotatedString {
        append(body)
        withStyle(SpanStyle(fontSize = 0.5.em, baselineShift = BaselineShift.Superscript, color = palette.muted)) {
            append("(١)")
        }
        if (endsWithStop) append(trimmed.last())
    }
}

@Composable
private fun ReaderSection(
    label: String,
    palette: ReaderPalette,
    content: @Composable () -> Unit,
) {
    val locale = Locale.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        OrnamentDivider(palette = palette)
        Text(
            text = label.toUpperCase(locale),
            style = MaterialTheme.typography.labelSmall.copy(
                letterSpacing = 1.6.sp,
                fontWeight = FontWeight.Bold,
            ),
            color = palette.muted,
            modifier = Modifier.padding(bottom = 8.dp),
        )
        content()
    }
}

@Composable
private fun OrnamentDivider(
    palette: ReaderPalette,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, bottom = 10.dp)
            .clearAndSetSemantics {},
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            Modifier
                .weight(1f)
                .height(1.dp)
                .background(palette.goldSoft),
        )
        RubElHizb(
            color = palette.gold,
            modifier = Modifier.size(16.dp),
        )
        Box(
            Modifier
                .weight(1f)
                .height(1.dp)
                .background(palette.goldSoft),
        )
    }
}

@Composable
private fun RubElHizb(
    color: Color,
    modifier: Modifier = Modifier,
) {
    Spacer(
        modifier = modifier.drawWithCache {
            val center = Offset(size.width / 2f, size.height / 2f)
            val radius = size.minDimension / 2f
            val strokeWidth = 1.2.dp.toPx()
            val starPath = buildRubElHizbPath(center, radius)
            val stroke = Stroke(width = strokeWidth)
            onDrawBehind {
                drawRubElHizb(
                    color = color,
                    center = center,
                    radius = radius,
                    strokeWidth = strokeWidth,
                    starPath = starPath,
                    stroke = stroke,
                )
            }
        },
    )
}
