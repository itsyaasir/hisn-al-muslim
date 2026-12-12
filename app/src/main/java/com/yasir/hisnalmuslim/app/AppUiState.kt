package com.yasir.hisnalmuslim.app

import androidx.compose.runtime.Immutable
import com.yasir.hisnalmuslim.core.model.ThemeSettings

@Immutable
data class AppUiState(
    val isReady: Boolean = false,
    val themeSettings: ThemeSettings = ThemeSettings(),
    val shouldPromptNotificationPermission: Boolean = false,
)
