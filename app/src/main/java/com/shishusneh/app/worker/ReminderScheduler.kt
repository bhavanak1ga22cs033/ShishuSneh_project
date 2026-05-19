package com.shishusneh.app.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.shishusneh.app.data.entity.VaccinationRecordEntity
import com.shishusneh.app.utils.DateUtils
import dagger.hilt.android.qualifiers.ApplicationContext
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReminderScheduler @Inject constructor(
    @ApplicationContext private val context: Context
) {
    fun scheduleVaccinationReminders(vaccines: List<VaccinationRecordEntity>) {
        val workManager = WorkManager.getInstance(context)
        vaccines.filterNot { it.completed }.forEach { vaccine ->
            val delay = vaccineReminderDelayMillis(vaccine.dueDateEpochDay)
            if (delay > 0) {
                val request = OneTimeWorkRequestBuilder<VaccineReminderWorker>()
                    .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                    .setInputData(
                        workDataOf(
                            VaccineReminderWorker.KEY_VACCINE_NAME to vaccine.vaccineName,
                            VaccineReminderWorker.KEY_DUE_DATE to DateUtils.format(vaccine.dueDateEpochDay)
                        )
                    )
                    .addTag("vaccine_${vaccine.id}")
                    .build()
                workManager.enqueueUniqueWork("vaccine_${vaccine.id}", ExistingWorkPolicy.REPLACE, request)
            }
        }
    }

    fun cancelVaccinationReminder(vaccineId: Long) {
        WorkManager.getInstance(context).cancelUniqueWork("vaccine_$vaccineId")
    }

    fun scheduleDailyHealthReminders() {
        val feeding = PeriodicWorkRequestBuilder<HealthReminderWorker>(24, TimeUnit.HOURS)
            .setInputData(workDataOf(HealthReminderWorker.KEY_TYPE to HealthReminderWorker.TYPE_FEEDING))
            .setInitialDelay(hoursUntil(10), TimeUnit.HOURS)
            .build()
        val milestone = PeriodicWorkRequestBuilder<HealthReminderWorker>(7, TimeUnit.DAYS)
            .setInputData(workDataOf(HealthReminderWorker.KEY_TYPE to HealthReminderWorker.TYPE_MILESTONE))
            .setInitialDelay(hoursUntil(17), TimeUnit.HOURS)
            .build()
        val workManager = WorkManager.getInstance(context)
        workManager.enqueueUniquePeriodicWork("daily_feeding", ExistingPeriodicWorkPolicy.UPDATE, feeding)
        workManager.enqueueUniquePeriodicWork("weekly_milestone", ExistingPeriodicWorkPolicy.UPDATE, milestone)
    }

    private fun vaccineReminderDelayMillis(dueDateEpochDay: Long): Long {
        val reminderTime = LocalDate.ofEpochDay(dueDateEpochDay)
            .minusDays(1)
            .atTime(LocalTime.of(9, 0))
        return Duration.between(LocalDateTime.now(), reminderTime).toMillis()
    }

    private fun hoursUntil(hour: Int): Long {
        val now = LocalDateTime.now()
        val next = now.toLocalDate().atTime(hour, 0).let { if (it.isAfter(now)) it else it.plusDays(1) }
        return Duration.between(now, next).toHours().coerceAtLeast(1)
    }
}
