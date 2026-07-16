package com.example.screenwise.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.screenwise.R
import com.example.screenwise.utils.PreferenceHelper

class SettingsActivity : AppCompatActivity() {

    private lateinit var etLimit: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        etLimit = findViewById(R.id.etLimit)
        btnSave = findViewById(R.id.btnSave)

        val preferenceHelper = PreferenceHelper(this)

        etLimit.setText(preferenceHelper.getDailyLimit().toString())

        btnSave.setOnClickListener {

            val limit = etLimit.text.toString().toIntOrNull()

            if (limit != null && limit > 0) {

                preferenceHelper.saveDailyLimit(limit)

                Toast.makeText(
                    this,
                    "Daily Limit Saved Successfully!",
                    Toast.LENGTH_SHORT
                ).show()

                finish()

            } else {

                Toast.makeText(
                    this,
                    "Enter a valid number",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}