package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class Profile : AppCompatActivity() {

    private lateinit var backButton: ImageButton
    private lateinit var settingsButton: ImageButton

    // Bottom navigation - corrected IDs to match XML
    private lateinit var homeLayout: LinearLayout
    private lateinit var historyLayout: LinearLayout
    private lateinit var favoritesLayout: LinearLayout
    private lateinit var profileLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize buttons
        backButton = findViewById(R.id.backButton)
        settingsButton = findViewById(R.id.settingsButton)

        // Handle back button click
        backButton.setOnClickListener {
            onBackPressed()
        }

        // Handle settings button click
        settingsButton.setOnClickListener {
            val intent = Intent(this, Settings::class.java)
            startActivity(intent)
        }

        // Initialize bottom navigation
        homeLayout = findViewById(R.id.navigation_home)
        historyLayout = findViewById(R.id.navigation_history)
        favoritesLayout = findViewById(R.id.navigation_favorites)
        profileLayout = findViewById(R.id.navigation_profile)

        // Set click listeners
        homeLayout.setOnClickListener {
            startActivity(Intent(this, Welcome::class.java))
            finish()
        }

        historyLayout.setOnClickListener {
            startActivity(Intent(this, History::class.java))
            finish()
        }

        favoritesLayout.setOnClickListener {
            startActivity(Intent(this, Favorites::class.java))
            finish()
        }

        profileLayout.setOnClickListener {

        }
    }
}