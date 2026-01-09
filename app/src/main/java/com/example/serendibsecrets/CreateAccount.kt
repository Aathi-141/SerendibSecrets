package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CreateAccount : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_account)

        // Back button -> go to Onboarding3
        val backButton = findViewById<ImageButton>(R.id.backButton)
        backButton.setOnClickListener {
            startActivity(Intent(this, Onboarding3::class.java))
            finish()
        }

        // Email register button -> go to SignUp Activity
        val btnEmail = findViewById<Button>(R.id.btnEmail)
        btnEmail.setOnClickListener {
            startActivity(Intent(this, SignUp::class.java))
        }

        // Google button
        val btnGoogle = findViewById<Button>(R.id.btnGoogle)
        btnGoogle.setOnClickListener {
            Toast.makeText(this, "Google Sign-In clicked", Toast.LENGTH_SHORT).show()
        }

        // Apple button
        val btnApple = findViewById<Button>(R.id.btnApple)
        btnApple.setOnClickListener {
            Toast.makeText(this, "Apple Sign-In clicked", Toast.LENGTH_SHORT).show()
        }

        // Login prompt -> go to Login Activity
        val txtLogin = findViewById<TextView>(R.id.txtLogin)
        txtLogin.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
        }
    }
}
