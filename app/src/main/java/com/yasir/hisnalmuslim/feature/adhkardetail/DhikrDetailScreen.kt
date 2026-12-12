package com.yasir.hisnalmuslim.feature.adhkardetail

import androidx.compose.ui.unit.em
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.foundation.layout.BoxWithConstraints
import android.content.ClipData
import android.content.Context
import android.content.Intent
import androidx.activity.compose.LocalActivity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.border
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.material3.LocalContentColor
import com.yasir.hisnalmuslim.core.designsystem.ArabesqueOrnament
import com.yasir.hisnalmuslim.core.designsystem.OrnamentAspectRatio
import com.yasir.hisnalmuslim.core.designsystem.readerPalette
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBackIos
import androidx.compose.material.icons.outlined.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalMinimumInteractiveComponentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.snapshotFlow
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.core.designsystem.ContentDirection
import com.yasir.hisnalmuslim.core.designsystem.EmptyStateCard
import com.yasir.hisnalmuslim.core.designsystem.LocalAppFonts
import com.yasir.hisnalmuslim.core.designsystem.LocalExpressiveShapes
import com.yasir.hisnalmuslim.core.designsystem.LocalMotionPreferences
import com.yasir.hisnalmuslim.core.designsystem.mergePaddingValues
import com.yasir.hisnalmuslim.core.model.CollectionTitleLanguage
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.model.displayCollectionTitle
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.widget.Toast
import androidx.compose.material.icons.outlined.Image
import androidx.compose.ui.text.rememberTextMeasurer
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun DhikrDetailScreen(
    dhikrId: Long,
    collectionId: Long,
    contentPadding: PaddingValues,
    onBack: () -> Unit,
    viewModel: DhikrDetailViewModel = hiltViewModel(),
) {
    LaunchedEffect(dhikrId, collectionId) {
        viewModel.bind(
            dhikrId = dhikrId,
            collectionId = collectionId,
        )
    }

    val activity = LocalActivity.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val clipboard = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val appFonts = LocalAppFonts.current
    val topBarTitleFont = appFonts.topBarTitle
    val arabicFont = appFonts.arabic
    val layoutDirection = LocalLayoutDirection.current
    val expressiveShapes = LocalExpressiveShapes.current
    val motionPreferences = LocalMotionPreferences.current
    val palette = readerPalette()
    val shareTextMeasurer = rememberTextMeasurer()
    val pagerState = rememberPagerState(pageCount = { uiState.collectionDhikr.size })
    val pageScrollStates = remember(uiState.collectionDhikr.size) { mutableStateMapOf<Int, ScrollState>() }
    val headerTitle = uiState.dhikr?.displayCollectionTitle(uiState.settings).orEmpty()
    val isArabicHeaderTitle = uiState.settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC
    val headerTitleFont = if (isArabicHeaderTitle) {
        arabicFont
    } else {
        topBarTitleFont
    }
    val currentPageScroll = pageScrollStates[pagerState.currentPage]?.value ?: 0
    val collapseProgress by animateFloatAsState(
        targetValue = (currentPageScroll / 144f).coerceIn(0f, 1f),
        animationSpec = motionPreferences.expressiveFastEffect(),
        label = "detailHeaderCollapseProgress",
    )

    DisposableEffect(viewModel, collectionId, activity) {
        onDispose {
            if (activity?.isChangingConfigurations == true) return@onDispose
            viewModel.clearCollectionProgress(collectionId)
        }
    }

    LaunchedEffect(uiState.currentIndex, uiState.collectionDhikr.size) {
        if (uiState.collectionDhikr.isEmpty()) return@LaunchedEffect
        if (pagerState.currentPage != uiState.currentIndex) {
            pagerState.scrollToPage(uiState.currentIndex)
        }
    }

    LaunchedEffect(pagerState, uiState.collectionDhikr) {
        snapshotFlow { pagerState.currentPage }
            .collect { page ->
                uiState.collectionDhikr.getOrNull(page)?.let { dhikrItem ->
                    viewModel.selectDhikr(dhikrItem.id)
                }
            }
    }

    val screenInsets = contentPadding
    val pageInsets = mergePaddingValues(
        PaddingValues(start = 20.dp, top = 28.dp, end = 20.dp, bottom = 124.dp),
        PaddingValues(bottom = contentPadding.calculateBottomPadding()),
        layoutDirection,
    )

    if (uiState.collectionDhikr.isEmpty()) {
        EmptyStateCard(
            title = stringResource(R.string.detail_not_found_title),
            subtitle = stringResource(R.string.detail_not_found_subtitle),
            modifier = Modifier
                .padding(screenInsets)
                .padding(20.dp),
        )
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.paper),
    ) {
        ArabesqueOrnament(
            color = palette.ornament,
            groove = palette.paper,
            modifier = Modifier
                // Always the bottom-left corner, in Arabic too.
                .align(AbsoluteAlignment.BottomLeft)
                .absoluteOffset(x = (-20).dp, y = 20.dp)
                .size(width = 290.dp, height = (290 / OrnamentAspectRatio).dp),
        )
        CompositionLocalProvider(LocalContentColor provides palette.ink) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter,
            ) {
                DetailScrollableHeader(
                    title = headerTitle,
                    fontFamily = headerTitleFont,
                    isArabicTitle = isArabicHeaderTitle,
                    onBack = onBack,
                    isFavorite = uiState.isFavorite,
                    onToggleFavorite = { viewModel.toggleFavorite() },
                    onCopy = {
                        val currentDhikr = uiState.dhikr ?: return@DetailScrollableHeader
                        coroutineScope.launch {
                            clipboard.setClipEntry(
                                ClipEntry(
                                    ClipData.newPlainText(
                                        context.getString(R.string.detail_clipboard_label),
                                        formatShareText(context, currentDhikr),
                                    ),
                                ),
                            )
                        }
                    },
                    onShareImage = {
                        val currentDhikr = uiState.dhikr ?: return@DetailScrollableHeader
                        val content = ShareCardContent(
                            dhikr = currentDhikr,
                            collectionTitle = currentDhikr.displayCollectionTitle(uiState.settings),
                            appName = context.getString(R.string.app_name),
                            showSource = uiState.settings.showReference,
                            showTranslation = uiState.settings.showTranslation,
                        )
                        coroutineScope.launch {
                            val image = withContext(Dispatchers.Default) {
                                renderShareCard(content, palette, arabicFont, shareTextMeasurer)
                            }
                            if (image != null) {
                                val uri = withContext(Dispatchers.IO) {
                                    writeShareImage(context, image, currentDhikr.id)
                                }
                                shareImage(
                                    context = context,
                                    uri = uri,
                                    caption = formatShareText(context, currentDhikr),
                                    chooserTitle = context.getString(R.string.detail_share_chooser_title),
                                )
                            } else {
                                Toast.makeText(context, R.string.detail_share_image_too_long, Toast.LENGTH_LONG).show()
                                shareText(context, currentDhikr)
                            }
                        }
                    },
                    onShare = {
                        val currentDhikr = uiState.dhikr ?: return@DetailScrollableHeader
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, formatShareText(context, currentDhikr))
                        }
                        context.startActivity(
                            Intent.createChooser(
                                shareIntent,
                                context.getString(R.string.detail_share_chooser_title),
                            ),
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 900.dp)
                        .graphicsLayer {
                            alpha = lerpFloat(1f, 0.94f, collapseProgress)
                            scaleX = lerpFloat(1f, 0.985f, collapseProgress)
                            scaleY = lerpFloat(1f, 0.985f, collapseProgress)
                            translationY = lerpFloat(0f, (-8).dp.toPx(), collapseProgress)
                        }
                        .padding(
                            start = 20.dp,
                            top = contentPadding.calculateTopPadding() + 16.dp,
                            end = 20.dp,
                        ),
                )
            }

            if (uiState.showsCollectionDots) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            alpha = lerpFloat(1f, 0.72f, collapseProgress)
                            translationY = lerpFloat(0f, (-10).dp.toPx(), collapseProgress)
                        }
                        .padding(top = 8.dp, bottom = 14.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    CollectionProgressIndicator(
                        count = uiState.collectionDhikr.size,
                        selectedIndex = uiState.currentIndex,
                    )
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                flingBehavior = PagerDefaults.flingBehavior(
                    state = pagerState,
                    snapAnimationSpec = motionPreferences.expressiveSpatial(),
                    snapPositionalThreshold = 0.42f,
                ),
                userScrollEnabled = uiState.collectionDhikr.size > 1,
                beyondViewportPageCount = 0,
            ) { page ->
                val pageDhikr = uiState.collectionDhikr[page]
                val pageScrollState = pageScrollStates.getOrPut(page) { ScrollState(0) }
                val rawOffset by remember(pagerState, page) {
                    derivedStateOf {
                        (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
                    }
                }
                val pageOffset = rawOffset.absoluteValue.coerceIn(0f, 1f)
                val pageScale = lerpFloat(start = 0.972f, stop = 1f, fraction = 1f - pageOffset)
                val pageAlpha = lerpFloat(start = 0.94f, stop = 1f, fraction = 1f - pageOffset)
                val pageTranslation = lerpFloat(
                    start = 40f,
                    stop = 0f,
                    fraction = 1f - pageOffset,
                ) * rawOffset * if (layoutDirection == LayoutDirection.Rtl) -1f else 1f

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            alpha = pageAlpha
                            scaleX = pageScale
                            scaleY = pageScale
                            translationX = pageTranslation
                        },
                    contentAlignment = Alignment.TopCenter,
                ) {
                    ReaderPage(
                        dhikr = pageDhikr,
                        settings = uiState.settings,
                        arabicFont = arabicFont,
                        scrollState = pageScrollState,
                        contentPadding = pageInsets,
                    )
                }
            }
        }

        }

        DetailFloatingActions(
            showsCounterHero = uiState.showsCounterHero,
            remainingCount = uiState.remainingCount,
            isCounterRoundComplete = uiState.isCounterRoundComplete,
            screenInsets = screenInsets,
            onCount = {
                if (uiState.isCounterRoundComplete) {
                    haptic.performHapticFeedback(HapticFeedbackType.ToggleOff)
                    viewModel.resetCounter()
                } else {
                    val completesRound = uiState.remainingCount == 1
                    val hapticType = if (completesRound) {
                        HapticFeedbackType.ToggleOn
                    } else {
                        HapticFeedbackType.VirtualKey
                    }
                    haptic.performHapticFeedback(hapticType)
                    viewModel.incrementCounter()
                    val pageAtTap = pagerState.currentPage
                    val hasNextPage = pageAtTap < uiState.collectionDhikr.lastIndex
                    if (completesRound && hasNextPage && uiState.settings.autoAdvanceAfterCount) {
                        coroutineScope.launch {
                            delay(AutoAdvanceDelayMillis)
                            // Respect a manual swipe made during the pause.
                            if (pagerState.currentPage == pageAtTap && !pagerState.isScrollInProgress) {
                                pagerState.animateScrollToPage(pageAtTap + 1)
                            }
                        }
                    }
                }
            },
        )
    }
}

