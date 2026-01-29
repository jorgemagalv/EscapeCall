package com.example.escapecall

import android.app.Application
import com.example.escapecall.common.infraestructure.SharedPreferences
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

/**
 * EscapeCallApp is the main application class that is initialized at the start of the application.
 * It uses Dagger Hilt for dependency injection.
 */
@HiltAndroidApp
class EscapeCallApp: Application(){

    @Inject
    lateinit var sharedPreferences: SharedPreferences

    /**
     * Method called when the application is first created.
     * Global components can be initialized here.
     */
    override fun onCreate() {
        super.onCreate()
    }
}