package com.yasir.hisnalmuslim.core.designsystem.component

import com.yasir.hisnalmuslim.core.designsystem.theme.LocalAppFonts
import com.yasir.hisnalmuslim.core.designsystem.theme.LocalMotionPreferences
import com.yasir.hisnalmuslim.core.designsystem.theme.isLight

import androidx.compose.ui.backhandler.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import kotlinx.coroutines.flow.first
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

private val ButtonSize = 48.dp
private val BarHeight = 64.dp
private val BarSidePadding = 16.dp
private val ChipsRowHeight = 52.dp
private const val HeaderFadeDistance = 0.7f

/**
 * For a page inside the tab pager: how far it sits from the centre of the screen, in pages
 * (0 when it is the page on screen). Null anywhere else.
 */
val LocalTabPageOffset = staticCompositionLocalOf<(() -> Float)?> { null }

/**
 * Search that opens in the header itself, as in Claude Duet: the round search button grows
 * into a search field, a close button slides in beside it, and optional [chips] appear
 * underneath. The page shows results in place of its content while [active].
 */
@Immutable
class FloatingSearch(
    val active: Boolean,
    val query: String,
    val onQueryChange: (String) -> Unit,
    val onOpen: () -> Unit,
    val onClose: () -> Unit,
    val placeholder: String,
    val openLabel: String,
    val closeLabel: String,
    val chips: (@Composable RowScope.() -> Unit)? = null,
)

/**
 * A page whose header is not a bar: round buttons and a small centred title float over the
 * content, which scrolls underneath them (after Claude Duet). A soft fade at the top keeps
 * the title readable over the content passing below.
 *
 * [contentPadding] is the padding the nav host hands each page (status bar at the top,
 * navigation pill at the bottom). [content] receives the padding its list should use so its
 * first item starts below the floating header. With [search], the search button sits at the
 * end of the header, after [actions].
 */
@Composable
fun FloatingTopBarScaffold(
    contentPadding: PaddingValues,
    title: String?,
    containerColor: Color,
    modifier: Modifier = Modifier,
    navigation: (@Composable () -> Unit)? = null,
    actions: (@Composable RowScope.() -> Unit)? = null,
    search: FloatingSearch? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    val layoutDirection = LocalLayoutDirection.current
    val motionPreferences = LocalMotionPreferences.current
    val statusBar = contentPadding.calculateTopPadding()
    val searchProgress by animateFloatAsState(
        targetValue = if (search?.active == true) 1f else 0f,
        animationSpec = motionPreferences.searchMorph(),
        label = "header_search",
    )
    val chipsHeight = if (search?.chips != null) ChipsRowHeight * searchProgress else 0.dp
    val listPadding = PaddingValues(
        start = contentPadding.calculateStartPadding(layoutDirection),
        top = statusBar + BarHeight + 4.dp + chipsHeight,
        end = contentPadding.calculateEndPadding(layoutDirection),
        bottom = contentPadding.calculateBottomPadding(),
    )

    // On a tab page the header stays put while the page slides beneath it, and fades out
    // as the next tab's header fades in, as in Claude Duet. It is dropped once it has faded
    // so its buttons can't take taps meant for the page on screen.
    val pageOffset = LocalTabPageOffset.current
    val headerShown by remember(pageOffset) {
        derivedStateOf { pageOffset == null || abs(pageOffset()) < HeaderFadeDistance }
    }
    val onScreen by remember(pageOffset) {
        derivedStateOf { pageOffset == null || abs(pageOffset()) < 0.01f }
    }
    BackHandler(enabled = search?.active == true && onScreen) { search?.onClose?.invoke() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(containerColor),
    ) {
        content(listPadding)

        if (!headerShown) return@Box
        val rtl = layoutDirection == LayoutDirection.Rtl
        val headerScrim = remember(containerColor) {
            Brush.verticalGradient(
                0f to containerColor,
                0.55f to containerColor.copy(alpha = 0.85f),
                1f to containerColor.copy(alpha = 0f),
            )
        }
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
                    .height(statusBar + BarHeight + 20.dp + chipsHeight)
                    .background(headerScrim),
            )

            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = statusBar)
                    .height(BarHeight)
                    .padding(horizontal = BarSidePadding),
            ) {
                // Title, back button and other actions fade and lift away as search opens.
                if (searchProgress < 0.999f) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                alpha = 1f - searchProgress
                                translationY = -8.dp.toPx() * searchProgress
                            },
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
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = if (search != null) ButtonSize + 8.dp else 0.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                content = it,
                            )
                        }
                    }
                }

                if (search != null) {
                    val closeSpace = ButtonSize + 8.dp
                    HeaderSearchField(
                        search = search,
                        progress = searchProgress,
                        currentProgress = { searchProgress },
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = closeSpace * searchProgress)
                            .width(lerp(ButtonSize, maxWidth - closeSpace, searchProgress))
                            .height(ButtonSize),
                    )
                    if (searchProgress > 0.001f) {
                        FloatingIconButton(
                            icon = AppIcons.Close,
                            contentDescription = search.closeLabel,
                            onClick = search.onClose,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .graphicsLayer {
                                    val slide = (ButtonSize + BarSidePadding).toPx() * (1f - searchProgress)
                                    translationX = if (rtl) -slide else slide
                                    alpha = searchProgress
                                },
                        )
                    }
                }
            }

            val chips = search?.chips
            if (chips != null && searchProgress > 0.001f) {
                Row(
                    modifier = Modifier
                        .padding(top = statusBar + BarHeight)
                        .height(ChipsRowHeight)
                        .fillMaxWidth()
                        .graphicsLayer {
                            alpha = searchProgress
                            translationY = -6.dp.toPx() * (1f - searchProgress)
                        }
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = BarSidePadding),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    content = chips,
                )
            }
        }
    }
}

