package com.yasir.hisnalmuslim.feature.reader

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import com.yasir.hisnalmuslim.core.designsystem.component.drawRubElHizb
import com.yasir.hisnalmuslim.core.model.Dhikr
import java.io.File
import java.util.Locale
import kotlin.math.max

/** What goes on a share card; resolved on the main thread, rendered off it. */
internal class ShareCardContent(
    val dhikr: Dhikr,
    val collectionTitle: String,
    val appName: String,
    val showSource: Boolean,
    val showTranslation: Boolean,
)

/** The card is laid out in dp on a 360 x 450 dp page and rendered at 3x: 1080 x 1350 px (4:5). */
private const val CardWidthDp = 360f
private const val CardHeightDp = 450f
private val CardDensity = Density(density = 3f, fontScale = 1f)

/**
 * Draws [content] as a 4:5 image in the reader's style and colours. Long duas get smaller text,
 * down to a readable minimum; returns null if the dhikr still doesn't fit, so the caller can share
 * it as text instead.
 */
internal fun renderShareCard(
    content: ShareCardContent,
    palette: ReaderPalette,
    arabicFont: FontFamily,
    textMeasurer: TextMeasurer,
): ImageBitmap? {
    val density = CardDensity
    val contentWidth = with(density) { (CardWidthDp.dp - Dims.SidePadding * 2).roundToPx() }
    val header = measureCardText(
        textMeasurer = textMeasurer,
        text = AnnotatedString(content.collectionTitle.uppercase(Locale.getDefault())),
        style = TextStyle(
            fontSize = 10.5.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.6.sp,
            color = palette.muted,
            textAlign = TextAlign.Center,
        ),
        width = contentWidth,
        density = density,
    )
    val mark = measureCardText(
        textMeasurer = textMeasurer,
        text = AnnotatedString(content.appName),
        style = TextStyle(fontSize = 10.5.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.4.sp, color = palette.muted),
        width = contentWidth,
        density = density,
        // Its own width, so the star + name pair can be centred together.
        fixedWidth = false,
    )
    val layout = FitScales.firstNotNullOfOrNull { scale ->
        measureCard(content, palette, arabicFont, textMeasurer, density, contentWidth, header, mark, scale)
    } ?: return null

    val width = with(density) { CardWidthDp.dp.roundToPx() }
    val height = with(density) { CardHeightDp.dp.roundToPx() }
    val bitmap = ImageBitmap(width, height)
    CanvasDrawScope().draw(density, LayoutDirection.Ltr, Canvas(bitmap), Size(width.toFloat(), height.toFloat())) {
        drawCard(layout, palette)
    }
    return bitmap
}

/** Writes [image] to the app cache (call off the main thread) and returns a shareable content URI. */
internal fun writeShareImage(context: Context, image: ImageBitmap, dhikrId: Long): Uri {
    val directory = File(context.cacheDir, "shared").apply { mkdirs() }
    // One file at a time is enough; clear out older cards.
    directory.listFiles()?.forEach { it.delete() }
    val file = File(directory, "dhikr-$dhikrId.png")
    val androidBitmap = image.asAndroidBitmap()
    try {
        file.outputStream().use { androidBitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    } finally {
        androidBitmap.recycle()
    }
    return FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
}

/** Opens the share sheet with the image at [uri], and [caption] for apps that take text too. */
internal fun shareImage(context: Context, uri: Uri, caption: String, chooserTitle: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "image/png"
        putExtra(Intent.EXTRA_STREAM, uri)
        putExtra(Intent.EXTRA_TEXT, caption)
        clipData = ClipData.newRawUri(null, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, chooserTitle))
}

private val FitScales = listOf(1f, 0.92f, 0.85f, 0.78f, 0.72f, 0.66f, 0.61f)

private class CardLayout(
    val header: TextLayoutResult,
    val arabic: TextLayoutResult,
    val source: TextLayoutResult?,
    val sourceIsArabic: Boolean,
    val meaning: TextLayoutResult?,
    val mark: TextLayoutResult,
    val density: Density,
)

private object Dims {
    val SidePadding = 24.dp
    val TopPadding = 28.dp
    val BottomPadding = 18.dp
    val HeaderGap = 14.dp
    val SourceGap = 8.dp
    val DividerTop = 14.dp
    val DividerBottom = 8.dp
    val StarRadius = 8.dp
    val MarkGap = 10.dp
}

private fun measureCardText(
    textMeasurer: TextMeasurer,
    text: AnnotatedString,
    style: TextStyle,
    width: Int,
    density: Density,
    direction: LayoutDirection = LayoutDirection.Ltr,
    fixedWidth: Boolean = true,
) = textMeasurer.measure(
    text = text,
    style = style,
    // Fixed width so centred and right-aligned text lines up with the card, not its own width.
    constraints = if (fixedWidth) Constraints.fixedWidth(width) else Constraints(maxWidth = width),
    layoutDirection = direction,
    density = density,
    skipCache = true,
)

