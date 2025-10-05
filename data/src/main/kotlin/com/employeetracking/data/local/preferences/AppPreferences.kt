package com.employeetracking.data.local.preferences

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.employeetracking.core.utils.Constants

class AppPreferences(context: Context) {
    
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()
    
    private val sharedPreferences: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        Constants.PREFS_NAME,
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )
    
    fun saveJwtToken(token: String) {
        sharedPreferences.edit()
            .putString(Constants.PREFS_JWT_TOKEN, token)
            .apply()
    }
    
    fun getJwtToken(): String? {
        return sharedPreferences.getString(Constants.PREFS_JWT_TOKEN, null)
    }
    
    fun saveRefreshToken(token: String) {
        sharedPreferences.edit()
            .putString(Constants.PREFS_REFRESH_TOKEN, token)
            .apply()
    }
    
    fun getRefreshToken(): String? {
        return sharedPreferences.getString(Constants.PREFS_REFRESH_TOKEN, null)
    }
    
    fun saveUserId(userId: String) {
        sharedPreferences.edit()
            .putString(Constants.PREFS_USER_ID, userId)
            .apply()
    }
    
    fun getUserId(): String? {
        return sharedPreferences.getString(Constants.PREFS_USER_ID, null)
    }
    
    fun setLoggedIn(isLoggedIn: Boolean) {
        sharedPreferences.edit()
            .putBoolean(Constants.PREFS_IS_LOGGED_IN, isLoggedIn)
            .apply()
    }
    
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(Constants.PREFS_IS_LOGGED_IN, false)
    }
    
    fun clearAll() {
        sharedPreferences.edit().clear().apply()
    }
}
