package com.yasir.hisnalmuslim.navigation

import androidx.navigation3.runtime.NavKey
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid
import kotlinx.serialization.Serializable

sealed interface AppDestination : NavKey {
    @Serializable
    object Home : AppDestination

    /**
     * [openId] makes every opening its own back stack entry, so a reopened reader never
     * inherits the last visit's saved page or ViewModel.
     */
    @Serializable
    data class Reader(
        val dhikrId: Long,
        val collectionId: Long,
        val openId: String,
    ) : AppDestination {
        companion object {
            @OptIn(ExperimentalUuidApi::class)
            fun open(dhikrId: Long, collectionId: Long): Reader = Reader(
                dhikrId = dhikrId,
                collectionId = collectionId,
                openId = Uuid.random().toString(),
            )
        }
    }
}
