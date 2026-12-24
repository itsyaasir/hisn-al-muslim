package com.yasir.hisnalmuslim.widget

import com.yasir.hisnalmuslim.core.model.Dhikr
import com.yasir.hisnalmuslim.core.platform.DailyDhikrWidgetRefresher
import com.yasir.hisnalmuslim.core.util.DailyDhikr
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import com.yasir.hisnalmuslim.data.repository.SettingsRepository
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import platform.Foundation.NSFileManager
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.Foundation.writeToURL

/**
 * What the widget needs to show the same dhikr as Home on any day without running Kotlin.
 * Read by iosApp/Widgets/DailyDhikrSnapshot.swift; keep the names and [FILE_NAME] in step.
 */
@Serializable
internal data class DailyDhikrSnapshot(
    val offset: Long,
    val adhkar: List<Item>,
) {
    @Serializable
    data class Item(
        val id: Long,
        val collectionId: Long,
        val arabicText: String,
        val translation: String?,
    )

    companion object {
        const val APP_GROUP = "group.com.yasir.hisnalmuslim"
        const val FILE_NAME = "daily_dhikr.json"

        fun of(items: List<Dhikr>, offset: Long) = DailyDhikrSnapshot(
            offset = offset,
            adhkar = DailyDhikr.candidates(items).map { Item(it.id, it.collectionId, it.arabicText, it.translation) },
        )
    }
}

internal class IosDailyDhikrWidgetRefresher(
    private val dhikrRepository: DhikrRepository,
    private val settingsRepository: SettingsRepository,
    private val json: Json,
    private val reloadWidgets: () -> Unit,
) : DailyDhikrWidgetRefresher {
    override suspend fun refresh() {
        withContext(Dispatchers.IO) {
            val snapshot = DailyDhikrSnapshot.of(
                items = dhikrRepository.observeAllDhikrOrdered().first(),
                offset = settingsRepository.observeDailyReflectionOffset().first(),
            )
            writeToAppGroup(json.encodeToString(snapshot))
        }
        reloadWidgets()
    }

    @OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
    private fun writeToAppGroup(text: String) {
        // Null when the build was signed without the App Group; the widget then stays empty.
        val file = NSFileManager.defaultManager
            .containerURLForSecurityApplicationGroupIdentifier(DailyDhikrSnapshot.APP_GROUP)
            ?.URLByAppendingPathComponent(DailyDhikrSnapshot.FILE_NAME)
            ?: return
        NSString.create(string = text).writeToURL(file, atomically = true, encoding = NSUTF8StringEncoding, error = null)
    }
}
