package com.example.escapecall.presentation.modules.splash

import android.os.Handler
import android.os.Looper
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.escapecall.common.infraestructure.SharedPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel for the Splash screen.
 * Manages the initialization flow and checks if the user is registered and logged in.
 *
 * @property preferences SharedPreferences instance to access saved user data.
 */
@HiltViewModel
class SplashViewModel @Inject constructor(private val preferences: SharedPreferences): ViewModel() {

    private val _isRegistered = MutableLiveData<Boolean>()
    val isRegistered: LiveData<Boolean> = _isRegistered

    /**
     * Initiates the flow by delaying the check for user login status.
     */
    fun initFlow() {
        Handler(Looper.getMainLooper()).postDelayed({
            checkUserLoggedIn()
        }, 2000)
    }

    /**
     * Checks if the user is registered and logged in, and updates the LiveData accordingly.
     */
    private fun checkUserLoggedIn() {
        val isRegistered = isUserRegistered()
        val isLogged = isUserLogged()
        _isRegistered.value = isRegistered && isLogged
    }

    /**
     * Checks if the user is registered by verifying saved email and password.
     *
     * @return True if the user is registered, false otherwise.
     */
    private fun isUserRegistered(): Boolean {
        return preferences.eMailSaved != null && preferences.passwdSaved != null
    }

    /**
     * Checks if the user is logged in by verifying current email and password.
     *
     * @return True if the user is logged in, false otherwise.
     */
    private fun isUserLogged(): Boolean {
        return preferences.eMail != null && preferences.passwd != null && preferences.eMail != "" && preferences.passwd != ""
    }

}