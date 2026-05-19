package com.shishusneh.app.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class VaccineReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val vaccineName = inputData.getString(KEY_VACCINE_NAME) ?: return Result.failure()
        val dueDate = inputData.getString(KEY_DUE_DATE).orEmpty()
        NotificationHelper.show(
            context = applicationContext,
            id = vaccineName.hashCode(),
            channelId = NotificationHelper.VACCINE_CHANNEL_ID,
            title = "Vaccination due tomorrow",
            message = "$vaccineName is due on $dueDate. Please visit your nearest ASHA/ANM or health centre."
        )
        return Result.success()
    }

    companion object {
        const val KEY_VACCINE_NAME = "vaccine_name"
        const val KEY_DUE_DATE = "due_date"
    }
}
