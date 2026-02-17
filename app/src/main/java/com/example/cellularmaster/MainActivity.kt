package com.example.cellularmaster // <-- Apna package name check karein

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var tvScore: TextView
    private lateinit var tvLives: TextView
    private lateinit var tvValueI: TextView
    private lateinit var tvValueJ: TextView
    private lateinit var tvResult: TextView
    private lateinit var buttons: List<Button>

    private var intScore = 0
    private var intLives = 3
    private var correctN = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvScore = findViewById(R.id.tvScore)
        tvLives = findViewById(R.id.tvLives)
        tvValueI = findViewById(R.id.tvValueI)
        tvValueJ = findViewById(R.id.tvValueJ)
        tvResult = findViewById(R.id.tvResult)

        buttons = listOf(
            findViewById(R.id.btnOption1),
            findViewById(R.id.btnOption2),
            findViewById(R.id.btnOption3)
        )

        generateQuestion()

        buttons.forEach { button ->
            button.setOnClickListener { checkAnswer(button) }
        }
    }

    private fun generateQuestion() {
        if (intLives <= 0) {
            tvResult.text = "⚡ SYSTEM OVERLOAD\nFinal Score: $intScore"
            tvResult.setTextColor(Color.parseColor("#F43F5E"))
            buttons.forEach { it.visibility = View.GONE }
            return
        }

        tvResult.text = ""

        // Random values between 1 and 3 for balanced gameplay
        val i = Random.nextInt(1, 4)
        val j = Random.nextInt(0, 3)

        tvValueI.text = i.toString()
        tvValueJ.text = j.toString()

        // Core Formula Logic
        correctN = (i * i) + (i * j) + (j * j)

        val options = mutableSetOf(correctN)
        while (options.size < 3) {
            val wrong = correctN + Random.nextInt(-5, 6)
            if (wrong > 0 && wrong != correctN) options.add(wrong)
        }

        val shuffledOptions = options.toList().shuffled()
        for (index in buttons.indices) {
            buttons[index].text = shuffledOptions[index].toString()
            buttons[index].setBackgroundColor(Color.parseColor("#334155"))
            buttons[index].isEnabled = true
        }
    }

    private fun checkAnswer(clickedButton: Button) {
        val selectedAns = clickedButton.text.toString().toInt()
        buttons.forEach { it.isEnabled = false } // Stop multiple clicks

        if (selectedAns == correctN) {
            intScore += 10
            clickedButton.setBackgroundColor(Color.parseColor("#22C55E"))
            tvScore.text = "SCORE: $intScore"
            tvResult.text = "OPTIMAL REUSE! 📡"
            tvResult.setTextColor(Color.parseColor("#22C55E"))
        } else {
            intLives--
            clickedButton.setBackgroundColor(Color.parseColor("#EF4444"))
            updateLivesUI()
            tvResult.text = "CO-CHANNEL INTERFERENCE! (N=$correctN)"
            tvResult.setTextColor(Color.parseColor("#EF4444"))
        }

        Handler(Looper.getMainLooper()).postDelayed({
            generateQuestion()
        }, 1200)
    }

    private fun updateLivesUI() {
        val hearts = "❤️".repeat(intLives)
        tvLives.text = if (intLives > 0) hearts else "💀"
    }
}