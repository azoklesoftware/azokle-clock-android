package com.azokle.clock

import android.app.Application
import com.azokle.clock.data.database.AppDatabase
import com.azokle.clock.util.NotificationHelper
import com.azokle.clock.util.Preferences

class App : Application() {
    lateinit var container: AppContainer
    private val database by lazy { AppDatabase.getDatabase(this) }
    override fun onCreate() {
        super.onCreate()

        Preferences.init(this)
        NotificationHelper().createNotificationChannels(this)

        container = AppContainer(database)
    }
}
