package com.example.screenwise.utils

import android.content.Context

class PointsHelper(context: Context) {

    private val prefs =
        context.getSharedPreferences("ScreenWisePrefs", Context.MODE_PRIVATE)

    fun getPoints(): Int {
        return prefs.getInt("points", 0)
    }

    fun addPoints(points: Int) {
        val currentPoints = getPoints()
        prefs.edit().putInt("points", currentPoints + points).apply()
    }
}