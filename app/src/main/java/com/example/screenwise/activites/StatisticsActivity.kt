package com.example.screenwise.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R
import com.example.screenwise.utils.PointsHelper
import com.example.screenwise.utils.PreferenceHelper
import com.example.screenwise.utils.ScreenTimeUtils
import com.example.screenwise.utils.StreakHelper

class StatisticsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statistics)

        val tvScreenTime = findViewById<TextView>(R.id.tvStatScreenTime)
        val tvPoints = findViewById<TextView>(R.id.tvStatPoints)
        val tvStreak = findViewById<TextView>(R.id.tvStatStreak)
        val tvGoal = findViewById<TextView>(R.id.tvStatGoal)

        val totalTime = ScreenTimeUtils().getTodayScreenTime(this)

        val hours = totalTime / (1000 * 60 * 60)
        val minutes = (totalTime % (1000 * 60 * 60)) / (1000 * 60)

        tvScreenTime.text = "📱 Today's Screen Time: ${hours}h ${minutes}m"

        val points = PointsHelper(this).getPoints()
        tvPoints.text = "⭐ Focus Points: $points"

        val streak = StreakHelper(this).getStreak()
        tvStreak.text = "🔥 Streak: $streak Days"

        val goal = PreferenceHelper(this).getDailyLimit()
        tvGoal.text = "🎯 Daily Goal: $goal Hours"
    }
}