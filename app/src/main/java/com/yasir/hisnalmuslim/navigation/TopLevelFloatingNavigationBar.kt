package com.yasir.hisnalmuslim.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.core.designsystem.LocalMotionPreferences
import com.yasir.hisnalmuslim.core.designsystem.floatingSurfaceColor
import kotlin.math.roundToInt

// Sized after Claude Duet's bar: a 60dp pill, a 50dp selected pill inset 5dp, icons only.
private val BarPadding = 5.dp
private val ItemWidth = 74.dp
private val ItemHeight = 50.dp
private val IconSize = 24.dp

/**
 * A compact floating pill of icon-only tabs, driven by the tab [pagerState]: the selected pill
 * sits wherever the pages are, so it moves in step with them. Dragging along the pill scrubs
 * the pages under the finger ([onScrub] gets the position in tabs, [onScrubEnd] on release).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopLevelFloatingNavigationBar(
    visible: Boolean,
    pagerState: PagerState,
    onSelect: (Int) -> Unit,
    onReselect: (Int) -> Unit,
    onScrub: (Float) -> Unit,
    onScrubEnd: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val motionPreferences = LocalMotionPreferences.current
    val layoutDirection = LocalLayoutDirection.current
    val systemBarsInsets = WindowInsets.systemBars.asPaddingValues()
    val cutoutInsets = WindowInsets.displayCutout.asPaddingValues()
    val destinations = TopLevelDestination.entries
    val selectedIndex by remember(pagerState) { derivedStateOf { pagerState.currentPage } }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(animationSpec = motionPreferences.expressiveSpatial()) { it } +
            fadeIn(animationSpec = motionPreferences.expressiveFastEffect()),
        exit = slideOutVertically(animationSpec = motionPreferences.expressiveSpatial()) { it } +
            fadeOut(animationSpec = motionPreferences.expressiveFastEffect()),
        modifier = modifier.fillMaxWidth(),
    ) {
        val colors = MaterialTheme.colorScheme
        val dark = colors.background.luminance() < 0.5f
        val containerColor = floatingSurfaceColor()
        val indicatorColor = if (dark) {
            colors.onSurface.copy(alpha = 0.14f).compositeOver(containerColor)
        } else {
            colors.surfaceContainerHigh
        }
        val indicatorOutline = colors.outline.copy(alpha = if (dark) 0.55f else 0.45f)
        val haptics = LocalHapticFeedback.current
        val itemWidthPx = with(LocalDensity.current) { ItemWidth.toPx() }
        val currentOnScrub by rememberUpdatedState(onScrub)
        val currentOnScrubEnd by rememberUpdatedState(onScrubEnd)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = cutoutInsets.calculateStartPadding(layoutDirection),
                    end = cutoutInsets.calculateEndPadding(layoutDirection),
                    top = 8.dp,
                    bottom = systemBarsInsets.calculateBottomPadding() + 10.dp,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                shape = CircleShape,
                color = containerColor,
                shadowElevation = 6.dp,
                border = BorderStroke(0.5.dp, colors.outlineVariant.copy(alpha = 0.6f)),
            ) {
                Box(
                    modifier = Modifier
                        .padding(BarPadding)
                        // Slide along the pill to scrub between tabs, as in Claude Duet. The drag
                        // is relative, so the pages never jump when the finger lands.
                        .pointerInput(pagerState, layoutDirection, itemWidthPx) {
                            val lastIndex = destinations.lastIndex
                            val direction = if (layoutDirection == LayoutDirection.Ltr) 1f else -1f
                            var position = 0f
                            var tickedPage = 0
                            detectHorizontalDragGestures(
                                onDragStart = {
                                    position = pagerState.currentPage + pagerState.currentPageOffsetFraction
                                    tickedPage = pagerState.currentPage
                                },
                                onDragEnd = { currentOnScrubEnd() },
                                onDragCancel = { currentOnScrubEnd() },
                                onHorizontalDrag = { change, dragAmount ->
                                    change.consume()
                                    position = (position + direction * dragAmount / itemWidthPx)
                                        .coerceIn(0f, lastIndex.toFloat())
                                    currentOnScrub(position)
                                    val nearest = position.roundToInt()
                                    if (nearest != tickedPage) {
                                        tickedPage = nearest
                                        haptics.performHapticFeedback(HapticFeedbackType.SegmentTick)
                                    }
                                },
                            )
                        },
                ) {
                    Box(
                        modifier = Modifier
                            .offset {
                                val position = pagerState.currentPage + pagerState.currentPageOffsetFraction
                                IntOffset((position * itemWidthPx).roundToInt(), 0)
                            }
                            .size(ItemWidth, ItemHeight)
                            .clip(CircleShape)
                            .background(indicatorColor)
                            .border(1.dp, indicatorOutline, CircleShape),
                    )
                    Row(modifier = Modifier.selectableGroup()) {
                        destinations.forEachIndexed { index, destination ->
                            NavItem(
                                destination = destination,
                                selected = index == selectedIndex,
                                onClick = {
                                    if (index == selectedIndex) onReselect(index) else onSelect(index)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NavItem(
    destination: TopLevelDestination,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val motionPreferences = LocalMotionPreferences.current
    val label = stringResource(destination.labelRes)
    TooltipBox(
        positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
        tooltip = { PlainTooltip { Text(label) } },
        state = rememberTooltipState(),
    ) {
        Box(
            modifier = Modifier
                .size(ItemWidth, ItemHeight)
                .clip(CircleShape)
                .selectable(selected = selected, role = Role.Tab, onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Crossfade(
                targetState = selected,
                animationSpec = motionPreferences.expressiveFastEffect(),
                label = "nav_icon",
            ) { isSelected ->
                Icon(
                    imageVector = if (isSelected) destination.selectedIcon else destination.icon,
                    contentDescription = label,
                    tint = if (isSelected) {
                        MaterialTheme.colorScheme.onSurface
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    modifier = Modifier.size(IconSize),
                )
            }
        }
    }
}
