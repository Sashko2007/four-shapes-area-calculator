package com.example.lr_1_32

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.lr_1_32.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputRadius = findViewById<EditText>(R.id.inputRadius)
        val btnCircle = findViewById<Button>(R.id.btnCircle)
        val output = findViewById<TextView>(R.id.output)

        btnCircle.setOnClickListener {
            val r = inputRadius.text.toString().toDoubleOrNull()

            if (r == null) {
                output.text = "Помилка: введіть число!"
                return@setOnClickListener
            }

            val area = Math.PI * r * r
            output.text = "Площа кола: $area"
        }
    }
}
