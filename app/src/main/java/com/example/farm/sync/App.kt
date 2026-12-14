package com.example.farm.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("farm-offline-clockin", "engine ready=$ok ($message)") }
    }
}
