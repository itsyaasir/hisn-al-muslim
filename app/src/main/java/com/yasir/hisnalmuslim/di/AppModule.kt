package com.yasir.hisnalmuslim.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.yasir.hisnalmuslim.app.AppViewModel
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.AssetSeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import com.yasir.hisnalmuslim.feature.favorites.FavoritesViewModel
import com.yasir.hisnalmuslim.feature.history.HistoryViewModel
import com.yasir.hisnalmuslim.feature.home.HomeViewModel
import com.yasir.hisnalmuslim.feature.reader.ReaderViewModel
import com.yasir.hisnalmuslim.feature.search.SearchViewModel
import com.yasir.hisnalmuslim.feature.settings.SettingsViewModel
import com.yasir.hisnalmuslim.notifications.ReminderScheduler
import com.yasir.hisnalmuslim.widget.DailyDhikrWidgetUpdater
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "app_settings",
)

val dataModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            HisnulMuslimDatabase::class.java,
            "hisnul_muslim.db",
        ).fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true).build()
    }
    factory { get<HisnulMuslimDatabase>().dhikrDao() }
    factory { get<HisnulMuslimDatabase>().favoriteDao() }
    factory { get<HisnulMuslimDatabase>().historyDao() }
    factory { get<HisnulMuslimDatabase>().progressDao() }

    single<DataStore<Preferences>> { androidContext().settingsDataStore }
    single {
        Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }
    }
    single { TimeProvider(System::currentTimeMillis) }

    singleOf(::AssetSeedDataSource) { bind<SeedDataSource>() }
    singleOf(::SeedImporter)
    singleOf(::DhikrRepository)
    singleOf(::SettingsRepository)
}

val platformModule = module {
    singleOf(::ReminderScheduler)
    singleOf(::DailyDhikrWidgetUpdater)
}

val viewModelModule = module {
    viewModelOf(::AppViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::ReaderViewModel)
    viewModelOf(::FavoritesViewModel)
    viewModelOf(::HistoryViewModel)
    viewModelOf(::SettingsViewModel)
}

val appModules = listOf(dataModule, platformModule, viewModelModule)
