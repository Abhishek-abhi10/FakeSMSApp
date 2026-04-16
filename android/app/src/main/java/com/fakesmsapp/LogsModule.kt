package com.fakesmsapp

import com.facebook.react.bridge.*
import java.io.File

class LogsModule(reactContext: ReactApplicationContext)
    : ReactContextBaseJavaModule(reactContext) {

    override fun getName() = "LogsModule"

    @ReactMethod
    fun getLogs(promise: Promise) {
        try {
            val file = File(reactApplicationContext.filesDir, "scam_logs.txt")

            if (!file.exists()) {
                promise.resolve("No logs yet")
                return
            }

            val logs = file.readText()
            promise.resolve(logs)

        } catch (e: Exception) {
            promise.reject("ERROR", e)
        }
    }
}