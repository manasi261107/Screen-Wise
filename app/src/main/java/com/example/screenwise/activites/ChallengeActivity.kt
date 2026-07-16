package com.example.screenwise.activities

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R

class ChallengeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_challenge)

        val btnComplete = findViewById<Button>(R.id.btnComplete)

        btnComplete.setOnClickListener {
            Toast.makeText(this, "Challenge Completed! +100 Points", Toast.LENGTH_SHORT).show()
        }
    }
}