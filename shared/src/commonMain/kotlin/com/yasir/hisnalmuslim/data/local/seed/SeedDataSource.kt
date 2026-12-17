package com.yasir.hisnalmuslim.data.local.seed

interface SeedDataSource {
    /** Fast version check that avoids parsing the full seed JSON on every cold start. */
    fun seedVersion(): Int? = null
    fun loadDataset(): SeedDataset
}
