package com.fakesmsapp

import android.app.Notification
import android.app.NotificationManager
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.core.app.NotificationCompat

class NotificationListenerServiceModule : NotificationListenerService() {

    override fun onNotificationPosted(sbn: StatusBarNotification) {

        val packageName = sbn.packageName

        // We only care about SMS apps notifications
        if (packageName != "com.google.android.apps.messaging" &&
            packageName != "com.android.mms") {
            return
        }

        val extras = sbn.notification.extras
        val title = extras.getString(Notification.EXTRA_TITLE) ?: ""
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString() ?: ""

        checkForFakeBankSMS(title, text)
    }

    private fun checkForFakeBankSMS(title: String, message: String) {

        val msg = message.lowercase()

        // 🔴 Keywords of bank transactions
        val bankWords = listOf(
            "debited", "credited", "upi", "account", "transaction",
            "withdrawn", "netbanking", "bank", "payment"
        )

        // 🟢 Official sender IDs banks usually use
        val officialSenders = listOf(
            "HDFCBK", "ICICIB", "SBIN", "AXISBK", "KOTAKB"
        )

        val looksLikeBankMsg = bankWords.any { msg.contains(it) }
        val isOfficialSender = officialSenders.any { title.contains(it) }

        // 🚨 FAKE SMS RULE:
        // Bank message + normal phone number = FAKE
        if (looksLikeBankMsg && !isOfficialSender) {
            sendFraudAlert(message)
        }
    }

    private fun sendFraudAlert(originalMessage: String) {

        val notification = NotificationCompat.Builder(this, "fake_sms_alert")
            .setContentTitle("⚠️ Fake Bank SMS Detected")
            .setContentText("This message may be fraudulent")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(originalMessage)
            )
            .setSmallIcon(android.R.drawable.stat_notify_error)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()

        val manager = getSystemService(NotificationManager::class.java)
        manager.notify(999, notification)
    }
}