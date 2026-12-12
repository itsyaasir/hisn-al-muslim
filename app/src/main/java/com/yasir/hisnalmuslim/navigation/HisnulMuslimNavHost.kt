package com.yasir.hisnalmuslim.navigation

import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalActivity
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.yasir.hisnalmuslim.core.designsystem.LocalMotionPreferences
import com.yasir.hisnalmuslim.core.designsystem.LocalTabPageOffset
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.feature.adhkardetail.DhikrDetailScreen
import com.yasir.hisnalmuslim.feature.favorites.FavoritesScreen
import com.yasir.hisnalmuslim.feature.history.HistoryScreen
import com.yasir.hisnalmuslim.feature.home.HomeScreen
import com.yasir.hisnalmuslim.feature.search.SearchScreen
import com.yasir.hisnalmuslim.feature.settings.SettingsScreen
import com.yasir.hisnalmuslim.notifications.NotificationOpenTarget
import kotlinx.coroutines.launch
import kotlin.math.floor

@Composable
fun HisnulMuslimNavHost(
    modifier: Modifier = Modifier,
    pendingNotificationTarget: NotificationOpenTarget? = null,
    onPendingNotificationTargetConsumed: () -> Unit = {},
) {
    val activity = checkNotNull(LocalActivity.current)
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current)
    val motionPreferences = LocalMotionPreferences.current
    @Suppress("UNCHECKED_CAST")
    val backStack = rememberNavBackStack(AppDestination.Home) as NavBackStack<AppDestination>
    val currentDestination = backStack.lastOrNull()
    val snackbarHostState = remember { SnackbarHostState() }
    var settingsResetSignal by remember { mutableIntStateOf(0) }
    val entryDecorators = listOf<NavEntryDecorator<AppDestination>>(
        rememberSaveableStateHolderNavEntryDecorator<AppDestination>(),
        rememberViewModelStoreNavEntryDecorator<AppDestination>(viewModelStoreOwner),
    )

    // The four tabs are pages of one pager that lives in the Home entry. The state sits up
    // here so the navigation pill can drive it and it survives a trip to the reader.
    val tabs = TopLevelDestination.entries
    val pagerState = rememberPagerState { tabs.size }
    val scope = rememberCoroutineScope()
    val tabSlide = motionPreferences.tabSlide<Float>()

    LaunchedEffect(Unit) {
        // Older builds pushed tabs onto the back stack; a restored stack may still hold them.
        if (backStack.any { it.isTab() }) {
            val kept = backStack.filterNot { it.isTab() || it == AppDestination.Home }
            backStack.clear()
            backStack.add(AppDestination.Home)
            backStack.addAll(kept)
        }
    }

    LaunchedEffect(pendingNotificationTarget) {
        val target = pendingNotificationTarget ?: return@LaunchedEffect
        backStack.clear()
        backStack.add(AppDestination.Home)
        backStack.add(
            AppDestination.DhikrDetail(
                dhikrId = target.dhikrId,
                collectionId = target.collectionId,
            ),
        )
        onPendingNotificationTargetConsumed()
    }

    val openDhikr: (Dhikr) -> Unit = { dhikr ->
        backStack.add(AppDestination.DhikrDetail(dhikrId = dhikr.id, collectionId = dhikr.collectionId))
    }
    val openCollection: (Collection) -> Unit = { collection ->
        backStack.add(
            AppDestination.DhikrDetail(dhikrId = collection.firstDhikrId, collectionId = collection.id),
        )
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        bottomBar = {
            TopLevelFloatingNavigationBar(
                visible = currentDestination == AppDestination.Home,
                pagerState = pagerState,
                onSelect = { index ->
                    scope.launch { pagerState.animateScrollToPage(index, animationSpec = tabSlide) }
                },
                onReselect = { index ->
                    if (tabs[index] == TopLevelDestination.Settings) settingsResetSignal++
                },
                onScrub = { position -> pagerState.scrubTo(position) },
                onScrubEnd = {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage, animationSpec = tabSlide)
                    }
                },
            )
        },
    ) { innerPadding ->
        SharedTransitionLayout {
            NavDisplay(
                backStack = backStack,
                modifier = Modifier.fillMaxSize(),
                onBack = { backStack.onBack(activity::finish) },
                entryDecorators = entryDecorators,
                transitionSpec = {
                    fadeIn(animationSpec = motionPreferences.expressiveFastEffect())
                        .togetherWith(fadeOut(animationSpec = motionPreferences.expressiveFastEffect()))
                },
                popTransitionSpec = {
                    fadeIn(animationSpec = motionPreferences.expressiveFastEffect())
                        .togetherWith(fadeOut(animationSpec = motionPreferences.expressiveFastEffect()))
                },
                predictivePopTransitionSpec = { _ ->
                    fadeIn(animationSpec = motionPreferences.expressiveFastEffect())
                        .togetherWith(fadeOut(animationSpec = motionPreferences.expressiveFastEffect()))
                },
                entryProvider = entryProvider<AppDestination> {
                    entry<AppDestination.Home> { _ ->
                        // Back from another tab returns to Home, as it did when tabs were
                        // separate destinations.
                        val onFirstTab by remember { derivedStateOf { pagerState.currentPage == 0 } }
                        BackHandler(enabled = !onFirstTab) {
                            scope.launch { pagerState.animateScrollToPage(0, animationSpec = tabSlide) }
                        }
                        TabPager(
                            pagerState = pagerState,
                            contentPadding = innerPadding,
                            onOpenSearch = { backStack.add(AppDestination.Search) },
                            onOpenDhikr = openDhikr,
                            onOpenCollection = openCollection,
                            snackbarHostState = snackbarHostState,
                            settingsResetSignal = settingsResetSignal,
                        )
                    }
                    entry<AppDestination.DhikrDetail> { destination ->
                        DhikrDetailScreen(
                            dhikrId = destination.dhikrId,
                            collectionId = destination.collectionId,
                            contentPadding = innerPadding,
                            onBack = { backStack.onBack(activity::finish) },
                        )
                    }
                    entry<AppDestination.Search> { _ ->
                        SearchScreen(
                            contentPadding = innerPadding,
                            onBack = { backStack.onBack(activity::finish) },
                            onOpenCollection = openCollection,
                            onOpenDhikr = openDhikr,
                        )
                    }
                },
            )
        }
    }
}

