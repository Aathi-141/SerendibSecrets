package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboarding1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding1)

        // Use the root view of the activity for edge-to-edge
        val rootView = window.decorView.rootView
        ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Next  -> Onboarding2
        findViewById<Button>(R.id.btnDiscover).setOnClickListener {
            startActivity(Intent(this, Onboarding2::class.java))
            finish()
        }

        // Skip -> CreateAccount
        findViewById<TextView>(R.id.btnSkip).setOnClickListener {
            startActivity(Intent(this, CreateAccount::class.java))
            finish()
        }
    }
}