package com.yasir.hisnalmuslim.di

import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import kotlinx.coroutines.flow.first
import org.koin.core.component.KoinComponent
import org.koin.core.component.get

/** Temporary hook for the placeholder iOS screen until the shared UI replaces it. */
class SeedSmokeCheck : KoinComponent {
    suspend fun seededDhikrCount(): Int {
        get<SeedImporter>().importIfNeeded()
        return get<DhikrRepository>().observeAllDhikrOrdered().first().size
    }
}
