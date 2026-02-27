package com.example.ubereats

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
//import com.example.ubereats.HomeActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // ===== Bottom Navigation =====
        val btnHome = findViewById<TextView>(R.id.btnHome)
        val btnOrders = findViewById<TextView>(R.id.btnOrders)
        val btnProfile = findViewById<TextView>(R.id.btnProfile)

        btnHome.setOnClickListener {
            val intent = Intent(this@ProfileActivity, myHome::class.java)
            startActivity(intent)
            finish()
        }


        // Go to Orders screen (change if needed)
        btnOrders.setOnClickListener {
            val intent = Intent(this@ProfileActivity, OrderSuccessActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Already on Profile
        btnProfile.setOnClickListener {
            Toast.makeText(this, "You are on Profile", Toast.LENGTH_SHORT).show()
        }

        // ===== Profile Menu Options =====
        val optionEditProfile = findViewById<LinearLayout>(R.id.optionEditProfile)
        val optionMyOrders = findViewById<LinearLayout>(R.id.optionMyOrders)
        val optionSettings = findViewById<LinearLayout>(R.id.optionSettings)
        val optionLogout = findViewById<LinearLayout>(R.id.optionLogout)

        optionEditProfile.setOnClickListener {
            Toast.makeText(this, "Edit Profile coming soon!", Toast.LENGTH_SHORT).show()
        }

        optionMyOrders.setOnClickListener {
            val intent = Intent(this@ProfileActivity, OrderSuccessActivity::class.java)
            startActivity(intent)
        }

        optionSettings.setOnClickListener {
            Toast.makeText(this, "Settings coming soon!", Toast.LENGTH_SHORT).show()
        }

        // ===== Logout =====
        optionLogout.setOnClickListener {
            Toast.makeText(this, "Logged out!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this@ProfileActivity, LoginActivity::class.java)
            startActivity(intent)

            // Clears all previous activities
            finishAffinity()
        }
    }
}