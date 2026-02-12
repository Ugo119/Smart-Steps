package com.ugo.smartsteps

import android.app.Application
import com.ugo.profile.presentation.di.profileModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin


class SmartStepsApp: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@SmartStepsApp)
            modules(
                profileModule
                // Add your Koin modules here
            )
        }
    }
}