package com.example.michalguzniczaklab2_3

import android.os.Bundle
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // mapowanie: nazwa wpisywana -> zasób drawable
    private val imagesMap = mapOf(
        "mem2" to R.drawable.mem2,
        "troll" to R.drawable.troll
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val imageView = findViewById<ImageView>(R.id.imageView)
        val input = findViewById<AutoCompleteTextView>(R.id.autoCompleteTextView)
        val buttonShow = findViewById<Button>(R.id.buttonShow)

        buttonShow.setOnClickListener {
            val name = input.text.toString().trim().lowercase()

            val resId = imagesMap[name]
            if (resId != null) {
                imageView.setImageResource(resId)
            } else {
                Toast.makeText(
                    this,
                    "Nie znaleziono obrazka: $name (spróbuj: mem2, troll)",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}