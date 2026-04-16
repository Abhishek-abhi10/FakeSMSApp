package com.fakesmsapp

import com.facebook.react.ReactPackage
import com.facebook.react.bridge.*
import com.facebook.react.uimanager.ViewManager

class LogsPackage : ReactPackage {
    override fun createNativeModules(reactContext: ReactApplicationContext)
        : List<NativeModule> {
        return listOf(LogsModule(reactContext))
    }

    override fun createViewManagers(reactContext: ReactApplicationContext)
        : List<ViewManager<*, *>> {
        return emptyList()
    }
}