package com.yasir.hisnalmuslim.feature.settings

import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

internal enum class SettingsPage {
    Main,
    Appearance,
    Reading,
    Notifications,
    About,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    contentPadding: PaddingValues,
    resetToMainSignal: Int = 0,
    isActivePage: Boolean = true,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val settings by viewModel.uiState.collectAsStateWithLifecycle()
    var currentPage by rememberSaveable { mutableStateOf(SettingsPage.Main) }
    var showLocaleSheet by rememberSaveable { mutableStateOf(false) }
    val localeSelectorEnabled = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    LaunchedEffect(resetToMainSignal) {
        if (resetToMainSignal > 0) {
            currentPage = SettingsPage.Main
        }
    }

    // System back on a sub-page returns to the main Settings page, but only while Settings is
    // the tab on screen (the tab pager keeps it composed behind the others).
    BackHandler(enabled = isActivePage && currentPage != SettingsPage.Main) {
        currentPage = SettingsPage.Main
    }

    fun navigateTo(page: SettingsPage) {
        currentPage = page
    }

    fun showLanguageSheet() {
        showLocaleSheet = true
    }

    fun hideLanguageSheet() {
        showLocaleSheet = false
    }

    val localeLabel = remember(configuration) {
        val locale = configuration.locales[0]
        locale.displayName.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(locale) else it.toString()
        }
    }

    val packageInfo = remember(context) {
        runCatching {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.packageManager.getPackageInfo(
                    context.packageName,
                    PackageManager.PackageInfoFlags.of(0),
                )
            } else {
                @Suppress("DEPRECATION")
                context.packageManager.getPackageInfo(context.packageName, 0)
            }
        }.getOrNull()
    }
    val versionLabel = packageInfo?.versionName ?: "1.0"
    val versionCodeLabel = remember(packageInfo) {
        val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo?.longVersionCode ?: 1L
        } else {
            @Suppress("DEPRECATION")
            packageInfo?.versionCode?.toLong() ?: 1L
        }
        versionCode.toString()
    }

    if (showLocaleSheet && localeSelectorEnabled) {
        SettingsLocaleBottomSheet(
            onDismiss = ::hideLanguageSheet,
        )
    }

    when (currentPage) {
        SettingsPage.Main -> SettingsMainPage(
            contentPadding = contentPadding,
            localeLabel = localeLabel.takeIf { localeSelectorEnabled },
            versionLabel = versionLabel,
            onOpenAppearance = { navigateTo(SettingsPage.Appearance) },
            onOpenReading = { navigateTo(SettingsPage.Reading) },
            onOpenNotifications = { navigateTo(SettingsPage.Notifications) },
            onOpenLanguage = ::showLanguageSheet,
            onOpenAbout = { navigateTo(SettingsPage.About) },
            onResetFavorites = viewModel::clearFavorites,
        )

        SettingsPage.Appearance -> SettingsAppearancePage(
            contentPadding = contentPadding,
            settings = settings,
            onBack = { navigateTo(SettingsPage.Main) },
            onFontScaleChange = viewModel::setFontScale,
            onThemeModeChange = viewModel::setThemeMode,
            onDynamicColorChange = viewModel::setDynamicColor,
            onPureBlackThemeChange = viewModel::setPureBlackTheme,
            onThemeSeedColorChange = viewModel::setThemeSeedColor,
        )

        SettingsPage.Reading -> SettingsReadingPage(
            contentPadding = contentPadding,
            settings = settings,
            onBack = { navigateTo(SettingsPage.Main) },
            onCollectionTitleLanguageChange = viewModel::setCollectionTitleLanguage,
            onArabicFontFamilyChange = viewModel::setArabicFontFamily,
            onArabicFontScaleChange = viewModel::setArabicFontScale,
            onTransliterationFontScaleChange = viewModel::setTransliterationFontScale,
            onTranslationFontScaleChange = viewModel::setTranslationFontScale,
            onShowTransliterationChange = viewModel::setShowTransliteration,
            onShowTranslationChange = viewModel::setShowTranslation,
            onShowReferenceChange = viewModel::setShowReference,
            onAutoAdvanceAfterCountChange = viewModel::setAutoAdvanceAfterCount,
        )

        SettingsPage.Notifications -> SettingsNotificationsPage(
            contentPadding = contentPadding,
            settings = settings,
            onBack = { navigateTo(SettingsPage.Main) },
            onNotificationsEnabledChange = viewModel::setNotificationsEnabled,
            onReminderEnabledChange = viewModel::setReminderEnabled,
            onReminderMinutesChange = viewModel::setReminderMinutes,
            onReminderRingtoneUriChange = viewModel::setReminderRingtoneUri,
            onRepeatableReminderPatternChange = viewModel::setRepeatableReminderPattern,
        )

        SettingsPage.About -> SettingsAboutPage(
            contentPadding = contentPadding,
            versionLabel = versionLabel,
            versionCodeLabel = versionCodeLabel,
            onBack = { navigateTo(SettingsPage.Main) },
        )
    }
}
