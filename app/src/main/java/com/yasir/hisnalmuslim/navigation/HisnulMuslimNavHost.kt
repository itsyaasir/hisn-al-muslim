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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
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
    // Search opens in place on Home; the navigation pill hides while it is open, as in Duet.
    var homeSearchActive by rememberSaveable { mutableStateOf(false) }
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
                visible = currentDestination == AppDestination.Home && !homeSearchActive,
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
                            homeSearchActive = homeSearchActive,
                            onHomeSearchActiveChange = { homeSearchActive = it },
                            onOpenDhikr = openDhikr,
                            onOpenCollection = openCollection,
                            snackbarHostState = snackbarHostState,
                            settingsResetSignal = settingsResetSignal,
                            onBrowseCollections = {
                                scope.launch { pagerState.animateScrollToPage(0, animationSpec = tabSlide) }
                            },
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
                    // Search now opens in place on Home, and tabs are pages of the pager. A
                    // back stack restored from an older build may still hold these keys:
                    // drop them rather than fail.
                    entry<AppDestination.Search> { _ -> DropStaleEntry(backStack, AppDestination.Search) }
                    entry<AppDestination.History> { _ -> DropStaleEntry(backStack, AppDestination.History) }
                    entry<AppDestination.Favorites> { _ -> DropStaleEntry(backStack, AppDestination.Favorites) }
                    entry<AppDestination.Settings> { _ -> DropStaleEntry(backStack, AppDestination.Settings) }
                },
            )
        }
    }
}

@Composable
private fun TabPager(
    pagerState: PagerState,
    contentPadding: PaddingValues,
    homeSearchActive: Boolean,
    onHomeSearchActiveChange: (Boolean) -> Unit,
    onOpenDhikr: (Dhikr) -> Unit,
    onOpenCollection: (Collection) -> Unit,
    snackbarHostState: SnackbarHostState,
    settingsResetSignal: Int,
    onBrowseCollections: () -> Unit,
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
                    searchActive = homeSearchActive,
                    onSearchActiveChange = onHomeSearchActiveChange,
                    onOpenCollection = onOpenCollection,
                    onOpenDhikr = onOpenDhikr,
                )
                TopLevelDestination.History -> HistoryScreen(
                    contentPadding = contentPadding,
                    snackbarHostState = snackbarHostState,
                    onOpenDhikr = onOpenDhikr,
                    onBrowseCollections = onBrowseCollections,
                )
                TopLevelDestination.Favorites -> FavoritesScreen(
                    contentPadding = contentPadding,
                    snackbarHostState = snackbarHostState,
                    onOpenDhikr = onOpenDhikr,
                    onBrowseCollections = onBrowseCollections,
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

@Composable
private fun DropStaleEntry(backStack: MutableList<AppDestination>, key: AppDestination) {
    LaunchedEffect(key) {
        backStack.remove(key)
        if (backStack.isEmpty()) backStack.add(AppDestination.Home)
    }
}

private fun MutableList<AppDestination>.onBack(finish: () -> Unit) {
    if (size > 1) removeLastOrNull() else finish()
}
