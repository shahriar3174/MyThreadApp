package com.example.mythreadapp

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.ComponentActivity
import kotlin.concurrent.thread

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContentView(R.layout.activity_main)

        // 2. Find the TextView by the ID you set in the XML
        val textView = findViewById<TextView>(R.id.hello_text)

        // 3. Start the background thread
        thread {
            repeat(times = 100) { index ->
                val remaining = 60 - index

                // Log the countdown
                Log.d("Countdown", remaining.toString())

                // 4. Update the UI safely using runOnUiThread
                runOnUiThread {
                    textView.text = remaining.toString()
                }

                // 5. Pause for 1 second
                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }
        }
    }
}