package com.yasir.hisnalmuslim.feature.settings

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.intl.Locale
import platform.Foundation.NSLocale
import platform.Foundation.NSLocaleIdentifier

// iOS keeps the per-app language in the system Settings app, so there is nothing to drive here.
@Composable
internal actual fun rememberAppLanguageController(): AppLanguageController? = null

@Composable
internal actual fun currentAppLanguageLabel(): String {
    val tag = Locale.current.toLanguageTag()
    val name = NSLocale(localeIdentifier = tag).displayNameForKey(NSLocaleIdentifier, tag) ?: tag
    return name.replaceFirstChar { it.uppercaseChar() }
}
