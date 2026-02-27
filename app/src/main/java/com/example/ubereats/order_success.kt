package com.example.ubereats


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val btnTrack = findViewById<Button>(R.id.btnTrackOrder)
        val btnBack = findViewById<Button>(R.id.btnBackToHome)

        // Optional: Show total or payment method if desired
        val payment = intent.getStringExtra("paymentMethod")
        val total = intent.getIntExtra("cartTotal", 0)

        val tvInfo = TextView(this)
        tvInfo.text = "Payment: $payment\nTotal: KSh $total"
        // You can add this to your layout if you want, e.g.,
        // findViewById<LinearLayout>(R.id.orderInfoLayout).addView(tvInfo)

        btnTrack.setOnClickListener {
            Toast.makeText(this, "Tracking your Product!", Toast.LENGTH_SHORT).show()
        }

        btnBack.setOnClickListener {
            startActivity(Intent(this, myHome::class.java)) // Correct class name
            finish()
        }
    }
}