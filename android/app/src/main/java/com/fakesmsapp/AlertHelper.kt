package com.fakesmsapp

import android.app.*
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object AlertHelper {

    private const val CHANNEL_ID = "SCAM_ALERT_CHANNEL"

    // 🏦 OFFICIAL BANK SMS IDs (India major banks)
    private val officialBanks = listOf(
        "HDFCBK","ICICIB","SBIBNK","AXISBK","KOTAKB",
        "PNBSMS","CANBNK","UNIONB","BOIIND","INDUSB",
        "YESBNK","IDFCFB","RBLBNK","FEDBNK","UCOBNK",
        "IOBCHN","CENTBK","BANDHN","PAYTMB","AUBANK"
    )

    // 🚨 SCAM KEYWORDS LIST
    private val scamKeywords = listOf(
        "lottery","winner","free money","claim now","urgent action",
        "account blocked","verify account","click link","update kyc",
        "gift card","limited offer","reward points expire",
        "suspend","login now","otp share","prize","jackpot"
    )

    // 🔍 MAIN CHECK FUNCTION (CALLED FROM SmsReceiver)
    fun checkAndAlert(context: Context, sender: String, message: String) {

        val isOfficialSender = isOfficialBank(sender)
        val containsScamWords = hasScamKeywords(message)

        // 🚨 ALERT CONDITION
        if (!isOfficialSender || containsScamWords) {
            logScam(context, sender, message, isOfficialSender, containsScamWords)
            showScamNotification(context, sender)
        }
    }

    // ✔️ Check sender ID
    private fun isOfficialBank(sender: String): Boolean {
        return officialBanks.any { sender.contains(it, ignoreCase = true) }
    }

    // ✔️ Check message keywords
    private fun hasScamKeywords(message: String): Boolean {
        val text = message.lowercase()
        return scamKeywords.any { text.contains(it) }
    }

    // 🔔 Notification
    private fun showScamNotification(context: Context, sender: String) {
        createChannel(context)

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_alert)
            .setContentTitle("⚠️ Suspicious SMS Detected")
            .setContentText("SMS from $sender looks suspicious")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        val manager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        manager.notify(System.currentTimeMillis().toInt(), notification)
    }

    // 📝 LOGGING SYSTEM
    private fun logScam(
        context: Context,
        sender: String,
        message: String,
        official: Boolean,
        keywords: Boolean
    ) {
        try {
            val file = File(context.filesDir, "scam_logs.txt")
            val time = SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault()).format(Date())

            val logText = """
                Time: $time
                Sender: $sender
                Official Bank: $official
                Scam Keywords Found: $keywords
                Message: $message
                -----------------------------------
            """.trimIndent()

            file.appendText(logText + "\n")

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    // 📢 Notification channel (Android 8+)
    private fun createChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Scam Alerts",
                NotificationManager.IMPORTANCE_HIGH
            )
            val manager = context.getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }  
    }
}