@Composable
private fun DetailScrollableHeader(
    title: String,
    fontFamily: FontFamily,
    isArabicTitle: Boolean,
    onBack: () -> Unit,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    onShareImage: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var actionsExpanded by remember { mutableStateOf(false) }
    val titleStyle = if (isArabicTitle) {
        // Arabic fonts like Amiri draw smaller than Latin at the same size, so the Arabic
        // title needs a larger size to look as big as the English one.
        MaterialTheme.typography.titleLarge.copy(
            fontFamily = fontFamily,
            fontSize = 22.sp,
            lineHeight = 1.35.em,
        )
    } else {
        // Line height in em so it shrinks along with the auto-sized font.
        MaterialTheme.typography.titleMedium.copy(
            fontFamily = fontFamily,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 1.2.em,
        )
    }
    // Collection titles can be long ("Invocations for someone who has put on new clothes"):
    // they get up to two lines and shrink to fit instead of being cut off.
    val titleAutoSize = TextAutoSize.StepBased(
        minFontSize = if (isArabicTitle) 16.sp else 11.sp,
        maxFontSize = titleStyle.fontSize,
        stepSize = 1.sp,
    )

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBackIos,
                contentDescription = stringResource(R.string.common_back),
                modifier = Modifier.size(18.dp),
            )
        }
        if (isArabicTitle) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = titleStyle,
                    textAlign = TextAlign.Start,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    autoSize = titleAutoSize,
                )
            }
        } else {
            // English collection title: content, so it stays LTR even in an RTL UI.
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Text(
                    text = title,
                    modifier = Modifier.weight(1f),
                    style = titleStyle,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    autoSize = titleAutoSize,
                )
            }
        }
        // Save and More sit together as one compact group: 40dp buttons with no extra touch padding,
        // so they sit close without overlapping each other's targets.
        CompositionLocalProvider(LocalMinimumInteractiveComponentSize provides 40.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (isFavorite) Icons.Outlined.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = stringResource(if (isFavorite) R.string.detail_saved else R.string.detail_save),
                    modifier = Modifier.size(22.dp),
                )
            }
            Box {
                IconButton(onClick = { actionsExpanded = true }) {
                    Icon(
                        imageVector = Icons.Outlined.MoreVert,
                        contentDescription = stringResource(R.string.detail_more_actions),
                        modifier = Modifier.size(22.dp),
                    )
                }
                DropdownMenu(
                    expanded = actionsExpanded,
                    onDismissRequest = { actionsExpanded = false },
                ) {
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.detail_copy)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = null,
                            )
                        },
                        onClick = {
                            actionsExpanded = false
                            onCopy()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.detail_share_image)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Image,
                                contentDescription = null,
                            )
                        },
                        onClick = {
                            actionsExpanded = false
                            onShareImage()
                        },
                    )
                    DropdownMenuItem(
                        text = { Text(stringResource(R.string.detail_share)) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = null,
                            )
                        },
                        onClick = {
                            actionsExpanded = false
                            onShare()
                        },
                    )
                }
            }
        }
        }
    }
}

