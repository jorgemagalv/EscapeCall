package com.example.escapecall.presentation.modules.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.escapecall.common.infraestructure.SharedPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

/**
 * ViewModel for handling login logic.
 *
 * @property preferences SharedPreferences instance for storing and retrieving user data.
 */
@HiltViewModel
class LoginViewModel @Inject constructor(private val preferences: SharedPreferences) : ViewModel() {

    /**
     * LiveData to observe the correctness of the login data.
     */
    private val _isCorrect: MutableLiveData<Boolean> = MutableLiveData()
    val isCorrect: LiveData<Boolean> get() = _isCorrect

    /**
     * Handles the login button click event.
     *
     * @param eMail The email entered by the user.
     * @param password The password entered by the user.
     */
    fun clickedOnLogin(eMail: String, password: String) {
        val isEmailValid = isEmailValid(eMail)
        val isPasswordValid = isPasswordValid(password)

        if (isEmailValid && isPasswordValid) {
            // If the email and password are valid, check if the user is registered
            if (!isUserRegistered()) {
                // If not registered, save the data in shared preferences
                preferences.eMail = eMail
                preferences.passwd = password
                _isCorrect.value = true
            } else {
                // If registered, check if the user is logged in
                if (!isUserLogged()) {
                    if (preferences.eMailSaved != eMail && preferences.passwdSaved != password) {
                        _isCorrect.value = false // If email and password do not match, return false
                    } else if (preferences.eMailSaved != eMail || preferences.passwdSaved != password) {
                        _isCorrect.value = false // If either email or password do not match, return false
                    } else {
                        // If email and password match, save the data in shared preferences
                        preferences.eMail = eMail
                        preferences.passwd = password
                        _isCorrect.value = true
                    }
                } else {
                    // If logged in, proceed directly
                    _isCorrect.value = true
                }
            }
        } else {
            _isCorrect.value = false
        }
    }

    /**
     * Checks if the user is registered.
     *
     * @return True if the user is registered, false otherwise.
     */
    private fun isUserRegistered(): Boolean {
        return preferences.eMailSaved != null && preferences.passwdSaved != null
    }

    /**
     * Checks if the user is logged in.
     *
     * @return True if the user is logged in, false otherwise.
     */
    private fun isUserLogged(): Boolean {
        return preferences.eMail != "" && preferences.passwd != ""
    }

    /**
     * Validates the email format using regex.
     *
     * @param email The email to validate.
     * @return True if the email is valid, false otherwise.
     */
    private fun isEmailValid(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    /**
     * Validates the password length.
     *
     * @param password The password to validate.
     * @return True if the password has at least 6 characters, false otherwise.
     */
    private fun isPasswordValid(password: String): Boolean {
        return password.length >= 6
    }
}