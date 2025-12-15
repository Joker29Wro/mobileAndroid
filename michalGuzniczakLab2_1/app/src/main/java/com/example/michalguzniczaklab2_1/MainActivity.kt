package com.example.michalguzniczaklab2_1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AutoCompleteTextView
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    // Ta funkcja wywoła się po kliknięciu przycisku (android:onClick="sendMessage")
    fun sendMessage(view: View) {
        val autoCompleteTextView = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView)
        val textViewMessage = findViewById<TextView>(R.id.textViewMessage)

        val message = autoCompleteTextView.text.toString()

        textViewMessage.text = "Tekst: $message"

        Toast.makeText(this, "Wysłano: $message", Toast.LENGTH_SHORT).show()
    }
}