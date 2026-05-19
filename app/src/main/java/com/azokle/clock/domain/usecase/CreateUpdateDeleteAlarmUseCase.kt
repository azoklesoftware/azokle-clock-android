package com.azokle.clock.domain.usecase

import android.content.Context
import com.azokle.clock.domain.model.Alarm
import com.azokle.clock.domain.repository.AlarmRepository
import com.azokle.clock.util.AlarmHelper

class CreateUpdateDeleteAlarmUseCase(
    private val context: Context,
    private val alarmRepository: AlarmRepository
) {
    suspend fun createAlarm(alarm: Alarm) {
        alarm.enabled = true
        AlarmHelper.enqueue(context, alarm)
        alarmRepository.addAlarm(alarm)
    }

    suspend fun updateAlarm(alarm: Alarm) {
        alarm.enabled = true
        AlarmHelper.enqueue(context, alarm)
        alarmRepository.updateAlarm(alarm)
    }

    suspend fun deleteAlarm(alarm: Alarm) {
        AlarmHelper.cancel(context, alarm)
        alarmRepository.deleteAlarm(alarm)
    }
}