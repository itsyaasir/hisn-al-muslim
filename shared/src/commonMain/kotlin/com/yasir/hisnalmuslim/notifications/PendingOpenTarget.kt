package com.yasir.hisnalmuslim.notifications

import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * The dhikr a tapped reminder or widget asks for, held until the UI is up and has opened it.
 * Use from the main thread.
 */
class PendingOpenTarget(
    private val seedImporter: SeedImporter,
    private val dhikrRepository: DhikrRepository,
) {
    private val scope = CoroutineScope(Dispatchers.Main)
    private var lookup: Job? = null
    private val _target = MutableStateFlow<NotificationOpenTarget?>(null)
    val target: StateFlow<NotificationOpenTarget?> = _target.asStateFlow()

    /** True from the tap until the dhikr is open, or turned out not to exist. */
    val isPending: Boolean get() = lookup?.isActive == true || _target.value != null

    /** Opens [dhikrId], or the start of the collection when it is null or no longer in there. */
    fun openCollection(collectionId: Long, dhikrId: Long? = null) = open {
        dhikrRepository.getCollectionById(collectionId)?.let { collection ->
            val existingDhikrId = dhikrId?.takeIf { id ->
                dhikrRepository.observeCollectionDhikr(collectionId).first().any { it.id == id }
            }
            NotificationOpenTarget(existingDhikrId ?: collection.firstDhikrId, collection.id)
        }
    }

    fun openRandomDhikr() = open {
        dhikrRepository.getRandomDhikr()?.let { NotificationOpenTarget(it.id, it.collectionId) }
    }

    fun onOpened() {
        _target.value = null
    }

    private fun open(find: suspend () -> NotificationOpenTarget?) {
        lookup?.cancel()
        lookup = scope.launch {
            // The tap may be what starts a just-updated app, whose old content is about to change.
            seedImporter.importIfNeeded()
            _target.value = find()
        }
    }
}
