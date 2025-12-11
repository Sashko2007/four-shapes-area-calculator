package com.example.lr_1_32

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ------- Circle -------
        val inputRadius = findViewById<EditText>(R.id.inputRadius)
        val btnCircle = findViewById<Button>(R.id.btnCircle)

        // ------- Square -------
        val inputSquare = findViewById<EditText>(R.id.inputSquare)
        val btnSquare = findViewById<Button>(R.id.btnSquare)

        // ------- Rectangle -------
        val inputRectA = findViewById<EditText>(R.id.inputRectA)
        val inputRectB = findViewById<EditText>(R.id.inputRectB)
        val btnRectangle = findViewById<Button>(R.id.btnRectangle)

        // ------- Triangle -------
        val inputTriangleBase = findViewById<EditText>(R.id.inputTriangleBase)
        val inputTriangleHeight = findViewById<EditText>(R.id.inputTriangleHeight)
        val btnTriangle = findViewById<Button>(R.id.btnTriangle)

        // ------- OUTPUT -------
        val output = findViewById<TextView>(R.id.output)


        // ---------- Logic for Circle ----------
        btnCircle.setOnClickListener {
            val r = inputRadius.text.toString().toDoubleOrNull()

            if (r == null) {
                output.text = "Помилка: введіть радіус!"
                return@setOnClickListener
            }

            val area = Math.PI * r * r
            output.text = "Площа кола: $area"
        }

        // ---------- Logic for Square ----------
        btnSquare.setOnClickListener {
            val s = inputSquare.text.toString().toDoubleOrNull()

            if (s == null) {
                output.text = "Помилка: введіть сторону квадрата!"
                return@setOnClickListener
            }

            val area = s * s
            output.text = "Площа квадрата: $area"
        }

        // ---------- Logic for Rectangle ----------
        btnRectangle.setOnClickListener {
            val a = inputRectA.text.toString().toDoubleOrNull()
            val b = inputRectB.text.toString().toDoubleOrNull()

            if (a == null || b == null) {
                output.text = "Помилка: введіть обидві сторони!"
                return@setOnClickListener
            }

            val area = a * b
            output.text = "Площа прямокутника: $area"
        }

        // ---------- Logic for Triangle ----------
        btnTriangle.setOnClickListener {
            val base = inputTriangleBase.text.toString().toDoubleOrNull()
            val height = inputTriangleHeight.text.toString().toDoubleOrNull()

            if (base == null || height == null) {
                output.text = "Помилка: введіть основу і висоту!"
                return@setOnClickListener
            }

            val area = 0.5 * base * height
            output.text = "Площа трикутника: $area"
        }
    }
}