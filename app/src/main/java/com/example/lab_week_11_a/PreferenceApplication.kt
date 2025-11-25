package com.example.lab_week_11_a

import android.app.Application
import android.content.Context

class PreferenceApplication : Application() {
    lateinit var preferenceWrapper: PreferenceWrapper

    override fun onCreate() {
        super.onCreate()
        // Initialize the preference wrapper [cite: 117]
        // The preference wrapper is used to access the shared preferences [cite: 118]
        preferenceWrapper = PreferenceWrapper (
        // Get the shared preferences [cite: 120]
        getSharedPreferences (
        // The name of the file
        "prefs",
        // The mode of the file
        // MODE_PRIVATE means that only this application can access the file
        Context.MODE_PRIVATE
        )
        )
    }
}