package com.yasir.hisnalmuslim.notifications

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.yasir.hisnalmuslim.data.local.db.HisnulMuslimDatabase
import com.yasir.hisnalmuslim.testing.dataset
import com.yasir.hisnalmuslim.testing.importer
import com.yasir.hisnalmuslim.testing.inMemoryDatabase
import com.yasir.hisnalmuslim.testing.repository
import com.yasir.hisnalmuslim.testing.seedDhikr
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PendingOpenTargetTest {

    private lateinit var database: HisnulMuslimDatabase
    private lateinit var pendingOpenTarget: PendingOpenTarget

    @Before
    fun setUp() = runBlocking {
        database = inMemoryDatabase(ApplicationProvider.getApplicationContext<Context>())
        database.importer(dataset(1, seedDhikr(1), seedDhikr(2), seedDhikr(3))).importIfNeeded()
        // An app update that no longer has dhikr 3, not imported yet.
        val update = database.importer(dataset(2, seedDhikr(1), seedDhikr(2)))
        pendingOpenTarget = PendingOpenTarget(update, database.repository())
    }

    @After
    fun tearDown() = database.close()

    @Test
    fun opensTheRequestedDhikr() = runBlocking {
        assertEquals(NotificationOpenTarget(dhikrId = 2, collectionId = 1), open(collectionId = 1, dhikrId = 2))
    }

    @Test
    fun opensTheStartOfTheCollectionWhenTheUpdateRemovedTheDhikr() = runBlocking {
        assertEquals(NotificationOpenTarget(dhikrId = 1, collectionId = 1), open(collectionId = 1, dhikrId = 3))
    }

    @Test
    fun ignoresAnUnknownCollection() = runBlocking {
        assertNull(open(collectionId = 9, dhikrId = 2))
        assertFalse(pendingOpenTarget.isPending)
    }

    @Test
    fun staysPendingUntilOpened() = runBlocking {
        open(collectionId = 1, dhikrId = 2)
        assertTrue(pendingOpenTarget.isPending)
        withContext(Dispatchers.Main) { pendingOpenTarget.onOpened() }
        assertFalse(pendingOpenTarget.isPending)
    }

    /** What the lookup ended with, or null when it found nothing to open. */
    private suspend fun open(collectionId: Long, dhikrId: Long): NotificationOpenTarget? = withContext(Dispatchers.Main) {
        pendingOpenTarget.openCollection(collectionId, dhikrId)
        assertTrue(pendingOpenTarget.isPending)
        withTimeout(5_000) {
            while (pendingOpenTarget.isPending && pendingOpenTarget.target.value == null) delay(10)
        }
        pendingOpenTarget.target.value
    }
}
