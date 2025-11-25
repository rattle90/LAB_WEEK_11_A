package com.example.lab_week_11_a

import android.app.Application

class SettingsApplication : Application() {
    lateinit var settingsStore: SettingsStore

    override fun onCreate() {
        super.onCreate()
        // Initialize the settings store [cite: 234]
        // The settings store is used to access the data store [cite: 235]
        settingsStore = SettingsStore(this)
    }
}