package com.yasir.hisnalmuslim.core.designsystem

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.LayoutDirection
import kotlin.math.abs
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val ButtonSize = 48.dp

/**
 * For a page inside the tab pager: how far it sits from the centre of the screen, in pages
 * (0 when it is the page on screen). Null anywhere else.
 */
val LocalTabPageOffset = staticCompositionLocalOf<(() -> Float)?> { null }
private val BarHeight = 64.dp
private val BarSidePadding = 16.dp

/**
 * A page whose header is not a bar: round buttons and a small centred title float over the
 * content, which scrolls underneath them (after Claude Duet). A soft fade at the top keeps
 * the title readable over the content passing below.
 *
 * [contentPadding] is the padding the nav host hands each page (status bar at the top,
 * navigation pill at the bottom). [content] receives the padding its list should use so its
 * first item starts below the floating header.
 */
@Composable
fun FloatingTopBarScaffold(
    contentPadding: PaddingValues,
    title: String?,
    containerColor: Color,
    modifier: Modifier = Modifier,
    navigation: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current
    val statusBar = contentPadding.calculateTopPadding()
    val listPadding = PaddingValues(
        start = contentPadding.calculateStartPadding(layoutDirection),
        top = statusBar + BarHeight + 4.dp,
        end = contentPadding.calculateEndPadding(layoutDirection),
        bottom = contentPadding.calculateBottomPadding(),
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(containerColor),
    ) {
        content(listPadding)

        // On a tab page the header stays put while the page slides beneath it, and fades out
        // as the next tab's header fades in, as in Claude Duet. It is dropped once it has faded
        // so its buttons can't take taps meant for the page on screen.
        val pageOffset = LocalTabPageOffset.current
        val headerShown by remember(pageOffset) {
            derivedStateOf { pageOffset == null || abs(pageOffset()) < HeaderFadeDistance }
        }
        if (!headerShown) return@Box
        val rtl = layoutDirection == LayoutDirection.Rtl
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    if (pageOffset != null) {
                        val offset = pageOffset()
                        translationX = (if (rtl) -offset else offset) * size.width
                        alpha = (1f - abs(offset) / HeaderFadeDistance).coerceIn(0f, 1f)
                    }
                },
        ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(statusBar + BarHeight + 20.dp)
                .background(
                    Brush.verticalGradient(
                        0f to containerColor,
                        0.55f to containerColor.copy(alpha = 0.85f),
                        1f to containerColor.copy(alpha = 0f),
                    ),
                ),
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = statusBar)
                .height(BarHeight)
                .padding(horizontal = BarSidePadding),
        ) {
            navigation?.let {
                Box(modifier = Modifier.align(Alignment.CenterStart)) { it() }
            }
            title?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = LocalAppFonts.current.topBarTitle,
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = ButtonSize + 12.dp),
                )
            }
            actions?.let {
                Row(
                    modifier = Modifier.align(Alignment.CenterEnd),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    content = it,
                )
            }
        }
        }
    }
}

private const val HeaderFadeDistance = 0.7f

/** A round floating button with a soft shadow, as used in [FloatingTopBarScaffold]. */
@Composable
fun FloatingIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 22.dp,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = floatingSurfaceColor(),
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = 4.dp,
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)),
        modifier = modifier.size(ButtonSize),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                modifier = Modifier.size(iconSize),
            )
        }
    }
}

/** Surface colour for floating controls: near white in light themes, lifted grey in dark. */
@Composable
fun floatingSurfaceColor(): Color {
    val colors = MaterialTheme.colorScheme
    return if (colors.background.luminance() < 0.5f) {
        colors.surfaceContainerHighest
    } else {
        colors.surfaceContainerLowest
    }
}