/**
 * The round search button and, as [progress] goes to 1, the search field it grows into.
 */
@Composable
private fun HeaderSearchField(
    search: FloatingSearch,
    progress: Float,
    currentProgress: () -> Float,
    modifier: Modifier = Modifier,
) {
    val focusRequester = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    val showField = search.active || progress > 0.001f

    // Saved, so coming back to an open search (from the reader, or after rotating) doesn't
    // pull the keyboard up again: only opening and closing search move focus.
    var wasActive by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(search.active) {
        if (search.active && !wasActive) {
            // Bringing up the keyboard costs a few frames; wait for the field to finish
            // growing so the morph isn't swallowed by that stall.
            snapshotFlow { currentProgress() }.first { it > 0.95f }
            focusRequester.requestFocus()
            keyboard?.show()
        } else if (!search.active && wasActive) {
            keyboard?.hide()
            focusManager.clearFocus()
        }
        wasActive = search.active
    }

    Surface(
        shape = CircleShape,
        color = floatingSurfaceColor(),
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = FloatingShadow,
        border = floatingBorder(),
        modifier = modifier
            .clip(CircleShape)
            .clickable(enabled = !search.active, role = Role.Button, onClick = search.onOpen),
    ) {
        Row(
            modifier = Modifier.padding(start = 13.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = AppIcons.Search,
                contentDescription = if (search.active) null else search.openLabel,
                modifier = Modifier.size(22.dp),
            )
            if (showField) {
                Spacer(Modifier.width(10.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .graphicsLayer { alpha = progress },
                    contentAlignment = Alignment.CenterStart,
                ) {
                    val textStyle = MaterialTheme.typography.bodyLarge.copy(
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    if (search.query.isEmpty()) {
                        Text(
                            text = search.placeholder,
                            style = textStyle,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    BasicTextField(
                        value = search.query,
                        onValueChange = search.onQueryChange,
                        singleLine = true,
                        textStyle = textStyle,
                        cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { keyboard?.hide() }),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(focusRequester),
                    )
                }
            }
        }
    }
}

/**
 * Floating controls sit just above the page, as in Claude Duet: a hairline border and the
 * faintest shadow rather than a visible halo.
 */
val FloatingShadow = 1.dp

@Composable
fun floatingBorder(): BorderStroke =
    BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.8f))

/**
 * Several header actions in one pill, as Claude Duet groups its top-right buttons. Fill it
 * with [FloatingGroupIconButton]s.
 */
@Composable
fun FloatingButtonGroup(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    Surface(
        shape = CircleShape,
        color = floatingSurfaceColor(),
        contentColor = MaterialTheme.colorScheme.onSurface,
        shadowElevation = FloatingShadow,
        border = floatingBorder(),
        modifier = modifier.height(ButtonSize),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = content,
        )
    }
}

/**
 * A short hairline between two actions in a [FloatingButtonGroup], so the pill reads as
 * separate buttons before anyone taps it.
 */
@Composable
fun FloatingGroupDivider() {
    Box(
        modifier = Modifier
            .width(0.5.dp)
            .height(ButtonSize / 2)
            .background(MaterialTheme.colorScheme.outlineVariant),
    )
}

/** One action inside a [FloatingButtonGroup]. */
@Composable
fun FloatingGroupIconButton(
    icon: ImageVector,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconSize: Dp = 22.dp,
) {
    Box(
        modifier = modifier
            .size(width = 44.dp, height = ButtonSize)
            .clip(CircleShape)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize),
        )
    }
}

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
        shadowElevation = FloatingShadow,
        border = floatingBorder(),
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
    return if (colors.isLight()) {
        colors.surfaceContainerLowest
    } else {
        colors.surfaceContainerHighest
    }
}
