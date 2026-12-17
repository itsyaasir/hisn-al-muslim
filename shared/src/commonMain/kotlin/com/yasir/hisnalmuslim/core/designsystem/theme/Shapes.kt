package com.yasir.hisnalmuslim.core.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val HisnulMuslimShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

private val GroupedOuterRadius = 28.dp
private val GroupedInnerRadius = 8.dp

private val GroupedSingleShape = RoundedCornerShape(GroupedOuterRadius)
private val GroupedTopShape = RoundedCornerShape(
    topStart = GroupedOuterRadius,
    topEnd = GroupedOuterRadius,
    bottomStart = GroupedInnerRadius,
    bottomEnd = GroupedInnerRadius,
)
private val GroupedMiddleShape = RoundedCornerShape(GroupedInnerRadius)
private val GroupedBottomShape = RoundedCornerShape(
    topStart = GroupedInnerRadius,
    topEnd = GroupedInnerRadius,
    bottomStart = GroupedOuterRadius,
    bottomEnd = GroupedOuterRadius,
)

/** Cached rounded corners for stacked grouped list rows (single, top, middle, bottom). */
fun groupedItemShape(index: Int, count: Int): RoundedCornerShape = when {
    count <= 1 -> GroupedSingleShape
    index == 0 -> GroupedTopShape
    index == count - 1 -> GroupedBottomShape
    else -> GroupedMiddleShape
}
