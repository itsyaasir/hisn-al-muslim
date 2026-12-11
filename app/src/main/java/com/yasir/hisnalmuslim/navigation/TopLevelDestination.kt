package com.yasir.hisnalmuslim.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmarks
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.yasir.hisnalmuslim.R

enum class TopLevelDestination(
    val destination: AppDestination,
    @StringRes val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
) {
    Home(
        destination = AppDestination.Home,
        labelRes = R.string.nav_home,
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Filled.Home,
    ),
    Favorites(
        destination = AppDestination.Favorites,
        labelRes = R.string.nav_favorites,
        icon = Icons.Outlined.Bookmarks,
        selectedIcon = Icons.Filled.Bookmarks,
    ),
    Settings(
        destination = AppDestination.Settings,
        labelRes = R.string.nav_settings,
        icon = Icons.Outlined.Settings,
        selectedIcon = Icons.Filled.Settings,
    ),
}
