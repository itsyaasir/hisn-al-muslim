package com.yasir.hisnalmuslim.feature.home

import com.yasir.hisnalmuslim.core.model.displayCollectionTitle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.WindowInsets
import com.yasir.hisnalmuslim.feature.search.searchResultItems
import com.yasir.hisnalmuslim.feature.search.SearchViewModel
import com.yasir.hisnalmuslim.feature.search.SearchUiState
import com.yasir.hisnalmuslim.feature.search.SearchScopeChips
import com.yasir.hisnalmuslim.feature.search.SearchScope
import com.yasir.hisnalmuslim.core.designsystem.component.FloatingSearch
import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.intl.Locale
import com.yasir.hisnalmuslim.core.platform.formatInteger
import androidx.compose.ui.platform.LocalLayoutDirection
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.viewmodel.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yasir.hisnalmuslim.resources.*
import com.yasir.hisnalmuslim.core.designsystem.component.ContentDirection
import com.yasir.hisnalmuslim.core.designsystem.component.EmptyStateCard
import com.yasir.hisnalmuslim.core.designsystem.component.FloatingTopBarScaffold
import com.yasir.hisnalmuslim.core.designsystem.component.mergePaddingValues
import com.yasir.hisnalmuslim.core.designsystem.theme.HisnulMuslimTheme
import com.yasir.hisnalmuslim.core.designsystem.theme.LocalAppFonts
import com.yasir.hisnalmuslim.core.designsystem.theme.appTopBarContainerColor
import com.yasir.hisnalmuslim.core.designsystem.theme.groupedItemShape
import com.yasir.hisnalmuslim.core.designsystem.theme.groupedTileContainerColor
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.CollectionTitleLanguage
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.model.ThemeSettings
import com.yasir.hisnalmuslim.core.model.displayTitle

private val HomeTopRadius = 28.dp
private val HomePaneMaxWidth = 600.dp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun HomeScreen(
    contentPadding: PaddingValues,
    searchActive: Boolean,
    onSearchActiveChange: (Boolean) -> Unit,
    onOpenCollection: (Collection) -> Unit,
    onOpenDhikr: (Dhikr) -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
    searchViewModel: SearchViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    // Only listen to search while it is open, so its index isn't built at launch.
    val searchState = if (searchActive) {
        searchViewModel.uiState.collectAsStateWithLifecycle().value
    } else {
        null
    }

    HomeScreenContent(
        uiState = uiState,
        searchState = searchState,
        searchQuery = if (searchActive) searchViewModel.query else "",
        contentPadding = contentPadding,
        onOpenSearch = { onSearchActiveChange(true) },
        onCloseSearch = {
            searchViewModel.clear()
            onSearchActiveChange(false)
        },
        onQueryChange = searchViewModel::onQueryChange,
        onScopeToggle = searchViewModel::onScopeToggle,
        onClearQuery = { searchViewModel.onQueryChange("") },
        onOpenCollection = onOpenCollection,
        onOpenDhikr = onOpenDhikr,
        onShowAnotherReflection = viewModel::showAnotherReflection,
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HomeScreenContent(
    uiState: HomeUiState,
    searchState: SearchUiState?,
    searchQuery: String,
    contentPadding: PaddingValues,
    onOpenSearch: () -> Unit,
    onCloseSearch: () -> Unit,
    onQueryChange: (String) -> Unit,
    onScopeToggle: (SearchScope) -> Unit,
    onClearQuery: () -> Unit,
    onOpenCollection: (Collection) -> Unit,
    onOpenDhikr: (Dhikr) -> Unit,
    onShowAnotherReflection: () -> Unit,
) {
    val listState = rememberLazyListState()
    val layoutDirection = LocalLayoutDirection.current

    val topBarContainer = appTopBarContainerColor()
    val search = FloatingSearch(
        active = searchState != null,
        query = searchQuery,
        onQueryChange = onQueryChange,
        onOpen = onOpenSearch,
        onClose = onCloseSearch,
        placeholder = stringResource(Res.string.search_placeholder),
        openLabel = stringResource(Res.string.home_open_search),
        closeLabel = stringResource(Res.string.search_close),
        chips = {
            SearchScopeChips(
                scope = searchState?.scope ?: SearchScope.ALL,
                onToggle = onScopeToggle,
            )
        },
    )

    FloatingTopBarScaffold(
        contentPadding = contentPadding,
        title = stringResource(Res.string.app_name),
        containerColor = topBarContainer,
        search = search,
    ) { innerPadding ->
            val listContentPadding = mergePaddingValues(
                innerPadding,
                PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                layoutDirection,
            )
            // While a search is typed, its results take the list's place. Home's own list
            // keeps its scroll position for when search closes.
            val showResults = searchState != null && searchQuery.isNotBlank()
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.TopCenter,
            ) {
                if (showResults) {
                    val resultsPadding = mergePaddingValues(
                        listContentPadding,
                        WindowInsets.ime.asPaddingValues(),
                        layoutDirection,
                    )
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = HomePaneMaxWidth),
                        contentPadding = resultsPadding,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        searchState.results?.let { results ->
                            searchResultItems(
                                query = searchQuery,
                                results = results,
                                settings = searchState.settings,
                                onOpenCollection = onOpenCollection,
                                onOpenDhikr = onOpenDhikr,
                                onClearSearch = onClearQuery,
                            )
                        }
                    }
                } else {
                    val collections = uiState.collections
                    LazyColumn(
                        state = listState,
                        modifier = Modifier
                            .fillMaxSize()
                            .widthIn(max = HomePaneMaxWidth),
                        contentPadding = listContentPadding,
                        verticalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        uiState.dailyHighlight?.let { dhikr ->
                            item(key = "daily_reflection", contentType = "daily_reflection") {
                                DailyReflectionTile(
                                    dhikr = dhikr,
                                    settings = uiState.settings,
                                    canShowAnother = uiState.canAdvanceDailyHighlight,
                                    listState = listState,
                                    onClick = { onOpenDhikr(dhikr) },
                                    onShowAnotherReflection = onShowAnotherReflection,
                                )
                            }
                            item(key = "daily_reflection_spacer", contentType = "spacer") {
                                Spacer(Modifier.height(8.dp))
                            }
                        }

                        if (collections.isEmpty()) {
                            item(key = "home_empty", contentType = "empty") {
                                EmptyStateCard(
                                    title = stringResource(Res.string.home_empty_title),
                                    subtitle = stringResource(Res.string.home_empty_subtitle),
                                )
                            }
                        } else {
                            itemsIndexed(
                                items = collections,
                                key = { _, item -> item.id },
                                contentType = { _, _ -> "collection" },
                            ) { index, item ->
                                HomeCollectionTile(
                                    collection = item,
                                    settings = uiState.settings,
                                    shape = groupedItemShape(index, collections.size),
                                    onClick = { onOpenCollection(item) },
                                )
                            }
                        }
                    }
                }
            }
    }
}

