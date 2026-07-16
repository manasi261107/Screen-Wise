package com.example.screenwise.utils

import android.content.Context

class PreferenceHelper(context: Context) {

    private val prefs = context.getSharedPreferences("ScreenWisePrefs", Context.MODE_PRIVATE)

    fun saveDailyLimit(hours: Int) {
        prefs.edit().putInt("daily_limit", hours).apply()
    }

    fun getDailyLimit(): Int {
        return prefs.getInt("daily_limit", 3)
    }
}