package com.hareem.nobelprizewinners.data.preferences

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {
    
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME, 
        Context.MODE_PRIVATE
    )
    
    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()
    
    var selectedTheme: String
        get() = prefs.getString(KEY_THEME, THEME_LIGHT) ?: THEME_LIGHT
        set(value) = prefs.edit().putString(KEY_THEME, value).apply()
    
    var username: String?
        get() = prefs.getString(KEY_USERNAME, null)
        set(value) = prefs.edit().putString(KEY_USERNAME, value).apply()
    
    var lastSyncTimestamp: Long
        get() = prefs.getLong(KEY_LAST_SYNC, 0L)
        set(value) = prefs.edit().putLong(KEY_LAST_SYNC, value).apply()
    
    fun clearUserData() {
        prefs.edit().apply {
            remove(KEY_IS_LOGGED_IN)
            remove(KEY_USERNAME)
            apply()
        }
    }
    
    companion object {
        private const val PREFS_NAME = "nobel_prefs"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_THEME = "theme"
        private const val KEY_USERNAME = "username"
        private const val KEY_LAST_SYNC = "last_sync"
        
        const val THEME_LIGHT = "light"
        const val THEME_DARK = "dark"
        const val THEME_GOLDEN = "golden"
    }
}
