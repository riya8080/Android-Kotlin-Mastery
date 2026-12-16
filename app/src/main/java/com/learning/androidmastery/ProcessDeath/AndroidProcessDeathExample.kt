package com.learning.androidmastery.ProcessDeath

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import android.widget.Button
import android.widget.LinearLayout
import androidx.lifecycle.ViewModelProvider

class AndroidProcessDeathExample : ComponentActivity() {

    private lateinit var viewModel: CounterViewModel
    private lateinit var counterText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = ViewModelProvider(this)
            .get(CounterViewModel::class.java)

        counterText = TextView(this).apply {
            textSize = 24f
        }

        val button = Button(this).apply {
            text = "Increment"
            setOnClickListener {
                viewModel.increment()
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

    }

    private fun updateCounter() {
        counterText.text = "Count: ${viewModel.count}"
    }
}

/**
1. Android creates the ViewModel and supplies its SavedStateHandle.
2. count reads its value from the handle.
3. When the button is clicked, increment() updates the value.
4. The handle participates in saving the state.
5. When Android restores the Activity and ViewModel, the counter value can be restored too.
The Activity's default ViewModel factory supports SavedStateHandle for this setup.
Make sure your project includes the AndroidX Lifecycle ViewModel and saved-state dependencies
 */