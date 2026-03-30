package com.example.socialsparksapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText = findViewById<EditText>(editTextTime)
        val btn = findViewById<Button>(buttonSuggest)
        val btnClear = findViewById<Button>(clearButton)
        val textView = findViewById<TextView>(textViewResult)

        // Suggestion Button
            btn.setOnClickListener {

            val time = editText.text.toString().trim().lowercase()

            when (time == "") {
                textView.text = "Please enter a time of day."
            }
            else if (time == "morning" || time == "am") {
                textView.text = "Send a 'Good morning' text to a family member."
            }
            else if (time == "afternoon" || time == "pm") {
                textView.text = "Share a funny meme with a friend."
            }
            else if (time == "dinner" || time == "evening") {
                textView.text = "Call a friend for a 5-minute catch-up."
            }
            else if (time == "night") {
                textView.text = "Leave a thoughtful comment on a friend's post."
            }
            else {
                textView.text = "Invalid input. Try: Morning, Afternoon, Dinner, Night."
            }
        }

        // Reset Button
        btnClear.setOnClickListener {
            editText.text.clear()
            textView.text = ""
        }
    }
}