package com.yasir.hisnalmuslim.core.designsystem

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** The eight-pointed star (two overlapping squares) used as a section mark in printed mushafs. */
fun DrawScope.drawRubElHizb(
    color: Color,
    center: Offset,
    radius: Float,
    strokeWidth: Float,
) {
    // Where the edges of the two squares cross: R * cos(45°) / cos(22.5°).
    val inner = radius * 0.7654f
    val star = Path().apply {
        for (i in 0 until 16) {
            val angle = (i * PI / 8 - PI / 2).toFloat()
            val r = if (i % 2 == 0) radius else inner
            val x = center.x + r * cos(angle)
            val y = center.y + r * sin(angle)
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
    val stroke = Stroke(width = strokeWidth)
    drawPath(star, color, style = stroke)
    drawCircle(color, radius = radius * 0.3f, center = center, style = stroke)
}