@Composable
private fun DailyReflectionTile(
    dhikr: Dhikr,
    settings: AppSettings,
    canShowAnother: Boolean,
    listState: LazyListState,
    onClick: () -> Unit,
    onShowAnotherReflection: () -> Unit,
) {
    val collapseTarget by remember(listState) {
        derivedStateOf {
            when {
                listState.firstVisibleItemIndex > 0 -> 1f
                else -> (listState.firstVisibleItemScrollOffset / 160f).coerceIn(0f, 1f)
            }
        }
    }
    val collapseProgress by animateFloatAsState(targetValue = collapseTarget, label = "dailyReflectionCollapse")
    val compactPadding = 14.dp
    val expandedPadding = 20.dp
    val horizontalPadding = expandedPadding - ((expandedPadding - compactPadding) * collapseProgress)
    val verticalPadding = expandedPadding - ((expandedPadding - compactPadding) * collapseProgress)

    Surface(
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(HomeTopRadius),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(HomeTopRadius))
            .clickable(onClickLabel = stringResource(Res.string.home_open_dhikr), onClick = onClick),
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = horizontalPadding,
                vertical = verticalPadding,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = stringResource(Res.string.home_daily_reflection),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                )
                if (canShowAnother) {
                    FilledTonalIconButton(
                        onClick = onShowAnotherReflection,
                        modifier = Modifier.size(40.dp),
                    ) {
                        Icon(
                            imageVector = AppIcons.Refresh,
                            contentDescription = stringResource(Res.string.home_show_another_reflection),
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }
            val reflectionText = dhikr.translation ?: dhikr.arabicText
            ContentDirection(reflectionText) {
                Text(
                    text = reflectionText,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontSize = (20 - (2 * collapseProgress)).sp,
                        lineHeight = (28 - (4 * collapseProgress)).sp,
                        fontWeight = FontWeight.Medium,
                    ),
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.84f),
                    maxLines = if (collapseProgress > 0.45f) 2 else 4,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.graphicsLayer {
                        alpha = 1f - (collapseProgress * 0.45f)
                    },
                )
            }
            // Which collection the reflection comes from, so it isn't an unnamed quote. The
            // whole card opens it; the arrow says so.
            val isArabicTitle = settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC
            val collectionTitle = dhikr.displayCollectionTitle(settings)
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isArabicTitle) LayoutDirection.Rtl else LocalLayoutDirection.current,
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            alpha = 1f - (collapseProgress * 0.65f)
                        },
                ) {
                    Icon(
                        imageVector = AppIcons.Stories,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp),
                    )
                    Text(
                        text = collectionTitle,
                        style = if (isArabicTitle) {
                            MaterialTheme.typography.labelLarge.copy(
                                fontFamily = LocalAppFonts.current.arabic,
                                fontSize = MaterialTheme.typography.labelLarge.fontSize * 1.3f,
                            )
                        } else {
                            MaterialTheme.typography.labelLarge
                        },
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Icon(
                        imageVector = AppIcons.ChevronForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeCollectionTile(
    collection: Collection,
    settings: AppSettings,
    shape: RoundedCornerShape,
    onClick: () -> Unit,
) {
    val arabicFont = LocalAppFonts.current.arabic
    val isArabicTitle = settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC
    val titleStyle = if (isArabicTitle) {
        // Arabic fonts draw smaller than Latin at the same size; scale up so both read alike.
        MaterialTheme.typography.bodyLarge.copy(
            fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.35f,
            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.35f,
        )
    } else {
        MaterialTheme.typography.bodyLarge
    }
    Surface(
        color = groupedTileContainerColor(),
        shape = shape,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onClick),
    ) {
        // With Arabic titles the whole row reads right to left, so the chapter number sits
        // on the right, in Arabic-Indic digits.
        val rowDirection = if (isArabicTitle) LayoutDirection.Rtl else LocalLayoutDirection.current
        CompositionLocalProvider(LocalLayoutDirection provides rowDirection) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ChapterBadge(number = collection.orderIndex, arabicDigits = isArabicTitle)
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                if (isArabicTitle) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Text(
                            text = collection.displayTitle(settings),
                            modifier = Modifier.fillMaxWidth(),
                            style = titleStyle,
                            fontWeight = FontWeight.Medium,
                            fontFamily = arabicFont,
                            textAlign = TextAlign.Start,
                        )
                    }
                } else {
                    val title = collection.displayTitle(settings)
                    ContentDirection(title) {
                        Text(
                            text = title,
                            style = titleStyle,
                            fontWeight = FontWeight.Medium,
                        )
                    }
                }
            }
        }
        }
    }
}