private fun measureCard(
    content: ShareCardContent,
    palette: ReaderPalette,
    arabicFont: FontFamily,
    textMeasurer: TextMeasurer,
    density: Density,
    contentWidth: Int,
    header: TextLayoutResult,
    mark: TextLayoutResult,
    scale: Float,
): CardLayout? = with(density) {
    val dhikr = content.dhikr

    fun measure(
        text: AnnotatedString,
        style: TextStyle,
        direction: LayoutDirection = LayoutDirection.Ltr,
    ) = measureCardText(
        textMeasurer = textMeasurer,
        text = text,
        style = style,
        width = contentWidth,
        density = density,
        direction = direction,
    )

    val arabicSource = dhikr.sourceReferenceArabic?.takeIf { content.showSource && it.isNotBlank() }
    val englishSource = dhikr.sourceReference?.takeIf { content.showSource && it.isNotBlank() }
    val hasSource = arabicSource != null || englishSource != null
    val arabicSize = 24f * scale
    val arabic = measure(
        arabicWithFootnote(dhikr.arabicText, hasSource, palette),
        TextStyle(
            fontFamily = arabicFont,
            fontSize = arabicSize.sp,
            lineHeight = (arabicSize * 1.95f).sp,
            color = palette.ink,
            textAlign = TextAlign.Justify,
        ),
        LayoutDirection.Rtl,
    )
    val source = when {
        arabicSource != null -> measure(
            AnnotatedString("١ - $arabicSource"),
            TextStyle(
                fontFamily = arabicFont,
                fontSize = (11.5f * max(scale, 0.8f)).sp,
                lineHeight = 1.6.em,
                color = palette.muted,
                textAlign = TextAlign.Start,
            ),
            LayoutDirection.Rtl,
        )
        englishSource != null -> measure(
            AnnotatedString("1 · $englishSource"),
            TextStyle(
                fontSize = (9.5f * max(scale, 0.8f)).sp,
                fontStyle = FontStyle.Italic,
                color = palette.muted,
            ),
        )
        else -> null
    }
    val meaningText = dhikr.translation?.takeIf { content.showTranslation && it.isNotBlank() }
    val meaning = meaningText?.let {
        measure(
            AnnotatedString(it),
            TextStyle(
                fontFamily = FontFamily.Serif,
                fontSize = (12.5f * scale).sp,
                lineHeight = 1.6.em,
                color = palette.ink,
                textAlign = TextAlign.Center,
            ),
        )
    }

    val layout = CardLayout(header, arabic, source, arabicSource != null, meaning, mark, density)
    if (layout.contentHeight() > (CardHeightDp.dp - Dims.BottomPadding - Dims.MarkGap).toPx() - mark.size.height) {
        null
    } else {
        layout
    }
}

/** Bottom of the last block above the app mark, in px from the top of the card. */
private fun CardLayout.contentHeight(): Float = with(density) {
    var y = Dims.TopPadding.toPx() + header.size.height + Dims.HeaderGap.toPx()
    y += arabicBlockHeight()
    meaning?.let {
        y += Dims.DividerTop.toPx() + Dims.StarRadius.toPx() * 2 + Dims.DividerBottom.toPx() + it.size.height
    }
    y
}

/** The Arabic and its footnote, if any. */
private fun CardLayout.arabicBlockHeight(): Float = with(density) {
    var height = arabic.size.height.toFloat()
    source?.let { height += Dims.SourceGap.toPx() + it.size.height }
    height
}

private fun DrawScope.drawCard(layout: CardLayout, palette: ReaderPalette) = with(layout) {
    drawRect(palette.paper)

    // Corner ornament, as in the reader.
    val ornamentWidth = 270.dp.toPx()
    val ornamentHeight = ornamentWidth / OrnamentAspectRatio
    translate(left = -14.dp.toPx(), top = size.height - ornamentHeight + 14.dp.toPx()) {
        drawArabesque(color = palette.ornament, groove = palette.paper, width = ornamentWidth)
    }

    val side = Dims.SidePadding.toPx()
    val contentWidth = size.width - side * 2
    var y = Dims.TopPadding.toPx()

    drawText(header, topLeft = Offset(side, y))
    y += header.size.height + Dims.HeaderGap.toPx()
    // Centre the Arabic and meaning in the space left between the header and the app mark.
    val bodyBottom = size.height - Dims.BottomPadding.toPx() - mark.size.height - Dims.MarkGap.toPx()
    y += max(0f, (bodyBottom - contentHeight()) / 2f)

    // The Arabic as plain text across the full width, as in the reader.
    var arabicY = y
    drawText(arabic, topLeft = Offset(side, arabicY))
    arabicY += arabic.size.height
    source?.let {
        arabicY += Dims.SourceGap.toPx() / 2
        val ruleWidth = contentWidth * 0.4f
        // The short rule above a footnote sits on the side the footnote starts from.
        val ruleStart = if (sourceIsArabic) side + contentWidth - ruleWidth else side
        drawLine(palette.goldSoft, Offset(ruleStart, arabicY), Offset(ruleStart + ruleWidth, arabicY), 1.dp.toPx())
        arabicY += Dims.SourceGap.toPx() / 2
        drawText(it, topLeft = Offset(side, arabicY))
    }
    y += arabicBlockHeight()

    meaning?.let {
        y += Dims.DividerTop.toPx()
        val star = Dims.StarRadius.toPx()
        val centerX = size.width / 2f
        val lineY = y + star
        drawLine(palette.goldSoft, Offset(side, lineY), Offset(centerX - star - 8.dp.toPx(), lineY), 1.dp.toPx())
        drawLine(palette.goldSoft, Offset(centerX + star + 8.dp.toPx(), lineY), Offset(size.width - side, lineY), 1.dp.toPx())
        drawRubElHizb(palette.gold, Offset(centerX, lineY), star * 0.9f, 1.1.dp.toPx())
        y += star * 2 + Dims.DividerBottom.toPx()
        drawText(it, topLeft = Offset(side, y))
    }

    // App mark: star + name, centred at the bottom.
    val markStar = 6.dp.toPx()
    val markGap = 6.dp.toPx()
    val markWidth = markStar * 2 + markGap + mark.size.width
    val markY = size.height - Dims.BottomPadding.toPx() - mark.size.height
    val markX = (size.width - markWidth) / 2f
    drawRubElHizb(palette.gold, Offset(markX + markStar, markY + mark.size.height / 2f), markStar, 1.dp.toPx())
    drawText(mark, topLeft = Offset(markX + markStar * 2 + markGap, markY))
}
