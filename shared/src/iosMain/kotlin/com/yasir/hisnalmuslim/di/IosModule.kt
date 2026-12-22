package com.yasir.hisnalmuslim.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.yasir.hisnalmuslim.core.platform.AppVersion
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.platform.ReminderSync
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.db.buildWithSharedOptions
import com.yasir.hisnalmuslim.data.local.seed.BundleSeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.notifications.IosReminderScheduler
import com.yasir.hisnalmuslim.notifications.PendingOpenTarget
import com.yasir.hisnalmuslim.notifications.ReminderTapHandler
import com.yasir.hisnalmuslim.widget.IosDailyDhikrWidgetRefresher
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import okio.Path.Companion.toPath
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import platform.Foundation.NSApplicationSupportDirectory
import platform.Foundation.NSBundle
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask
import platform.UserNotifications.UNUserNotificationCenter

val iosPlatformModule = module {
    single<HisnulMuslimDatabase> {
        Room.databaseBuilder<HisnulMuslimDatabase>(name = appSupportPath("hisnul_muslim.db"))
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .buildWithSharedOptions()
    }
    single<DataStore<Preferences>> {
        PreferenceDataStoreFactory.createWithPath(
            produceFile = { appSupportPath("app_settings.preferences_pb").toPath() },
        )
    }
    singleOf(::BundleSeedDataSource) { bind<SeedDataSource>() }
    single {
        val info = NSBundle.mainBundle.infoDictionary
        AppVersion(
            name = info?.get("CFBundleShortVersionString") as? String ?: "",
            code = info?.get("CFBundleVersion") as? String ?: "",
        )
    }

    singleOf(::IosReminderScheduler) { bind<ReminderSync>() }
    singleOf(::PendingOpenTarget)
    singleOf(::ReminderTapHandler)
}

/**
 * Called once from Swift, during launch and before anything resolves a dependency.
 * [reloadWidgets] comes from Swift because WidgetKit has no Objective-C API for Kotlin to call.
 */
fun initKoin(reloadWidgets: () -> Unit) {
    val widgetModule = module {
        single<DailyDhikrWidgetRefresher> { IosDailyDhikrWidgetRefresher(get(), get(), get(), reloadWidgets) }
    }
    val koin = startKoin {
        modules(sharedDataModule, iosPlatformModule, widgetModule, viewModelModule)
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