/** The chapter's number in the book, in a small disc of the theme colour. */
@Composable
private fun ChapterBadge(number: Int, arabicDigits: Boolean) {
    val locale = Locale.current
    val label = remember(number, arabicDigits, locale) {
        if (arabicDigits) number.toArabicIndicDigits() else formatInteger(number, locale.toLanguageTag())
    }
    Box(
        modifier = Modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
    ) {
        // Arabic-Indic digits are drawn in the Arabic font: they are small in the UI font.
        val style = if (arabicDigits) {
            MaterialTheme.typography.labelMedium.copy(
                fontFamily = LocalAppFonts.current.arabic,
                // Three digits (chapters 100 and up) need a smaller size to fit the disc.
                fontSize = if (number >= 100) 14.sp else 17.sp,
                lineHeight = if (number >= 100) 14.sp else 17.sp,
                lineHeightStyle = LineHeightStyle(
                    alignment = LineHeightStyle.Alignment.Center,
                    trim = LineHeightStyle.Trim.Both,
                ),
            )
        } else {
            MaterialTheme.typography.labelMedium
        }
        Text(
            text = label,
            style = style,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            maxLines = 1,
        )
    }
}

/** ١٢٣ rather than 123; spelled out so it doesn't depend on the device's locale data. */
private fun Int.toArabicIndicDigits(): String {
    val raw = toString()
    val chars = CharArray(raw.length) { i ->
        val c = raw[i]
        if (c in '0'..'9') '\u0660' + (c - '0') else c
    }
    return chars.concatToString()
}

@Preview
@Composable
private fun HomeScreenPreview() {
    HisnulMuslimTheme(settings = ThemeSettings()) {
        HomeScreenContent(
            uiState = HomeUiState(
                collections = listOf(
                    Collection(
                        id = 1,
                        title = "Entering the morning",
                        subtitle = "Morning remembrance",
                        orderIndex = 1,
                        firstDhikrId = 1,
                        itemCount = 2,
                    ),
                    Collection(
                        id = 2,
                        title = "Entering the evening",
                        subtitle = "Evening remembrance",
                        orderIndex = 2,
                        firstDhikrId = 3,
                        itemCount = 1,
                    ),
                ),
                dailyHighlight = Dhikr(
                    id = 1,
                    collectionId = 1,
                    collectionTitle = "Entering the morning",
                    collectionSubtitle = "Morning remembrance",
                    collectionOrderIndex = 1,
                    title = "Morning remembrance",
                    arabicText = "اللهم بك أصبحنا",
                    transliteration = "Allahumma bika asbahna",
                    translation = "O Allah, by You we enter the morning.",
                    repeatCount = 1,
                    notes = null,
                    sourceReference = "Abu Dawud",
                    orderIndex = 1,
                ),
            ),
            searchState = null,
            searchQuery = "",
            contentPadding = PaddingValues(),
            onOpenSearch = {},
            onCloseSearch = {},
            onQueryChange = {},
            onScopeToggle = {},
            onClearQuery = {},
            onOpenCollection = {},
            onOpenDhikr = {},
            onShowAnotherReflection = {},
        )
    }
}
