package com.yasir.hisnalmuslim.data.local.seed

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.decodeFromStream

interface SeedDataSource {
    /** Fast version check that avoids parsing the full seed JSON on every cold start. */
    fun seedVersion(): Int? = null
    fun loadDataset(): SeedDataset
}

class AssetSeedDataSource @Inject constructor(
    @param:ApplicationContext private val context: Context,
    private val json: Json,
) : SeedDataSource {
    override fun seedVersion(): Int = BUNDLED_SEED_VERSION

    @OptIn(ExperimentalSerializationApi::class)
    override fun loadDataset(): SeedDataset {
        return context.assets.open(SEED_FILE_NAME).buffered().use { stream ->
            json.decodeFromStream<SeedDataset>(stream)
        }
    }

    companion object {
        const val SEED_FILE_NAME = "hisnul_muslim_seed.json"
        /** Must match `seedVersion` in `hisnul_muslim_seed.json` (enforced by `SeedAssetTest`). */
        const val BUNDLED_SEED_VERSION = 14
    }
}
