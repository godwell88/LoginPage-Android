package com.example.firstui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class Loginpage : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        // Find your input fields (Make sure these IDs match your activity_login.xml)
        val emailField = findViewById<EditText>(R.id.etEmail)
        val passwordField = findViewById<EditText>(R.id.etPassword)
        val button = findViewById<Button>(R.id.submit)

        button.setOnClickListener {
            // Get the text entered by the user
            val enteredEmail = emailField.text.toString().trim()
            val enteredPassword = passwordField.text.toString().trim()

            // Check if the credentials match your hardcoded values
            if (enteredEmail == "godwellmahoso@gmail.com" && enteredPassword == "123456") {
                Toast.makeText(
                    this@Loginpage,
                    "Form Submitted",
                    Toast.LENGTH_LONG
                ).show()

                // Optional: Navigate to a home/dashboard activity here if needed
            } else {
                // Show failure message if they don't match
                Toast.makeText(
                    this@Loginpage,
                    "Log in failed",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        val newAccount = findViewById<Button>(R.id.newAccount)
        newAccount.setOnClickListener {
            val intent = Intent(this, Registrationpage::class.java)
            startActivity(intent)
        }
    }
}