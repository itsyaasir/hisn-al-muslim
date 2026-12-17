package com.yasir.hisnalmuslim.navigation

import com.yasir.hisnalmuslim.core.designsystem.component.AppIcons
import org.jetbrains.compose.resources.StringResource
import androidx.compose.ui.graphics.vector.ImageVector
import com.yasir.hisnalmuslim.resources.*

enum class TopLevelDestination(
    val labelRes: StringResource,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
) {
    Home(
        labelRes = Res.string.nav_home,
        icon = AppIcons.Home,
        selectedIcon = AppIcons.HomeSelected,
    ),
    History(
        labelRes = Res.string.nav_history,
        icon = AppIcons.History,
        selectedIcon = AppIcons.HistorySelected,
    ),
    Favorites(
        labelRes = Res.string.nav_favorites,
        icon = AppIcons.Favorites,
        selectedIcon = AppIcons.FavoritesSelected,
    ),
    Settings(
        labelRes = Res.string.nav_settings,
        icon = AppIcons.Settings,
        selectedIcon = AppIcons.SettingsSelected,
    ),
}
