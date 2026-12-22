package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/** The dhikr a tapped reminder or widget asks for, held until the UI is up and has opened it. */
class PendingOpenTarget(
    private val dhikrRepository: DhikrRepository,
) {
    private val scope = CoroutineScope(Dispatchers.Main)
    private val _target = MutableStateFlow<NotificationOpenTarget?>(null)
    val target: StateFlow<NotificationOpenTarget?> = _target.asStateFlow()

    /** Opens [dhikrId], or the start of the collection when it is null or no longer in there. */
    fun openCollection(collectionId: Long, dhikrId: Long? = null) {
        scope.launch {
            val collection = dhikrRepository.getCollectionById(collectionId) ?: return@launch
            val existingDhikrId = dhikrId?.takeIf { id ->
                dhikrRepository.observeCollectionDhikr(collectionId).first().any { it.id == id }
            }
            _target.value = NotificationOpenTarget(existingDhikrId ?: collection.firstDhikrId, collection.id)
        }
    }

    fun openRandomDhikr() {
        scope.launch {
            _target.value = dhikrRepository.getRandomDhikr()?.let { NotificationOpenTarget(it.id, it.collectionId) }
        }
    }

    fun onOpened() {
        _target.value = null
    }
}
