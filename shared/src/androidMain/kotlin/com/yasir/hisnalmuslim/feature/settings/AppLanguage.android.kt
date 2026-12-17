package com.yasir.hisnalmuslim.feature.settings

import android.app.LocaleConfig
import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext

/** Per-app languages arrived in Android 13; older versions only follow the system language. */
@Composable
internal actual fun rememberAppLanguageController(): AppLanguageController? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return null
    val context = LocalContext.current
    // Re-read on configuration changes so the selection reflects a language just picked.
    val configuration = LocalConfiguration.current
    return remember(context, configuration) { LocaleManagerController(context) }
}

@Composable
internal actual fun currentAppLanguageLabel(): String {
    val configuration = LocalConfiguration.current
    return remember(configuration) {
        val locale = configuration.locales[0]
        locale.displayName.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(locale) else it.toString()
        }
    }
}

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
private class LocaleManagerController(private val context: Context) : AppLanguageController {
    private val localeManager = context.getSystemService(LocaleManager::class.java)

    override val selectedTag: String? =
        localeManager.applicationLocales.takeUnless { it.isEmpty }?.get(0)?.toLanguageTag()

    override fun supportedLanguages(): List<AppLanguage> {
        val supported = LocaleConfig(context).supportedLocales ?: LocaleList()
        return (0 until supported.size()).map { index ->
            val locale = supported[index]
            AppLanguage(
                languageTag = locale.toLanguageTag(),
                name = locale.getDisplayName(locale).replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase(locale) else it.toString()
                },
            )
        }.sortedBy { it.name }
    }

    override fun select(languageTag: String?) {
        localeManager.applicationLocales =
            if (languageTag == null) LocaleList() else LocaleList.forLanguageTags(languageTag)
    }
}
