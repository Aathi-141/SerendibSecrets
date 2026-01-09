package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity

class Settings : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        setupBackButton()
        setupSwitches()
        setupNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish() // Simply go back to previous activity
        }
    }

    private fun setupSwitches() {
        // Daily Tips Switch
        findViewById<Switch>(R.id.switchDailyTips).setOnCheckedChangeListener { _, isChecked ->
            // Handle daily tips preference change
        }

        // New Recipes Switch
        findViewById<Switch>(R.id.switchNewRecipes).setOnCheckedChangeListener { _, isChecked ->
            // Handle new recipes preference change
        }

        // Reminder Switch
        findViewById<Switch>(R.id.switchReminder).setOnCheckedChangeListener { _, isChecked ->
            // Handle reminder preference change
        }
    }

    private fun setupNavigation() {
        val homeLayout = findViewById<LinearLayout>(R.id.navigation_home)
        val historyLayout = findViewById<LinearLayout>(R.id.navigation_history)
        val favoritesLayout = findViewById<LinearLayout>(R.id.navigation_favorites)
        val profileLayout = findViewById<LinearLayout>(R.id.navigation_profile)

        // Set click listeners
        homeLayout.setOnClickListener {
            startActivity(Intent(this, Welcome::class.java))
        }

        historyLayout.setOnClickListener {
            startActivity(Intent(this, History::class.java))
        }

        favoritesLayout.setOnClickListener {
            startActivity(Intent(this, Favorites::class.java))
        }

        profileLayout.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
        }
    }
}