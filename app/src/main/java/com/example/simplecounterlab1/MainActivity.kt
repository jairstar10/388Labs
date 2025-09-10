package com.example.simplecounterlab1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    // 🔹 Variable to track the counter
    var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Keep system bar padding setup
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔹 Reference your Button and TextView
        val button = findViewById<Button>(R.id.tapButton)
        val textView = findViewById<TextView>(R.id.counterText)

        // 🔹 Update counter when button is clicked
        button.setOnClickListener {
            counter++                           // add 1 to counter
            textView.text = counter.toString() // update TextView
        }
    }
}