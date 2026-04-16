package com.fakesmsapp

import android.app.*
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.*
import android.widget.Button
import android.widget.TextView
import androidx.core.app.NotificationCompat

class AlertForegroundService : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val sender = intent?.getStringExtra("sender") ?: ""
        val message = intent?.getStringExtra("message") ?: ""

        startForeground(1, createNotification())

        showPopup(sender, message)

        return START_NOT_STICKY
    }

    private fun createNotification(): Notification {
        val channelId = "alert_service"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Alert Service",
                NotificationManager.IMPORTANCE_LOW
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }

        return NotificationCompat.Builder(this, channelId)
            .setContentTitle("Fake SMS Protection Active")
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .build()
    }

    private fun showPopup(sender: String, message: String) {

        val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        val view = inflater.inflate(R.layout.scam_popup, null)

        val msgText = view.findViewById<TextView>(R.id.messageText)
        val deleteBtn = view.findViewById<Button>(R.id.deleteBtn)
        val ignoreBtn = view.findViewById<Button>(R.id.ignoreBtn)

        msgText.text = "From: $sender\n\n$message"

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        val windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        windowManager.addView(view, params)

        deleteBtn.setOnClickListener {
            windowManager.removeView(view)
            stopSelf()
        }

        ignoreBtn.setOnClickListener {
            windowManager.removeView(view)
            stopSelf()
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}