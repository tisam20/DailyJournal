package com.fatimahibtisam.dailyjournal

import android.content.Context

class PreferencesManager(context: Context) {

    private val prefs = context.getSharedPreferences("DailyJournalPrefs", Context.MODE_PRIVATE)

    companion object {
        const val KEY_USER_NAME = "user_name"
        const val KEY_DARK_MODE = "dark_mode"
    }

    fun setUserName(name: String) {
        prefs.edit().putString(KEY_USER_NAME, name).apply()
    }

    fun getUserName(): String {
        return prefs.getString(KEY_USER_NAME, "") ?: ""
    }

    fun setDarkMode(isDark: Boolean) {
        prefs.edit().putBoolean(KEY_DARK_MODE, isDark).apply()
    }

    fun isDarkMode(): Boolean {
        return prefs.getBoolean(KEY_DARK_MODE, false)
    }
}