package com.yasir.hisnalmuslim.data.local.seed

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.serialization.json.Json
import platform.Foundation.NSBundle
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.stringWithContentsOfFile

/** Reads the same seed JSON the Android app ships, copied into the iOS app bundle. */
class BundleSeedDataSource(
    private val json: Json,
) : SeedDataSource {
    override fun seedVersion(): Int = BUNDLED_SEED_VERSION

    @OptIn(ExperimentalForeignApi::class)
    override fun loadDataset(): SeedDataset {
        val path = checkNotNull(NSBundle.mainBundle.pathForResource("hisnul_muslim_seed", "json")) {
            "hisnul_muslim_seed.json is missing from the app bundle"
        }
        val text = checkNotNull(NSString.stringWithContentsOfFile(path, NSUTF8StringEncoding, null)) {
            "Could not read $path"
        }
        return json.decodeFromString<SeedDataset>(text)
    }
}
