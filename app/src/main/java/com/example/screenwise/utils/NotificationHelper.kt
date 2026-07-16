package com.example.screenwise.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import com.example.screenwise.R

class NotificationHelper(private val context: Context) {

    fun showLimitNotification() {

        val channelId = "screenwise_channel"

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val channel = NotificationChannel(
            channelId,
            "ScreenWise",
            NotificationManager.IMPORTANCE_HIGH
        )

        manager.createNotificationChannel(channel)

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("Screen Time Limit Reached")
            .setContentText("Take a break! You've reached your daily screen time limit.")
            .setAutoCancel(true)
            .build()

         manager.notify(1, notification)
    }
}