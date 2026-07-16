package com.example.screenwise.utils

import android.content.Context

class StreakHelper(context: Context) {

    private val prefs =
        context.getSharedPreferences("ScreenWisePrefs", Context.MODE_PRIVATE)

    fun getStreak(): Int {
        return prefs.getInt("streak", 0)
    }

    fun increaseStreak() {
        val current = getStreak()
        prefs.edit().putInt("streak", current + 1).apply()
    }
}