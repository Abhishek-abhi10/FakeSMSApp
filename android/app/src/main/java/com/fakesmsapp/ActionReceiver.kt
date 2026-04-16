package com.fakesmsapp

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class ActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {

        when(intent.action) {

            "DELETE_SMS" -> {
                Toast.makeText(context, "Scam SMS deleted (demo)", Toast.LENGTH_LONG).show()
            }

            "IGNORE_SMS" -> {
                Toast.makeText(context, "Ignored", Toast.LENGTH_SHORT).show()
            }
        }
    }
}