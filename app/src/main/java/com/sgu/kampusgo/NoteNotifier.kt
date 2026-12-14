package com.sgu.kampusgo

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

fun showNoteNotification(context: Context, title: String, text: String) {
    // On API 33 and newer a missing permission keeps the shade quiet.
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
        ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
    ) {
        Log.d("KampusGo", "Notification blocked")
        return
    }

    // From API 26 a notification needs a channel.
    val manager = context.getSystemService(NotificationManager::class.java)
    val channel = NotificationChannel("notes", "Notes", NotificationManager.IMPORTANCE_DEFAULT)
    manager.createNotificationChannel(channel)

    // Explicit intent to MainActivity. The extra "open" tells it to select the Notes tab.
    val open = Intent(context, MainActivity::class.java).apply {
        flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        putExtra("open", "notes")
    }
    // FLAG_IMMUTABLE is required. FLAG_UPDATE_CURRENT replaces the previous tap target.
    val pending = PendingIntent.getActivity(
        context,
        0,
        open,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
    )

    val notification = NotificationCompat.Builder(context, "notes")
        .setSmallIcon(android.R.drawable.ic_dialog_info)
        .setContentTitle(title)
        .setContentText(text)
        .setAutoCancel(true)
        .setContentIntent(pending)
        .build()

    // Id 1: a later save replaces this entry in the shade.
    manager.notify(1, notification)
    Log.d("KampusGo", "Posted note notification")
}
