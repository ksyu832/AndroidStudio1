package com.example.additionaltask

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val button1 = findViewById<Button>(R.id.btnHappy)
        val button2 = findViewById<Button>(R.id.btnNeutral)
        val button3 = findViewById<Button>(R.id.btnSad)

        val image = findViewById<ImageView>(R.id.moodImage)

        val text = findViewById<TextView>(R.id.responseText)

        button1.setOnClickListener {
            text.text = "Хорошо! Ура!"
            image.setImageResource(R.drawable.happy)
        }

        button2.setOnClickListener {
            text.text = "Нормально, бывает"
            image.setImageResource(R.drawable.neutral)
        }

        button3.setOnClickListener {
            text.text = "Не грусти!"
            image.setImageResource(R.drawable.sad)
        }
    }
}