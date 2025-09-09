package com.example.lab_week02_b

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class ResultActivity : AppCompatActivity() {
    companion object {
        private const val COLOR_KEY = "COLOR_KEY"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val colorCode = intent.getStringExtra(COLOR_KEY)?.trim()

        val backgroundScreen = findViewById<ConstraintLayout>(R.id.background_screen)
        val resultMessage = findViewById<TextView>(R.id.color_code_result_message)

        if (!colorCode.isNullOrEmpty()) {
            try {
                val formatted = "#$colorCode"
                backgroundScreen.setBackgroundColor(Color.parseColor(formatted))
                resultMessage.text = getString(
                    R.string.color_code_result_message,
                    formatted.uppercase()
                )
            } catch (e: Exception) {
                Toast.makeText(this, "Error parsing color: $colorCode", Toast.LENGTH_LONG).show()
            }
        } else {
            Toast.makeText(this, "No color code received!", Toast.LENGTH_LONG).show()
        }
    }
}
