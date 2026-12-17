package com.yasir.hisnalmuslim.feature.settings

import androidx.compose.runtime.Composable

internal data class AppLanguage(
    /** BCP 47 tag, e.g. "ar" or "en-US". */
    val languageTag: String,
    /** The language's name in its own language, e.g. "العربية". */
    val name: String,
)

/** Reads and changes the app's own language, separate from the system's. */
internal interface AppLanguageController {
    /** Tag of the language picked in the app, or null when it follows the system. */
    val selectedTag: String?

    /** Languages the app ships translations for, sorted by name. */
    fun supportedLanguages(): List<AppLanguage>

    /** Switches the app to [languageTag], or back to the system language when null. */
    fun select(languageTag: String?)
}

/** Null where the platform has no per-app language setting the app can drive. */
@Composable
internal expect fun rememberAppLanguageController(): AppLanguageController?

/** Name of the language the app is currently shown in, in that language. */
@Composable
internal expect fun currentAppLanguageLabel(): String
