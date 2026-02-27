package com.example.ubereats

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val summaryContainer = findViewById<LinearLayout>(R.id.orderSummaryContainer)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)

        // ===== RECEIVE DATA FROM HOME =====

        val cartMap =
            intent.getSerializableExtra("cartMap") as? HashMap<String, Int>

        val cartTotal = intent.getIntExtra("cartTotal", 0)

        // ===== DISPLAY ORDER SUMMARY =====

        summaryContainer.removeAllViews()

        if (cartMap != null && cartMap.isNotEmpty()) {

            for ((itemName, quantity) in cartMap) {

                val itemText = TextView(this)

                itemText.text = "$itemName x$quantity"
                itemText.textSize = 14f
                itemText.setTextColor(resources.getColor(android.R.color.black))

                summaryContainer.addView(itemText)
            }

        } else {

            val emptyText = TextView(this)
            emptyText.text = "No items in cart"
            summaryContainer.addView(emptyText)
        }

        // ===== SHOW TOTAL =====

        tvTotal.text = "Total: KSh $cartTotal"

        // ===== PLACE ORDER BUTTON =====

        btnPlaceOrder.setOnClickListener {

            Toast.makeText(this, "Order placed successfully!", Toast.LENGTH_LONG).show()

            val intent = Intent(this, OrderSuccessActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}