package com.azokle.clock

import com.azokle.clock.data.database.AppDatabase
import com.azokle.clock.domain.repository.AlarmRepository
import com.azokle.clock.domain.repository.TimezoneRepository

class AppContainer(database: AppDatabase) {
    val alarmRepository: AlarmRepository by lazy {
        AlarmRepository(database.alarmsDao())
    }
    val timezoneRepository: TimezoneRepository by lazy {
        TimezoneRepository(database.timeZonesDao())
    }
}