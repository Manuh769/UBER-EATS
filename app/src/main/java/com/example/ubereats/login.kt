package com.example.ubereats

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.text.style.ForegroundColorSpan
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // ===== VIEW REFERENCES =====
        val myemail = findViewById<EditText>(R.id.myemail)
        val mypassword = findViewById<EditText>(R.id.mypassword)
        val btnlogin = findViewById<Button>(R.id.btnlogin)
        val tvregister = findViewById<TextView>(R.id.tvregister)

        // ===== LOGIN BUTTON LOGIC =====
        btnlogin.setOnClickListener {

            try {
                val email = myemail.text.toString().trim()
                val password = mypassword.text.toString().trim()

                // 🔴 Check empty fields
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this, "Fill all the fields", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // 🟣 ADMIN LOGIN
                if (email == "uber@gmail.com" && password == "uber123") {

                    Toast.makeText(this, "Admin login successful", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, Admin::class.java)
                    startActivity(intent)
                    finish() // prevents back navigation to login
                }

                // 🟢 NORMAL USER LOGIN
                else {

                    Toast.makeText(this, "User login successful", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, myHome::class.java)
                    startActivity(intent)
                    finish()
                }

            } catch (e: Exception) {

                Toast.makeText(
                    this,
                    "Login error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()

                e.printStackTrace()
            }
        }

        // ===== CLICKABLE "REGISTER HERE" TEXT =====
        val fullText = "Do not have an account? Register here"
        val spannable = SpannableString(fullText)

        val start = fullText.indexOf("Register here")
        val end = start + "Register here".length

        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            }
        }

        spannable.setSpan(clickableSpan, start, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#FF6B00")),
            start,
            end,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        tvregister.text = spannable
        tvregister.movementMethod = LinkMovementMethod.getInstance()

        // ===== EDGE-TO-EDGE SYSTEM BARS HANDLING =====
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }
}