@Composable
private fun TabPager(
    pagerState: PagerState,
    contentPadding: PaddingValues,
    onOpenSearch: () -> Unit,
    onOpenDhikr: (Dhikr) -> Unit,
    onOpenCollection: (Collection) -> Unit,
    snackbarHostState: SnackbarHostState,
    settingsResetSignal: Int,
) {
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize(),
        // Tabs change from the navigation pill only, as in Claude Duet; a swipe on the page
        // would also fight swipe-to-dismiss and the sliders in Settings.
        userScrollEnabled = false,
        // Keep every tab composed so scrubbing across them never waits on a first layout.
        beyondViewportPageCount = TopLevelDestination.entries.size - 1,
        key = { page -> TopLevelDestination.entries[page].name },
    ) { page ->
        val pageOffset = remember(pagerState, page) {
            { pagerState.currentPage - page + pagerState.currentPageOffsetFraction }
        }
        val isSettledPage by remember(pagerState, page) {
            derivedStateOf { pagerState.settledPage == page }
        }
        CompositionLocalProvider(LocalTabPageOffset provides pageOffset) {
            when (TopLevelDestination.entries[page]) {
                TopLevelDestination.Home -> HomeScreen(
                    contentPadding = contentPadding,
                    onOpenSearch = onOpenSearch,
                    onOpenCollection = onOpenCollection,
                    onOpenDhikr = onOpenDhikr,
                )
                TopLevelDestination.History -> HistoryScreen(
                    contentPadding = contentPadding,
                    snackbarHostState = snackbarHostState,
                    onOpenDhikr = onOpenDhikr,
                )
                TopLevelDestination.Favorites -> FavoritesScreen(
                    contentPadding = contentPadding,
                    snackbarHostState = snackbarHostState,
                    onOpenDhikr = onOpenDhikr,
                )
                TopLevelDestination.Settings -> SettingsScreen(
                    contentPadding = contentPadding,
                    resetToMainSignal = settingsResetSignal,
                    isActivePage = isSettledPage,
                )
            }
        }
    }
}

/** Puts the pages exactly where [position] (in pages) says, for scrubbing from the pill. */
private fun PagerState.scrubTo(position: Float) {
    val clamped = position.coerceIn(0f, (pageCount - 1).toFloat())
    val page = floor(clamped + 0.5f).toInt().coerceIn(0, pageCount - 1)
    requestScrollToPage(page, pageOffsetFraction = clamped - page)
}

private fun AppDestination.isTab(): Boolean =
    this == AppDestination.History || this == AppDestination.Favorites || this == AppDestination.Settings

private fun MutableList<AppDestination>.onBack(finish: () -> Unit) {
    if (size > 1) removeLastOrNull() else finish()
}
