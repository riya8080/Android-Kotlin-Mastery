package com.learning.androidmastery

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding


//Activity to preserve a counter during rotation
class ConfigurationChangesExample : ComponentActivity() {
    private var count = 0
    private lateinit var counterText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        count = savedInstanceState?.getInt("COUNTER_VALUE") ?: 0

        counterText = TextView(this).apply {
            textSize = 24f
        }

        val button = Button(this).apply {
            text = "Increment"
            setOnClickListener {
                count++
                updateCounter()
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(counterText)
            addView(button)
        }

        setContentView(layout)
        updateCounter()

        // 2. Apply system bar padding to your root layout
        ViewCompat.setOnApplyWindowInsetsListener(layout) { view, windowInsets ->
            val insets = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.updatePadding(
                left = insets.left,
                top = insets.top,
                right = insets.right,
                bottom = insets.bottom
            )
            WindowInsetsCompat.CONSUMED
        }
    }

    private fun updateCounter() {
        counterText.text = "Count: $count"
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt("COUNTER_VALUE", count)
        super.onSaveInstanceState(outState)
    }
}

/**
 1. private var count = 0 – Stores the counter in the Activity.
 2. savedInstanceState?.getInt(...) – Restores the previous value when available.
 3. ?: 0 – Uses zero when there is no saved value.
 4. onSaveInstanceState() – Saves the counter into a Bundle.
 5. putInt() – Stores an integer using a key.
 6. updateCounter() – Updates the displayed counter.
 Try it: Run the app, increment the counter to 5, rotate the emulator, and check whether the counter remains 5.
 */
