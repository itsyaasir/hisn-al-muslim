package com.yasir.hisnalmuslim.feature.reader

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * A large islimi-style arabesque: bold scrolling vines that curl into tapered spirals, with
 * hooked split-palmette (rumi) leaves, each shape carved with an inset line. Drawn in code so it
 * stays crisp and takes the reader palette's colours.
 *
 * Designed in a 400 x 330 space ([OrnamentAspectRatio]) whose bottom-left corner sits in the
 * corner of the screen. [groove] should be the background colour: it cuts the carved lines.
 */
@Composable
fun ArabesqueOrnament(
    color: Color,
    groove: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        drawArabesque(color = color, groove = groove, width = size.width)
    }
}

private val StemOuterStroke = Stroke(width = 16f, cap = StrokeCap.Round)
private val StemInnerStroke = Stroke(width = 2f, cap = StrokeCap.Round)
private val CarvedGrooveStroke = Stroke(width = 7f, join = StrokeJoin.Round)
private val CarvedFillStroke = Stroke(width = 3.5f, join = StrokeJoin.Round)

/**
 * Draws the ornament with its top-left at the current origin, [width] pixels wide (height is
 * width / [OrnamentAspectRatio]). Usable from any DrawScope, including offscreen share images.
 */
fun DrawScope.drawArabesque(color: Color, groove: Color, width: Float) {
    val shapes = DefaultOrnamentShapes
    scale(scale = width / DesignWidth, pivot = Offset.Zero) {
        shapes.stems.forEach { stem ->
            drawPath(stem, color, style = StemOuterStroke)
            drawPath(stem, groove, style = StemInnerStroke)
        }
        shapes.bands.forEach { band -> carved(band, color, groove) }
        shapes.leaves.forEach { leaf ->
            translate(leaf.x, leaf.y) {
                rotate(degrees = leaf.degrees, pivot = Offset.Zero) {
                    scale(scale = leaf.scale, pivot = Offset.Zero) {
                        carved(RumiLeaf, color, groove)
                    }
                }
            }
        }
    }
}

private val DefaultOrnamentShapes by lazy { OrnamentShapes.build() }

/** Width / height of the ornament's design space. */
const val OrnamentAspectRatio = 400f / 330f

private const val DesignWidth = 400f

/** Fills [path], then cuts a line just inside its edge, like a carved relief. */
private fun DrawScope.carved(path: Path, color: Color, groove: Color) {
    drawPath(path, color)
    drawPath(path, groove, style = CarvedGrooveStroke)
    drawPath(path, color, style = CarvedFillStroke)
}

private class Leaf(val x: Float, val y: Float, val degrees: Float, val scale: Float)

private class OrnamentShapes(val bands: List<Path>, val stems: List<Path>, val leaves: List<Leaf>) {
    companion object {
        fun build() = OrnamentShapes(
            bands = listOf(
                spiral(cx = 125f, cy = 250f, radius = 140f, turns = 1.35f, clockwise = false, start = 0.35f, width = 50f, shrink = 0.9f),
                spiral(cx = 290f, cy = 180f, radius = 80f, turns = 1.4f, clockwise = true, start = 3.2f, width = 34f, shrink = 0.9f),
                spiral(cx = 55f, cy = 95f, radius = 62f, turns = 1.25f, clockwise = true, start = 5.0f, width = 24f),
                spiral(cx = 355f, cy = 275f, radius = 48f, turns = 1.3f, clockwise = false, start = 0.9f, width = 20f),
                spiral(cx = 190f, cy = 95f, radius = 40f, turns = 1.3f, clockwise = false, start = 2.2f, width = 16f),
            ),
            stems = listOf(
                curve(175f, 330f, 175f, 260f, 230f, 215f, 285f, 175f),
                curve(240f, 330f, 255f, 300f, 320f, 290f, 355f, 275f),
                curve(15f, 230f, 10f, 170f, 30f, 120f, 55f, 95f),
                curve(150f, 140f, 160f, 110f, 175f, 100f, 190f, 95f),
            ),
            leaves = listOf(
                Leaf(150f, 120f, -50f, 1.25f),
                Leaf(290f, 85f, -15f, 1.0f),
                Leaf(330f, 190f, 40f, 0.8f),
                Leaf(70f, 300f, -95f, 1.1f),
                Leaf(20f, 175f, -80f, 0.9f),
                Leaf(225f, 250f, 150f, 0.9f),
                Leaf(110f, 40f, -20f, 0.7f),
                Leaf(380f, 230f, -70f, 0.6f),
                Leaf(250f, 140f, 200f, 0.75f),
                Leaf(160f, 300f, -130f, 0.8f),
            ),
        )

        /**
         * A vine that curls inward: it swells from a point at its outer end, then thins to a fine
         * tip at the centre of the curl.
         */
        private fun spiral(
            cx: Float,
            cy: Float,
            radius: Float,
            turns: Float,
            clockwise: Boolean,
            start: Float,
            width: Float,
            shrink: Float = 0.85f,
        ): Path {
            val steps = 120
            val direction = if (clockwise) 1f else -1f
            val points = List(steps + 1) { i ->
                val t = i / steps.toFloat()
                val angle = start + direction * t * turns * 2f * PI.toFloat()
                val r = radius * (1f - shrink * t)
                Offset(cx + r * cos(angle), cy + r * sin(angle))
            }
            val left = ArrayList<Offset>(points.size)
            val right = ArrayList<Offset>(points.size)
            points.forEachIndexed { i, point ->
                val t = i / steps.toFloat()
                val prev = points[max(0, i - 1)]
                val next = points[min(steps, i + 1)]
                val dx = next.x - prev.x
                val dy = next.y - prev.y
                val length = hypot(dx, dy).coerceAtLeast(0.0001f)
                val half = width * (0.2f + 0.8f * min(1f, t / 0.18f)) * (1f - 0.82f * t) / 2f
                left += Offset(point.x - dy / length * half, point.y + dx / length * half)
                right += Offset(point.x + dy / length * half, point.y - dx / length * half)
            }
            return Path().apply {
                moveTo(left.first().x, left.first().y)
                left.drop(1).forEach { lineTo(it.x, it.y) }
                right.asReversed().forEach { lineTo(it.x, it.y) }
                close()
            }
        }

        private fun curve(
            x0: Float, y0: Float,
            x1: Float, y1: Float,
            x2: Float, y2: Float,
            x3: Float, y3: Float,
        ) = Path().apply {
            moveTo(x0, y0)
            cubicTo(x1, y1, x2, y2, x3, y3)
        }
    }
}

/** A hooked split-palmette (rumi) leaf whose tip curls back on itself. */
private val RumiLeaf = Path().apply {
    moveTo(0f, 0f)
    cubicTo(10f, -30f, 50f, -50f, 90f, -30f)
    cubicTo(110f, -20f, 108f, 5f, 88f, 8f)
    cubicTo(74f, 10f, 70f, -4f, 80f, -10f)
    cubicTo(60f, -20f, 30f, -15f, 0f, 0f)
    close()
}
