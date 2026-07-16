


package com.example.screenwise.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R
import com.example.screenwise.utils.NotificationHelper
import com.example.screenwise.utils.PreferenceHelper
import com.example.screenwise.utils.ScreenTimeUtils
import com.example.screenwise.utils.PointsHelper
class DashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvScreenTime: TextView
    private lateinit var tvGoal: TextView
    private lateinit var tvPoints: TextView
    private lateinit var tvStreak: TextView
    private lateinit var progressBar: ProgressBar

    private lateinit var btnChallenge: Button
    private lateinit var btnStatistics: Button
    private lateinit var btnSettings: Button
    private lateinit var btnFocus: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // TextViews
        tvWelcome = findViewById(R.id.tvWel)
        tvScreenTime = findViewById(R.id.tvScreent)
        tvGoal = findViewById(R.id.tvGoal)
        tvPoints = findViewById(R.id.tvPoints)
        tvStreak = findViewById(R.id.tvStreak)

        // ProgressBar
        progressBar = findViewById(R.id.progressb)

        // Buttons
        btnChallenge = findViewById(R.id.btnChallenge)
        btnStatistics = findViewById(R.id.btnStatistics)
        btnSettings = findViewById(R.id.btnSettings)
        btnFocus = findViewById(R.id.btnFocus)

        // Welcome Text
        tvWelcome.text = "Welcome 👋"

        // Get Screen Time
        val screenTimeUtils = ScreenTimeUtils()
        val totalTime = screenTimeUtils.getTodayScreenTime(this)

        val hours = totalTime / (1000 * 60 * 60)
        val minutes = (totalTime % (1000 * 60 * 60)) / (1000 * 60)

        tvScreenTime.text = "Today's Screen Time: ${hours}h ${minutes}m"

        // Daily Goal
        val preferenceHelper = PreferenceHelper(this)
        val dailyLimit = preferenceHelper.getDailyLimit()

        tvGoal.text = "Daily Goal: ${dailyLimit} Hours"

        // Progress Bar + Notification
        progressBar.progress =
            if (hours >= dailyLimit) {
                NotificationHelper(this).showLimitNotification()
                100
            } else {
                ((hours * 100) / dailyLimit).toInt()
            }

        // Points & Streak
        tvPoints.text = "⭐ Focus Points: 120"
        tvStreak.text = "🔥 Streak: 5 Days"

        // Button Clicks
        btnChallenge.setOnClickListener {
            startActivity(Intent(this, ChallengeActivity::class.java))
        }

        btnStatistics.setOnClickListener {
            startActivity(Intent(this, StatisticsActivity::class.java))
        }

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }

        btnFocus.setOnClickListener {
            startActivity(Intent(this, FocusActivity::class.java))
        }
    }
}
/*
package com.example.screenwise.activities
import com.example.screenwise.utils.PreferenceHelper
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R
import com.example.screenwise.utils.ScreenTimeUtils

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvScreenTime: TextView
    private lateinit var tvGoal: TextView
    private lateinit var tvPoints: TextView
    private lateinit var tvStreak: TextView
    private lateinit var progressBar: ProgressBar

    private lateinit var btnChallenge: Button
    private lateinit var btnStatistics: Button
    private lateinit var btnSettings: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvWelcome = findViewById(R.id.tvWel)
        tvScreenTime = findViewById(R.id.tvScreent)
        tvGoal = findViewById(R.id.tvGoal)
        tvPoints = findViewById(R.id.tvPoints)
        tvStreak = findViewById(R.id.tvStreak)
        progressBar = findViewById(R.id.progressb)

        btnChallenge = findViewById(R.id.btnChallenge)
        btnStatistics = findViewById(R.id.btnStatistics)
        btnSettings = findViewById(R.id.btnSettings)

        tvWelcome.text = "Welcome 👋"
        tvGoal.text = "Daily Goal: 3 Hours"
        tvPoints.text = "⭐ Focus Points: 120"
        tvStreak.text = "🔥 Streak: 5 Days"

        // Get today's screen time
        val screenTimeUtils = ScreenTimeUtils()
        val totalTime = screenTimeUtils.getTodayScreenTime(this)

        val hours = totalTime / (1000 * 60 * 60)
        val minutes = (totalTime % (1000 * 60 * 60)) / (1000 * 60)

        tvScreenTime.text = "Today's Screen Time: ${hours}h ${minutes}m"

        progressBar.progress = if (hours >= 3) 100 else ((hours * 100) / 3).toInt()

        btnChallenge.setOnClickListener {
            startActivity(Intent(this, ChallengeActivity::class.java))
        }

        btnStatistics.setOnClickListener {
            startActivity(Intent(this, StatisticsActivity::class.java))
        }

        btnSettings.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }
}*/
