package com.yasir.hisnalmuslim.app

import android.app.Application
import com.yasir.hisnalmuslim.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class HisnulMuslimApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Receivers and Glance widgets resolve dependencies too, and they can run before any
        // activity exists, so the graph has to be ready as soon as the process starts.
        startKoin {
            androidContext(this@HisnulMuslimApplication)
            modules(appModules)
        }
    }
}
