package com.learning.androidmastery


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import kotlin.jvm.java


class MainActivity : ComponentActivity() {
    private lateinit var tvResult: TextView
    companion object {
        const val EXTRA_PRODUCT_ID = "PRODUCT_ID"
        const val EXTRA_RESULT_MESSAGE = "RESULT_MESSAGE"
    }

    private val productLauncher =
        registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->

            if (result.resultCode == RESULT_OK) {

                val message = result.data
                    ?.getStringExtra(EXTRA_RESULT_MESSAGE)
                tvResult.text = message ?: "No result received"
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvResult = findViewById(R.id.tvResult)
        val btnOpenProduct = findViewById<Button>(R.id.btnOpenProduct)

        btnOpenProduct.setOnClickListener {
            val intent = Intent(this, ProductActivity::class.java)
            intent.putExtra(EXTRA_PRODUCT_ID, 101)
            productLauncher.launch(intent)
        }

    }
}

