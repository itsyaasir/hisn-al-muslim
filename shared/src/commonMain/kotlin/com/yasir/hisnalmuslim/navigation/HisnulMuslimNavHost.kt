package com.yasir.hisnalmuslim.navigation

import androidx.compose.ui.backhandler.BackHandler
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.yasir.hisnalmuslim.core.designsystem.component.LocalTabPageOffset
import com.yasir.hisnalmuslim.core.designsystem.theme.LocalMotionPreferences
import com.yasir.hisnalmuslim.core.model.Collection
import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.feature.favorites.FavoritesScreen
import com.yasir.hisnalmuslim.feature.history.HistoryScreen
import com.yasir.hisnalmuslim.feature.home.HomeScreen
import com.yasir.hisnalmuslim.feature.reader.ReaderScreen
import com.yasir.hisnalmuslim.feature.settings.SettingsScreen
import com.yasir.hisnalmuslim.notifications.PendingOpenTarget
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import kotlin.math.floor

/** Off the JVM the back stack can't find destination serializers by reflection; list them here. */
private val BackStackConfiguration = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(AppDestination.Home::class, AppDestination.Home.serializer())
            subclass(AppDestination.Reader::class, AppDestination.Reader.serializer())
        }
    }
}

@Composable
fun HisnulMuslimNavHost(
    modifier: Modifier = Modifier,
    onExit: () -> Unit = {},
    pendingOpenTarget: PendingOpenTarget = koinInject(),
) {
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current)
    val motionPreferences = LocalMotionPreferences.current
    @Suppress("UNCHECKED_CAST")
    val backStack = rememberNavBackStack(BackStackConfiguration, AppDestination.Home) as NavBackStack<AppDestination>
    val currentDestination = backStack.lastOrNull()
    val snackbarHostState = remember { SnackbarHostState() }
    var settingsResetSignal by remember { mutableIntStateOf(0) }
    // Search opens in place on Home; the navigation pill hides while it is open, as in Duet.
    var homeSearchActive by rememberSaveable { mutableStateOf(false) }
    val saveableDecorator = rememberSaveableStateHolderNavEntryDecorator<AppDestination>()
    val viewModelDecorator = rememberViewModelStoreNavEntryDecorator<AppDestination>(viewModelStoreOwner)
    val entryDecorators = remember(saveableDecorator, viewModelDecorator) {
        listOf<NavEntryDecorator<AppDestination>>(saveableDecorator, viewModelDecorator)
    }

    // The four tabs are pages of one pager that lives in the Home entry. The state sits up
    // here so the navigation pill can drive it and it survives a trip to the reader.
    val tabs = TopLevelDestination.entries
    val pagerState = rememberPagerState { tabs.size }
    val scope = rememberCoroutineScope()
    val tabSlide = remember(motionPreferences) { motionPreferences.tabSlide<Float>() }

    val openTarget by pendingOpenTarget.target.collectAsStateWithLifecycle()
    LaunchedEffect(openTarget) {
        val target = openTarget ?: return@LaunchedEffect
        backStack.clear()
        backStack.add(AppDestination.Home)
        backStack.add(
            AppDestination.Reader.open(
                dhikrId = target.dhikrId,
                collectionId = target.collectionId,
            ),
        )
        pendingOpenTarget.onOpened()
    }

    val openDhikr: (Dhikr) -> Unit = remember(backStack) {
        { dhikr ->
            backStack.add(AppDestination.Reader.open(dhikrId = dhikr.id, collectionId = dhikr.collectionId))
        }
    }
    val openCollection: (Collection) -> Unit = remember(backStack) {
        { collection ->
            backStack.add(
                AppDestination.Reader.open(dhikrId = collection.firstDhikrId, collectionId = collection.id),
            )
        }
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
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.fillMaxSize(),
            onBack = { backStack.onBack(onExit) },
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
                entry<AppDestination.Reader> { destination ->
                    ReaderScreen(
                        dhikrId = destination.dhikrId,
                        collectionId = destination.collectionId,
                        contentPadding = innerPadding,
                        onBack = { backStack.onBack(onExit) },
                    )
                }
            },
        )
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

private fun MutableList<AppDestination>.onBack(finish: () -> Unit) {
    if (size > 1) removeLastOrNull() else finish()
}
