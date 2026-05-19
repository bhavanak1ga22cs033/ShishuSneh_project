package com.shishusneh.app.worker

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.shishusneh.app.R

object NotificationHelper {
    const val VACCINE_CHANNEL_ID = "vaccination_reminders"
    const val HEALTH_CHANNEL_ID = "health_reminders"

    fun createChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(NotificationManager::class.java)
            val vaccineChannel = NotificationChannel(
                VACCINE_CHANNEL_ID,
                context.getString(R.string.notification_channel_vaccines),
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Gentle reminders one day before a vaccine is due."
            }
            val healthChannel = NotificationChannel(
                HEALTH_CHANNEL_ID,
                context.getString(R.string.notification_channel_health),
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Feeding and milestone check reminders."
            }
            manager.createNotificationChannels(listOf(vaccineChannel, healthChannel))
        }
    }

    fun show(context: Context, id: Int, channelId: String, title: String, message: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(context).notify(id, notification)
    }
}
