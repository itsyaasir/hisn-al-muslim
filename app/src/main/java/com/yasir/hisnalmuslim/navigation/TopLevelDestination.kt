package com.yasir.hisnalmuslim.navigation

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.yasir.hisnalmuslim.R

enum class TopLevelDestination(
    @param:StringRes val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
) {
    Home(
        labelRes = R.string.nav_home,
        icon = AppIcons.Home,
        selectedIcon = AppIcons.HomeSelected,
    ),
    History(
        labelRes = R.string.nav_history,
        icon = AppIcons.History,
        selectedIcon = AppIcons.HistorySelected,
    ),
    Favorites(
        labelRes = R.string.nav_favorites,
        icon = AppIcons.Favorites,
        selectedIcon = AppIcons.FavoritesSelected,
    ),
    Settings(
        labelRes = R.string.nav_settings,
        icon = AppIcons.Settings,
        selectedIcon = AppIcons.SettingsSelected,
    ),
}
