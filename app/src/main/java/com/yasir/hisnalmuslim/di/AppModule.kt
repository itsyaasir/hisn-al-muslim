package com.yasir.hisnalmuslim.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.room.Room
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.AssetSeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.notifications.ReminderScheduler
import com.yasir.hisnalmuslim.widget.DailyDhikrWidgetUpdater
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

// File name and location must stay as v1.0 wrote them, or users lose their settings.
private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "app_settings",
)

val androidPlatformModule = module {
    single {
        // No driver set: Room keeps using the framework SQLite that v1.0 users' data lives in.
        Room.databaseBuilder(
            androidContext(),
            HisnulMuslimDatabase::class.java,
            "hisnul_muslim.db",
        ).fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true).build()
    }
    single<DataStore<Preferences>> { androidContext().settingsDataStore }
    single { TimeProvider(System::currentTimeMillis) }
    singleOf(::AssetSeedDataSource) { bind<SeedDataSource>() }

    singleOf(::ReminderScheduler) { bind<ReminderSync>() }
    singleOf(::DailyDhikrWidgetUpdater) { bind<DailyDhikrWidgetRefresher>() }
}

val appModules = listOf(sharedDataModule, androidPlatformModule, viewModelModule)
