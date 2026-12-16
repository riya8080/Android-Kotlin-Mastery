package com.learning.androidmastery

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)
        val tvProductId = findViewById<TextView>(R.id.tvProductId)
        val btnReturn = findViewById<Button>(R.id.btnReturn)

        val productId = intent.getIntExtra(
            MainActivity.EXTRA_PRODUCT_ID,
            -1
        )

        tvProductId.text = "Selected Product ID: $productId"

        btnReturn.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra(
                    MainActivity.EXTRA_RESULT_MESSAGE,
                    "Product $productId selected successfully!"
                )
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}