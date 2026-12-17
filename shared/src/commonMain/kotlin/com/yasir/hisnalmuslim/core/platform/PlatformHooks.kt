package com.yasir.hisnalmuslim.core.platform

import com.yasir.hisnalmuslim.core.model.AppSettings

/** Schedules (or cancels) reminder notifications to match [AppSettings]. */
interface ReminderSync {
    suspend fun syncAll(settings: AppSettings)
}

/** Pushes the current daily dhikr to any placed home-screen widgets. */
interface DailyDhikrWidgetRefresher {
    suspend fun refresh()
}
