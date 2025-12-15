package com.example.michalguzniczaklab1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var counter = 0  // licznik kliknięć

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textViewCounter = findViewById<TextView>(R.id.textViewCounter)
        val buttonIncrease = findViewById<Button>(R.id.buttonIncrease)
        val buttonDecrease = findViewById<Button>(R.id.buttonDecrease)

        // Tekst początkowy – zgodnie z poleceniem
        textViewCounter.text = "Licznik kliknięć!"

        buttonIncrease.setOnClickListener {
            counter++
            textViewCounter.text = "Licznik: $counter"
        }

        buttonDecrease.setOnClickListener {
            counter--
            textViewCounter.text = "Licznik: $counter"
        }
    }
}