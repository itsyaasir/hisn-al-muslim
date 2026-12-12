package com.yasir.hisnalmuslim.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface AppDestination : NavKey {
    @Serializable
    object Home : AppDestination

    @Serializable
    data class Reader(
        val dhikrId: Long,
        val collectionId: Long,
    ) : AppDestination
}
