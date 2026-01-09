package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboarding3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding3)

        // Use the root view of the activity for edge-to-edge
        val rootView = window.decorView.rootView
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Start Journey -> Go to Welcome page
        findViewById<Button>(R.id.btnStart).setOnClickListener {
            startActivity(Intent(this, CreateAccount::class.java))
            finish()
        }

        // Back button -> Onboarding2
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            startActivity(Intent(this, Onboarding2::class.java))
            finish()
        }
    }
}