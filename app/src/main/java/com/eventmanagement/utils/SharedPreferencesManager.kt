package com.eventmanagement.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

class SharedPreferencesManager(context: Context) {
    
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()
    
    private val sharedPreferences: SharedPreferences =
        EncryptedSharedPreferences.create(
            context,
            Constants.SHARED_PREF_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    
    fun saveUser(userId: Int, email: String, name: String, role: String) {
        sharedPreferences.edit().apply {
            putInt(Constants.KEY_USER_ID, userId)
            putString(Constants.KEY_USER_EMAIL, email)
            putString(Constants.KEY_USER_NAME, name)
            putString(Constants.KEY_USER_ROLE, role)
            putBoolean(Constants.IS_LOGGED_IN, true)
            apply()
        }
    }
    
    fun getUserId(): Int {
        return sharedPreferences.getInt(Constants.KEY_USER_ID, -1)
    }
    
    fun getUserEmail(): String? {
        return sharedPreferences.getString(Constants.KEY_USER_EMAIL, null)
    }
    
    fun getUserName(): String? {
        return sharedPreferences.getString(Constants.KEY_USER_NAME, null)
    }
    
    fun getUserRole(): String? {
        return sharedPreferences.getString(Constants.KEY_USER_ROLE, null)
    }
    
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(Constants.IS_LOGGED_IN, false)
    }
    
    fun logout() {
        sharedPreferences.edit().clear().apply()
    }
}
