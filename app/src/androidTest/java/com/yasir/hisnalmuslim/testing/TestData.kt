package com.yasir.hisnalmuslim.testing

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.yasir.hisnalmuslim.core.util.TimeProvider
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.data.local.seed.SeedCollection
import com.yasir.hisnalmuslim.data.local.seed.SeedDataSource
import com.yasir.hisnalmuslim.data.local.seed.SeedDataset
import com.yasir.hisnalmuslim.data.local.seed.SeedDhikr
import com.yasir.hisnalmuslim.data.local.seed.SeedImporter
import com.yasir.hisnalmuslim.data.repository.DhikrRepository
import java.io.File
import java.util.UUID
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.job
import kotlinx.coroutines.runBlocking

private val fixedClock = TimeProvider { 1_000L }

fun inMemoryDatabase(context: Context): HisnulMuslimDatabase =
    Room.inMemoryDatabaseBuilder(context, HisnulMuslimDatabase::class.java).build()

/** Waits for the ViewModels to stop first: a query still running when the database closes crashes the test process. */
fun HisnulMuslimDatabase.closeAfter(viewModels: List<ViewModel>) {
    runBlocking { viewModels.forEach { it.viewModelScope.coroutineContext.job.cancelAndJoin() } }
    close()
}

fun HisnulMuslimDatabase.closeAfter(viewModel: ViewModel) = closeAfter(listOf(viewModel))

fun HisnulMuslimDatabase.repository() = DhikrRepository(
    dhikrDao = dhikrDao(),
    favoriteDao = favoriteDao(),
    progressDao = progressDao(),
    historyDao = historyDao(),
    timeProvider = fixedClock,
)

fun HisnulMuslimDatabase.importer(dataset: SeedDataset) = SeedImporter(
    database = this,
    seedDataSource = object : SeedDataSource {
        override fun seedVersion(): Int = dataset.seedVersion
        override fun loadDataset(): SeedDataset = dataset
    },
    timeProvider = fixedClock,
)

fun tempPreferencesDataStore(context: Context): DataStore<Preferences> {
    val file = File(context.cacheDir, "test-${UUID.randomUUID()}.preferences_pb")
    return PreferenceDataStoreFactory.create(
        scope = CoroutineScope(Dispatchers.IO + SupervisorJob()),
        produceFile = { file },
    )
}

val morningCollection = SeedCollection(id = 1, title = "Morning", subtitle = "الصباح", orderIndex = 1)

fun seedDhikr(
    id: Long,
    translation: String = "Translation $id",
    repeatCount: Int? = 1,
) = SeedDhikr(
    id = id,
    collectionId = morningCollection.id,
    title = "Dhikr $id",
    arabicText = "سبحان الله $id",
    transliteration = "Subhanallah $id",
    translation = translation,
    repeatCount = repeatCount,
    orderIndex = id.toInt(),
)

fun dataset(version: Int, vararg adhkar: SeedDhikr) = SeedDataset(
    seedVersion = version,
    collections = listOf(morningCollection),
    adhkar = adhkar.toList(),
)
