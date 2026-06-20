package com.example.serieshub

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import dagger.hilt.android.HiltAndroidApp

/**
 * Base Application class for the SeriesHub project.
 *
 * This class is annotated with [HiltAndroidApp], which triggers Hilt's code generation.
 * It serves as the application-level dependency container and is responsible for
 * global initializations.
 */
@HiltAndroidApp
class SeriesHubApp : Application() {

    /**
     * Called when the application is starting, before any activity, service,
     * or receiver objects (excluding content providers) have been created.
     *
     * Performs global initializations such as theme application.
     */
    override fun onCreate() {
        super.onCreate()
        applyTheme()
    }

    /**
     * Retrieves the user's theme preference from [SharedPreferences] and applies it
     * using [AppCompatDelegate.setDefaultNightMode].
     *
     * The preference is stored under the key "theme_mode" in the "theme_prefs" file.
     * If no preference is found, it defaults to [AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM].
     */
    private fun applyTheme() {
        val sharedPreferences = getSharedPreferences("theme_prefs", Context.MODE_PRIVATE)
        val mode = sharedPreferences.getInt("theme_mode", AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        AppCompatDelegate.setDefaultNightMode(mode)
    }
}