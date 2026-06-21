package com.example.relativelayout

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.etName)
        val courseInput = findViewById<EditText>(R.id.etCourse)
        val resultText = findViewById<TextView>(R.id.tvResult)
        val showButton = findViewById<Button>(R.id.btnShow)

        showButton.setOnClickListener {
            val name = nameInput.text.toString().trim().ifEmpty { "Student" }
            val course = courseInput.text.toString().trim().ifEmpty { "Android" }
            resultText.text = "Hello $name, you selected $course."
        }
    }
}
