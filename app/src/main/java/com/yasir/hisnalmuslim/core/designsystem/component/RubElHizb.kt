package com.yasir.hisnalmuslim.core.designsystem.component

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Where the edges of the two squares cross: R * cos(45°) / cos(22.5°).
private const val INNER_RADIUS_RATIO = 0.7654f

private val UnitStarX = FloatArray(16) { i ->
    val angle = i * PI / 8 - PI / 2
    val r = if (i % 2 == 0) 1f else INNER_RADIUS_RATIO
    (r * cos(angle)).toFloat()
}

private val UnitStarY = FloatArray(16) { i ->
    val angle = i * PI / 8 - PI / 2
    val r = if (i % 2 == 0) 1f else INNER_RADIUS_RATIO
    (r * sin(angle)).toFloat()
}

fun buildRubElHizbPath(center: Offset, radius: Float): Path = Path().apply {
    moveTo(center.x + radius * UnitStarX[0], center.y + radius * UnitStarY[0])
    for (i in 1 until 16) {
        lineTo(center.x + radius * UnitStarX[i], center.y + radius * UnitStarY[i])
    }
    close()
}

/** The eight-pointed star (two overlapping squares) used as a section mark in printed mushafs. */
fun DrawScope.drawRubElHizb(
    color: Color,
    center: Offset,
    radius: Float,
    strokeWidth: Float,
    starPath: Path = buildRubElHizbPath(center, radius),
    stroke: Stroke = Stroke(width = strokeWidth),
) {
    drawPath(starPath, color, style = stroke)
    drawCircle(color, radius = radius * 0.3f, center = center, style = stroke)
}
