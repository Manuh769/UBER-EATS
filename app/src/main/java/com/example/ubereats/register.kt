package com.example.ubereats

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_register)

            val names = findViewById<EditText>(R.id.names)
            val email = findViewById<EditText>(R.id.email)
            val phone = findViewById<EditText>(R.id.myphonenumber)
            val location = findViewById<EditText>(R.id.location)
            val password = findViewById<EditText>(R.id.mypassword)
            val confirmPassword = findViewById<EditText>(R.id.myconfirmpassword)
            val btnRegister = findViewById<Button>(R.id.btnregister)
            val tvLogin = findViewById<TextView>(R.id.tvlogin)

            val sharedPreferences: SharedPreferences =
                getSharedPreferences("UserData", MODE_PRIVATE)

            // REGISTER BUTTON
            btnRegister.setOnClickListener {

                try {
                    val fullName = names.text.toString().trim()
                    val userEmail = email.text.toString().trim()
                    val userPhone = phone.text.toString().trim()
                    val userLocation = location.text.toString().trim()
                    val userPassword = password.text.toString().trim()
                    val userConfirmPassword = confirmPassword.text.toString().trim()

                    if (fullName.isEmpty() || userEmail.isEmpty() ||
                        userPhone.isEmpty() || userLocation.isEmpty() ||
                        userPassword.isEmpty() || userConfirmPassword.isEmpty()
                    ) {
                        Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    if (userPassword.length < 8) {
                        Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    if (userPassword != userConfirmPassword) {
                        Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                        return@setOnClickListener
                    }

                    // SAVE DATA
                    val editor = sharedPreferences.edit()
                    editor.putString("name", fullName)
                    editor.putString("email", userEmail)
                    editor.putString("phone", userPhone)
                    editor.putString("location", userLocation)
                    editor.putString("password", userPassword)
                    editor.apply()

                    Toast.makeText(this, "Registration Successful", Toast.LENGTH_LONG).show()

                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()

                } catch (e: Exception) {
                    Toast.makeText(this, "Registration Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }

            // LOGIN LINK
            tvLogin.setOnClickListener {
                try {
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                } catch (e: Exception) {
                    Toast.makeText(this, "Error opening Login", Toast.LENGTH_LONG).show()
                }
            }

        } catch (e: Exception) {
            Toast.makeText(this, "Activity Error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}