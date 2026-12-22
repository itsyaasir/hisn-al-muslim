package com.yasir.hisnalmuslim.feature.settings

import androidx.compose.runtime.Composable

// iOS keeps the per-app language in the system Settings app, so there is nothing to drive here.
@Composable
internal actual fun rememberAppLanguageController(): AppLanguageController? = null
