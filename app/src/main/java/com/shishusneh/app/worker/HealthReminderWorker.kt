package com.shishusneh.app.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class HealthReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        val type = inputData.getString(KEY_TYPE).orEmpty()
        val message = when (type) {
            TYPE_FEEDING -> "A small pause for you: drink clean water and feed baby on demand."
            TYPE_MILESTONE -> "Take a minute today to mark new sounds, smiles or movements in milestones."
            else -> "Open Shishu-Sneh for today's baby care check."
        }
        NotificationHelper.show(
            context = applicationContext,
            id = type.hashCode(),
            channelId = NotificationHelper.HEALTH_CHANNEL_ID,
            title = "Shishu-Sneh reminder",
            message = message
        )
        return Result.success()
    }

    companion object {
        const val KEY_TYPE = "type"
        const val TYPE_FEEDING = "feeding"
        const val TYPE_MILESTONE = "milestone"
    }
}