@Composable
private fun CollectionDotsIndicator(
    count: Int,
    selectedIndex: Int,
) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        // Each dot takes 8dp plus 8dp of padding (the selected one 10dp more). Long collections
        // (morning and evening have 25+) can't fit, so they get a continuous bar instead.
        val dotsWidth = DotSlot * count + 10.dp
        if (dotsWidth > maxWidth - 48.dp) {
            val progress by animateFloatAsState(
                targetValue = (selectedIndex + 1f) / count,
                label = "collectionProgress",
            )
            LinearProgressIndicator(
                progress = { progress },
                color = readerPalette().gold,
                trackColor = readerPalette().track,
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .fillMaxWidth(),
            )
        } else {
            CollectionDots(count = count, selectedIndex = selectedIndex)
        }
    }
}

private val DotSlot = 16.dp

@Composable
private fun CollectionDots(
    count: Int,
    selectedIndex: Int,
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(count) { index ->
            val selected = index == selectedIndex
            Surface(
                modifier = Modifier.padding(horizontal = 4.dp),
                shape = CircleShape,
                color = if (selected) readerPalette().gold else readerPalette().track,
            ) {
                Spacer(
                    modifier = Modifier.size(
                        width = if (selected) 18.dp else 8.dp,
                        height = 8.dp,
                    ),
                )
            }
        }
    }
}

