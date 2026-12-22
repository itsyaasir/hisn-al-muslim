package com.yasir.hisnalmuslim.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import com.yasir.hisnalmuslim.core.util.IoDispatcher
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.BundleSeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.notifications.IosReminderScheduler
import com.yasir.hisnalmuslim.notifications.ReminderTapHandler
import kotlinx.cinterop.ExperimentalForeignApi
import okio.Path.Companion.toPath
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import platform.Foundation.NSApplicationSupportDirectory
import platform.Foundation.NSDate
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask
import platform.Foundation.timeIntervalSince1970
import platform.UserNotifications.UNUserNotificationCenter

val iosPlatformModule = module {
    single<HisnulMuslimDatabase> {
        Room.databaseBuilder<HisnulMuslimDatabase>(name = appSupportPath("hisnul_muslim.db"))
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(IoDispatcher)
            .fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true)
            .build()
    }
    single<DataStore<Preferences>> {
        PreferenceDataStoreFactory.createWithPath(
            produceFile = { appSupportPath("app_settings.preferences_pb").toPath() },
        )
    }
    single { TimeProvider { (NSDate().timeIntervalSince1970 * 1000).toLong() } }
    singleOf(::BundleSeedDataSource) { bind<SeedDataSource>() }

    singleOf(::IosReminderScheduler) { bind<ReminderSync>() }
    singleOf(::ReminderTapHandler)

    // The WidgetKit widget comes later; until then this does nothing.
    single<DailyDhikrWidgetRefresher> {
        object : DailyDhikrWidgetRefresher {
            override suspend fun refresh() = Unit
        }
    }
}

/** Called once from Swift, during launch and before anything resolves a dependency. */
fun initKoin() {
    val koin = startKoin {
        modules(sharedDataModule, iosPlatformModule, viewModelModule)
    }.koin
    // During launch, or iOS drops the tap that started the app.
    koin.get<ReminderTapHandler>().attach(UNUserNotificationCenter.currentNotificationCenter())
}

@OptIn(ExperimentalForeignApi::class)
private fun appSupportPath(fileName: String): String {
    val directory = checkNotNull(
        NSFileManager.defaultManager.URLForDirectory(
            directory = NSApplicationSupportDirectory,
            inDomain = NSUserDomainMask,
            appropriateForURL = null,
            create = true,
            error = null,
        )?.path,
    )
    return "$directory/$fileName"
}
