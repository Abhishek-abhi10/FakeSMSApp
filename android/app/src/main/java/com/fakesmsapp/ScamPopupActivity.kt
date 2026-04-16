package com.fakesmsapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.telephony.SmsManager
import android.widget.Toast

class ScamPopupActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.scam_popup)

        val message = intent.getStringExtra("msg") ?: "Suspicious SMS detected"

        val messageText = findViewById<TextView>(R.id.messageText)
        val deleteBtn = findViewById<Button>(R.id.deleteBtn)
        val ignoreBtn = findViewById<Button>(R.id.ignoreBtn)

        messageText.text = message

        // ❌ DELETE BUTTON
        deleteBtn.setOnClickListener {
            deleteSMS()
            Toast.makeText(this, "Message Deleted", Toast.LENGTH_SHORT).show()
            finish()
        }

        // ✔️ IGNORE BUTTON
        ignoreBtn.setOnClickListener {
            finish()
        }
    }

    private fun deleteSMS() {
        // For demo purpose (real SMS deletion requires default SMS app role)
        Toast.makeText(this, "Deleting SMS...", Toast.LENGTH_SHORT).show()
    }
}