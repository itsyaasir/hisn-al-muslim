package com.yasir.hisnalmuslim.di

import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import kotlinx.serialization.json.Json
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Bindings that are the same on every platform. Each platform adds a module providing
 * [HisnulMuslimDatabase], `DataStore<Preferences>`, `SeedDataSource` and `TimeProvider`.
 */
val sharedDataModule = module {
    factory { get<HisnulMuslimDatabase>().dhikrDao() }
    factory { get<HisnulMuslimDatabase>().favoriteDao() }
    factory { get<HisnulMuslimDatabase>().historyDao() }
    factory { get<HisnulMuslimDatabase>().progressDao() }

    single {
        Json {
            ignoreUnknownKeys = true
            explicitNulls = false
        }
    }

    singleOf(::SeedImporter)
    singleOf(::DhikrRepository)
    singleOf(::SettingsRepository)
}
