package com.yasir.hisnalmuslim.feature.history

import com.yasir.hisnalmuslim.core.designsystem.AppIcons
import android.text.format.DateUtils
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.core.designsystem.ContentDirection
import com.yasir.hisnalmuslim.core.designsystem.EmptyStatePage
import com.yasir.hisnalmuslim.core.designsystem.LocalAppFonts
import com.yasir.hisnalmuslim.core.designsystem.FloatingIconButton
import com.yasir.hisnalmuslim.core.designsystem.FloatingTopBarScaffold
import com.yasir.hisnalmuslim.core.designsystem.appTopBarContainerColor
import com.yasir.hisnalmuslim.core.designsystem.groupedTileContainerColor
import com.yasir.hisnalmuslim.core.designsystem.mergePaddingValues
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.CollectionTitleLanguage
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.model.HistoryEntry
import com.yasir.hisnalmuslim.core.model.displayCollectionTitle

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun HistoryScreen(
    contentPadding: PaddingValues,
    snackbarHostState: SnackbarHostState,
    onOpenDhikr: (Dhikr) -> Unit,
    onBrowseCollections: () -> Unit,
    viewModel: HistoryViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val layoutDirection = LocalLayoutDirection.current
    val topBarContainer = appTopBarContainerColor()
    var pendingRemoved by remember { mutableStateOf<HistoryEntry?>(null) }
    var showClearDialog by remember { mutableStateOf(false) }
    val removedMessage = stringResource(R.string.history_removed_message)
    val undoLabel = stringResource(R.string.favorites_undo)

    LaunchedEffect(pendingRemoved) {
        val removed = pendingRemoved ?: return@LaunchedEffect
        snackbarHostState.currentSnackbarData?.dismiss()
        val result = snackbarHostState.showSnackbar(
            message = removedMessage,
            actionLabel = undoLabel,
            withDismissAction = false,
            duration = SnackbarDuration.Long,
        )
        if (result == SnackbarResult.ActionPerformed) viewModel.restore(removed)
        pendingRemoved = null
    }

    FloatingTopBarScaffold(
        contentPadding = contentPadding,
        title = stringResource(R.string.history_title),
        containerColor = topBarContainer,
        actions = if (uiState.isEmpty) null else {
            {
                FloatingIconButton(
                    icon = AppIcons.ClearAll,
                    contentDescription = stringResource(R.string.history_clear),
                    onClick = { showClearDialog = true },
                )
            }
        },
    ) { innerPadding ->
            val listContentPadding = mergePaddingValues(
                innerPadding,
                PaddingValues(horizontal = 20.dp, vertical = 16.dp),
                layoutDirection,
            )
            if (uiState.isEmpty) {
                EmptyStatePage(
                    title = stringResource(R.string.history_empty_title),
                    message = stringResource(R.string.history_empty_subtitle),
                    actionLabel = stringResource(R.string.empty_browse_collections),
                    onAction = onBrowseCollections,
                    modifier = Modifier.padding(innerPadding),
                )
                return@FloatingTopBarScaffold
            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 840.dp)
                    .background(topBarContainer),
                contentPadding = listContentPadding,
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                uiState.days.forEachIndexed { dayIndex, day ->
                    item(key = "day-${day.dayStart}") {
                        HistoryDayHeader(day = day, isFirst = dayIndex == 0)
                    }
                    itemsIndexed(
                        items = day.entries,
                        key = { _, entry -> entry.dhikr.collectionId },
                    ) { index, entry ->
                        val shape = historyGroupShape(index, day.entries.size)
                        val dismissState = remember(entry.dhikr.collectionId) {
                            SwipeToDismissBoxState(
                                initialValue = SwipeToDismissBoxValue.Settled,
                                positionalThreshold = { it * 0.32f },
                            )
                        }
                        LaunchedEffect(dismissState.currentValue) {
                            if (dismissState.currentValue == SwipeToDismissBoxValue.EndToStart) {
                                viewModel.remove(entry)
                                pendingRemoved = entry
                            }
                        }
                        SwipeToDismissBox(
                            state = dismissState,
                            enableDismissFromStartToEnd = false,
                            enableDismissFromEndToStart = true,
                            backgroundContent = { HistoryDismissBackground(shape) },
                            modifier = Modifier.animateItem(),
                        ) {
                            HistoryTile(
                                entry = entry,
                                settings = uiState.settings,
                                shape = shape,
                                onClick = { onOpenDhikr(entry.dhikr) },
                            )
                        }
                    }
                }
            }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text(stringResource(R.string.history_clear)) },
            text = { Text(stringResource(R.string.history_clear_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearDialog = false
                        viewModel.clearAll()
                    },
                ) {
                    Text(stringResource(R.string.history_clear_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text(stringResource(R.string.common_cancel))
                }
            },
        )
    }
}

