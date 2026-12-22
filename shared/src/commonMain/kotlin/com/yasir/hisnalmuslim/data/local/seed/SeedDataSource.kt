package com.yasir.hisnalmuslim.data.local.seed

/** Must match `seedVersion` in `hisnul_muslim_seed.json`, which both apps ship (enforced by `SeedAssetTest`). */
const val BUNDLED_SEED_VERSION = 14

interface SeedDataSource {
    /** The version [loadDataset] would return, without parsing the full seed JSON on every cold start. */
    fun seedVersion(): Int
    fun loadDataset(): SeedDataset
}
