package com.example.socialsparkapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val timeInput = findViewById<EditText>(R.id.timeInput)
        val resultText = findViewById<TextView>(R.id.resultText)
        val suggestButton = findViewById<Button>(R.id.suggestButton)
        val resetButton = findViewById<Button>(R.id.resetButton)

        suggestButton.setOnClickListener {

            val time = timeInput.text.toString().lowercase()

            if (time.isEmpty()) {

                Toast.makeText(this,
                    "Please enter a time of day to get a spark!",
                    Toast.LENGTH_LONG).show()

            } else if (time == "morning") {

                resultText.text =
                    "Send a 'Good morning' text to a family member "

            } else if (time == "mid-morning") {

                resultText.text =
                    "Reach out to a colleague with a quick 'Thank you.'"

            } else if (time == "afternoon") {

                resultText.text =
                    "Share a funny meme or interesting link with a friend."

            } else if (time == "afternoon snack time") {

                resultText.text =
                    "Send a quick 'Thinking of you' message."

            } else if (time == "dinner") {

                resultText.text =
                    "Call a friend or relative for a 5-minute catch-up."

            } else if (time == "night" || time == "after dinner") {

                resultText.text =
                    "Leave a thoughtful comment on a friend's post."

            } else {

                resultText.text =
                    "Invalid input. Try Morning, Afternoon, Dinner, or Night."
            }
        }

        resetButton.setOnClickListener {

            timeInput.text.clear()
            resultText.text = ""

        }
    }
}