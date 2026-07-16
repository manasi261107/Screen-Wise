package com.example.screenwise.activities

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R
import com.example.screenwise.utils.PointsHelper
import com.example.screenwise.utils.StreakHelper

class FocusActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStart: Button

    private var timer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_focus)

        tvTimer = findViewById(R.id.tvTimer)
        btnStart = findViewById(R.id.btnStart)

        btnStart.setOnClickListener {

            timer?.cancel()

            // 30 seconds for testing
            // Change to 25 * 60 * 1000 for 25 minutes later
            timer = object : CountDownTimer(30 * 1000, 1000) {

                override fun onTick(millisUntilFinished: Long) {

                    val minutes = millisUntilFinished / 1000 / 60
                    val seconds = (millisUntilFinished / 1000) % 60

                    tvTimer.text = String.format("%02d:%02d", minutes, seconds)
                }

                override fun onFinish() {

                    tvTimer.text = "00:00"

                    // Add 50 Focus Points
                    val pointsHelper = PointsHelper(this@FocusActivity)
                }
            }
        }
    }
}