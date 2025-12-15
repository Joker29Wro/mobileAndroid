package com.example.michalguzniczaklab1_2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random
import kotlin.math.min
import kotlin.math.max

class EvenOddCalculatorActivity : AppCompatActivity() {

    private var startNumber = 0
    private var endNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textViewRange = findViewById<TextView>(R.id.textViewRange)
        val textViewEvenSum = findViewById<TextView>(R.id.textViewEvenSum)
        val textViewOddSum = findViewById<TextView>(R.id.textViewOddSum)
        val buttonCalculate = findViewById<Button>(R.id.buttonCalculate)

        // Klik = nowy zakres + nowe sumy
        buttonCalculate.setOnClickListener {

            // Losowanie nowego zakresu przy każdym kliknięciu
            generateRandomRange()
            textViewRange.text = "Zakres: $startNumber - $endNumber"

            var evenSum = 0
            var oddSum = 0

            for (n in startNumber..endNumber) {
                if (n % 2 == 0) {
                    evenSum += n
                } else {
                    oddSum += n
                }
            }

            textViewEvenSum.text = "Suma parzystych: $evenSum"
            textViewOddSum.text = "Suma nieparzystych: $oddSum"
        }
    }

    private fun generateRandomRange() {
        val a = Random.nextInt(1, 101)
        val b = Random.nextInt(1, 101)

        startNumber = min(a, b)
        endNumber = max(a, b)
    }
}