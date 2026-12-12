package com.yasir.hisnalmuslim.feature.search

import com.yasir.hisnalmuslim.core.designsystem.floatingSurfaceColor
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedButton
import androidx.compose.foundation.lazy.LazyListScope
import com.yasir.hisnalmuslim.core.designsystem.AppIcons
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.yasir.hisnalmuslim.R
import com.yasir.hisnalmuslim.core.designsystem.ContentDirection
import com.yasir.hisnalmuslim.core.designsystem.LocalAppFonts
import com.yasir.hisnalmuslim.core.designsystem.groupedTileContainerColor
import com.yasir.hisnalmuslim.core.model.AppSettings
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.CollectionTitleLanguage
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.model.displayCollectionTitle
import com.yasir.hisnalmuslim.core.model.displayTitle

private val SearchTopRadius = 28.dp
private val SearchInnerRadius = 8.dp
private val SearchBottomRadius = 28.dp

/**
 * The search results as list items, for the in-place search on Home: a "Collections" and an
 * "Adhkar" section, or a no-matches message.
 */
fun LazyListScope.searchResultItems(
    query: String,
    results: SearchResults,
    settings: AppSettings,
    onOpenCollection: (Collection) -> Unit,
    onOpenDhikr: (Dhikr) -> Unit,
    onClearSearch: () -> Unit,
) {
    val collections = results.collections
    val adhkar = results.adhkar
    if (collections.isEmpty() && adhkar.isEmpty()) {
        item(key = "search_no_matches") {
            SearchNoMatches(query = query, onClearSearch = onClearSearch)
        }
        return
    }
    if (collections.isNotEmpty()) {
        item(key = "search_label_collections") { SearchSectionLabel(stringResource(R.string.search_section_collections)) }
        item(key = "search_collections") {
            SearchResultsGroup(
                items = collections,
                settings = settings,
                onOpenCollection = onOpenCollection,
            )
        }
    }
    if (adhkar.isNotEmpty()) {
        item(key = "search_label_adhkar") { SearchSectionLabel(stringResource(R.string.search_section_adhkar)) }
        itemsIndexed(
            items = adhkar,
            key = { _, match -> "search_dhikr_${match.dhikr.id}" },
        ) { index, match ->
            SearchDhikrTile(
                match = match,
                settings = settings,
                shape = searchGroupShape(index, adhkar.size),
                onClick = { onOpenDhikr(match.dhikr) },
            )
        }
    }
}

/** Duet-style empty result: a question mark, what was searched for, and a way out. */
@Composable
private fun SearchNoMatches(
    query: String,
    onClearSearch: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 48.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = AppIcons.Question,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(40.dp),
        )
        Text(
            text = stringResource(R.string.search_no_results_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(top = 6.dp),
        )
        Text(
            text = stringResource(R.string.search_nothing_for, query.trim()),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        OutlinedButton(
            onClick = onClearSearch,
            modifier = Modifier.padding(top = 10.dp),
        ) {
            Text(stringResource(R.string.search_clear))
        }
    }
}

@Composable
private fun SearchResultsGroup(
    items: List<Collection>,
    settings: AppSettings,
    onOpenCollection: (Collection) -> Unit,
) {
    androidx.compose.foundation.layout.Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        items.forEachIndexed { index, item ->
            SearchResultTile(
                collection = item,
                settings = settings,
                shape = searchGroupShape(index, items.size),
                onClick = { onOpenCollection(item) },
            )
        }
    }
}

@Composable
private fun SearchResultTile(
    collection: Collection,
    settings: AppSettings,
    shape: RoundedCornerShape,
    onClick: () -> Unit,
) {
    val arabicFont = LocalAppFonts.current.arabic
    val isArabicTitle = settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC
    Surface(
        color = searchTileColor(),
        shape = shape,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onClick),
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            if (isArabicTitle) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = collection.displayTitle(settings),
                        modifier = Modifier.fillMaxWidth(),
                        // Arabic fonts draw smaller than Latin at the same size; scale up to match.
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = MaterialTheme.typography.bodyLarge.fontSize * 1.35f,
                            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.35f,
                        ),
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
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                    )
                }
            }
            Text(
                text = pluralStringResource(
                    R.plurals.search_collection_adhkar_count,
                    collection.itemCount,
                    collection.itemCount,
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun SearchSectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier
            .semantics { heading() }
            .padding(start = 4.dp, top = 18.dp, bottom = 8.dp),
    )
}

@Composable
private fun SearchDhikrTile(
    match: DhikrMatch,
    settings: AppSettings,
    shape: RoundedCornerShape,
    onClick: () -> Unit,
) {
    val arabicFont = LocalAppFonts.current.arabic
    val highlightColor = MaterialTheme.colorScheme.primary
    val snippet = remember(match.snippet, highlightColor) {
        buildAnnotatedString {
            append(match.snippet.text)
            match.snippet.highlights.forEach { range ->
                addStyle(
                    SpanStyle(color = highlightColor, fontWeight = FontWeight.SemiBold),
                    range.first,
                    range.last + 1,
                )
            }
        }
    }
    Surface(
        color = searchTileColor(),
        shape = shape,
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onClick),
    ) {
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            val collectionTitle = match.dhikr.displayCollectionTitle(settings)
            ContentDirection(collectionTitle) {
                Text(
                    text = collectionTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = if (settings.collectionTitleLanguage == CollectionTitleLanguage.ARABIC) arabicFont else null,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (match.field != MatchField.TITLE) {
                ContentDirection(match.dhikr.title) {
                    Text(
                        text = match.dhikr.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            if (match.snippet.isArabic) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = snippet,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = arabicFont),
                        textAlign = TextAlign.Start,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            } else {
                ContentDirection(match.snippet.text) {
                    Text(
                        text = snippet,
                        style = if (match.field == MatchField.TITLE) {
                            MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                        } else {
                            MaterialTheme.typography.bodyMedium
                        },
                        color = if (match.field == MatchField.TITLE) {
                            MaterialTheme.colorScheme.onSurface
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        fontStyle = if (match.field == MatchField.TRANSLITERATION) FontStyle.Italic else null,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@Composable
private fun searchTileColor(): Color {
    return groupedTileContainerColor()
}

private fun searchGroupShape(index: Int, count: Int): RoundedCornerShape {
    return when {
        count == 1 -> RoundedCornerShape(SearchTopRadius)
        index == 0 -> RoundedCornerShape(
            topStart = SearchTopRadius,
            topEnd = SearchTopRadius,
            bottomStart = SearchInnerRadius,
            bottomEnd = SearchInnerRadius,
        )

        index == count - 1 -> RoundedCornerShape(
            topStart = SearchInnerRadius,
            topEnd = SearchInnerRadius,
            bottomStart = SearchBottomRadius,
            bottomEnd = SearchBottomRadius,
        )

        else -> RoundedCornerShape(SearchInnerRadius)
    }
}

/** The chips under the search field: look only in titles, or only in the text itself. */
@Composable
fun SearchScopeChips(
    scope: SearchScope,
    onToggle: (SearchScope) -> Unit,
) {
    listOf(
        SearchScope.TITLES to R.string.search_scope_titles,
        SearchScope.CONTENTS to R.string.search_scope_contents,
    ).forEach { (chipScope, labelRes) ->
        val selected = scope == chipScope
        FilterChip(
            selected = selected,
            onClick = { onToggle(chipScope) },
            label = { Text(stringResource(labelRes)) },
            shape = CircleShape,
            colors = FilterChipDefaults.filterChipColors(
                containerColor = floatingSurfaceColor(),
                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
            ),
        )
    }
}
