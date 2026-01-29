package com.example.escapecall.common.infraestructure

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import javax.inject.Inject
import javax.inject.Singleton

/**
 * SharedPreferences class for managing encrypted shared preferences.
 *
 * @property context The application context.
 */
@Singleton
class SharedPreferences @Inject constructor(context: Context) {

    private val SHARED_NAME = "encryptedSharedPreferences"
    private val SHARED_EMAIL = "email"
    private val SHARED_PASSWORD = "passwd"
    private val SHARED_EMAIL_SAVED = "emailSaved"
    private val SHARED_PASSWORD_SAVED = "passwdSaved"
    private val SHARED_FIRST_CLEAR = "firstClear"

    private val masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC)

    private val storage: android.content.SharedPreferences = EncryptedSharedPreferences.create(
        SHARED_NAME,
        masterKeyAlias,
        context,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    /**
     * Property for getting and setting the email.
     */
    var eMail: String?
        get() = storage.getString(SHARED_EMAIL, null)
        set(value) {
            if (eMailSaved == null) {
                eMailSaved = value
            }
            storage.edit().putString(SHARED_EMAIL, value).apply()
        }

    /**
     * Property for getting and setting the password.
     */
    var passwd: String?
        get() = storage.getString(SHARED_PASSWORD, null)
        set(value) {
            if (passwdSaved == null) {
                passwdSaved = value
            }
            storage.edit().putString(SHARED_PASSWORD, value).apply()
        }

    /**
     * Property for getting the saved email.
     */
    var eMailSaved: String?
        get() = storage.getString(SHARED_EMAIL_SAVED, null)
        private set(value) = storage.edit().putString(SHARED_EMAIL_SAVED, value).apply()

    /**
     * Property for getting the saved password.
     */
    var passwdSaved: String?
        get() = storage.getString(SHARED_PASSWORD_SAVED, null)
        private set(value) = storage.edit().putString(SHARED_PASSWORD_SAVED, value).apply()

    /**
     * Property for getting and setting the first clear flag.
     */
    private var firstClear: Boolean
        get() = storage.getBoolean(SHARED_FIRST_CLEAR, true)
        set(value) = storage.edit().putBoolean(SHARED_FIRST_CLEAR, value).apply()

    /**
     * Clears the current login data.
     */
    fun clearCurrentLoginData() {
        if (firstClear) {
            eMailSaved = eMail
            passwdSaved = passwd
            firstClear = false
        }
        storage.edit().putString(SHARED_EMAIL, "").putString(SHARED_PASSWORD, "").apply()
    }
}