@Composable
private fun CollectionProgressIndicator(
    count: Int,
    selectedIndex: Int,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = stringResource(R.string.detail_position, selectedIndex + 1, count),
            style = MaterialTheme.typography.labelMedium,
            color = readerPalette().muted,
        )
        CollectionDotsIndicator(
            count = count,
            selectedIndex = selectedIndex,
        )
    }
}

@Composable
private fun BoxScope.DetailFloatingActions(
    showsCounterHero: Boolean,
    remainingCount: Int?,
    isCounterRoundComplete: Boolean,
    screenInsets: PaddingValues,
    onCount: () -> Unit,
) {
    if (!showsCounterHero) return

    DhikrCounterFab(
        remaining = remainingCount ?: return,
        isComplete = isCounterRoundComplete,
        onClick = onCount,
        modifier = Modifier
            .align(Alignment.BottomEnd)
            .padding(screenInsets)
            .padding(end = 20.dp, bottom = 24.dp),
    )
}

@Composable
private fun DhikrCounterFab(
    remaining: Int,
    isComplete: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val motionPreferences = LocalMotionPreferences.current
    val palette = readerPalette()
    val containerColor by animateColorAsState(
        targetValue = if (isComplete) palette.counterDoneContainer else palette.counterContainer,
        animationSpec = motionPreferences.expressiveFastEffect(),
        label = "counterFabContainerColor",
    )
    val contentColor by animateColorAsState(
        targetValue = if (isComplete) palette.onCounterDone else palette.onCounter,
        animationSpec = motionPreferences.expressiveFastEffect(),
        label = "counterFabContentColor",
    )
    val borderColor by animateColorAsState(
        targetValue = palette.gold.copy(alpha = 0.45f),
        animationSpec = motionPreferences.expressiveFastEffect(),
        label = "counterFabBorderColor",
    )
    val scale by animateFloatAsState(
        targetValue = if (isComplete) 1.06f else 1f,
        animationSpec = motionPreferences.expressiveSpatial(),
        label = "counterFabScale",
    )

    // Same locale-aware digits as the formatted "N of M" label (e.g. Arabic-Indic under ar-EG).
    val locale = LocalConfiguration.current.locales[0]
    val remainingLabel = remember(remaining, locale) { String.format(locale, "%d", remaining) }
    val counterDescription = if (isComplete) {
        stringResource(R.string.detail_counter_complete)
    } else {
        pluralStringResource(R.plurals.detail_counter_remaining, remaining, remaining)
    }

    FloatingActionButton(
        onClick = onClick,
        modifier = modifier
            .semantics { contentDescription = counterDescription }
            .size(72.dp)
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(28.dp),
            )
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .animateContentSize(motionPreferences.expressiveSpatial()),
        shape = RoundedCornerShape(28.dp),
        containerColor = containerColor,
        contentColor = contentColor,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp,
            focusedElevation = 0.dp,
            hoveredElevation = 0.dp,
        ),
    ) {
        AnimatedContent(
            targetState = isComplete,
            label = "counterFabContent",
        ) { complete ->
            if (complete) {
                Icon(
                    imageVector = Icons.Outlined.RestartAlt,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp),
                )
            } else {
                Text(
                    text = remainingLabel,
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.clearAndSetSemantics {},
                )
            }
        }
    }
}

private fun shareText(context: Context, dhikr: Dhikr) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, formatShareText(context, dhikr))
    }
    context.startActivity(Intent.createChooser(shareIntent, context.getString(R.string.detail_share_chooser_title)))
}

private fun formatShareText(context: Context, dhikr: Dhikr): String {
    return buildString {
        appendLine(dhikr.title)
        appendLine()
        appendLine(dhikr.arabicText)
        dhikr.transliteration?.let {
            appendLine()
            appendLine(it)
        }
        dhikr.translation?.let {
            appendLine()
            appendLine(it)
        }
        dhikr.sourceReference?.let {
            appendLine()
            appendLine(context.getString(R.string.detail_share_reference, it))
        }
    }.trim()
}

private const val AutoAdvanceDelayMillis = 650L

private fun lerpFloat(start: Float, stop: Float, fraction: Float): Float {
    return start + ((stop - start) * fraction)
}