@Composable
private fun HistoryDayHeader(day: HistoryDay, isFirst: Boolean) {
    val context = LocalContext.current
    val label = when (day.kind) {
        HistoryDayKind.TODAY -> stringResource(R.string.history_today)
        HistoryDayKind.YESTERDAY -> stringResource(R.string.history_yesterday)
        HistoryDayKind.EARLIER -> DateUtils.formatDateTime(
            context,
            day.dayStart,
            DateUtils.FORMAT_SHOW_DATE or DateUtils.FORMAT_SHOW_WEEKDAY or DateUtils.FORMAT_ABBREV_ALL,
        )
    }
    Text(
        text = label,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(
            start = 8.dp,
            end = 8.dp,
            top = if (isFirst) 0.dp else 20.dp,
            bottom = 8.dp,
        ),
    )
}

@Composable
private fun HistoryTile(
    entry: HistoryEntry,
    settings: AppSettings,
    shape: RoundedCornerShape,
    onClick: () -> Unit,
) {
    val context = LocalContext.current
    val dhikr = entry.dhikr
    val isArabicTitle = settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC
    val title = dhikr.displayCollectionTitle(settings)
    val titleStyle = if (isArabicTitle) {
        // Arabic fonts draw smaller than Latin at the same size; scale up so both read alike.
        MaterialTheme.typography.bodyLarge.copy(
            fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.35f,
            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.35f,
        )
    } else {
        MaterialTheme.typography.bodyLarge
    }
    val time = DateUtils.formatDateTime(context, entry.openedAt, DateUtils.FORMAT_SHOW_TIME)
    val showsPosition = entry.itemCount > 1

    Surface(
        color = groupedTileContainerColor(),
        shape = shape,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            if (isArabicTitle) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = title,
                        modifier = Modifier.fillMaxWidth(),
                        style = titleStyle,
                        fontWeight = FontWeight.Medium,
                        fontFamily = LocalAppFonts.current.arabic,
                        textAlign = TextAlign.Start,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            } else {
                ContentDirection(title) {
                    Text(
                        text = title,
                        style = titleStyle,
                        fontWeight = FontWeight.Medium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (showsPosition) {
                    Text(
                        text = stringResource(R.string.history_position, entry.position, entry.itemCount),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    ReadingProgressBar(
                        fraction = entry.position.toFloat() / entry.itemCount,
                        modifier = Modifier.weight(1f),
                    )
                } else {
                    Spacer(Modifier.weight(1f))
                }
                Text(
                    text = time,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun ReadingProgressBar(fraction: Float, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .height(4.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(fraction.coerceIn(0f, 1f))
                .background(MaterialTheme.colorScheme.primary),
        )
    }
}

@Composable
private fun HistoryDismissBackground(shape: RoundedCornerShape) {
    Surface(
        color = MaterialTheme.colorScheme.errorContainer,
        shape = shape,
        modifier = Modifier.fillMaxSize(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.End),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.favorites_delete),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onErrorContainer,
            )
            Icon(
                imageVector = AppIcons.Delete,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onErrorContainer,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

private val OuterRadius = 28.dp
private val InnerRadius = 8.dp

private fun historyGroupShape(index: Int, count: Int): RoundedCornerShape = when {
    count == 1 -> RoundedCornerShape(OuterRadius)
    index == 0 -> RoundedCornerShape(
        topStart = OuterRadius,
        topEnd = OuterRadius,
        bottomStart = InnerRadius,
        bottomEnd = InnerRadius,
    )
    index == count - 1 -> RoundedCornerShape(
        topStart = InnerRadius,
        topEnd = InnerRadius,
        bottomStart = OuterRadius,
        bottomEnd = OuterRadius,
    )
    else -> RoundedCornerShape(InnerRadius)
}
