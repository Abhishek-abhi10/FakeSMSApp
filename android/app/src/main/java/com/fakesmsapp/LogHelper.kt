package com.fakesmsapp

import android.content.Context
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

object LogHelper {

    fun saveLog(context: Context, sender: String, message: String) {
        try {
            val time = SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault())
                .format(Date())

            val logText = """
                Time: $time
                Sender: $sender
                Message: $message
                -------------------------
            """.trimIndent()

            val file = File(context.filesDir, "scam_logs.txt")
            file.appendText(logText + "\n")

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}