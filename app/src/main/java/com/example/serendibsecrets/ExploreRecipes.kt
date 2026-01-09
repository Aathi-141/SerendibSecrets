package com.example.serendibsecrets

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class ExploreRecipes : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_explore_recipes)

        setupBackButton()
        setupBottomNavigation()

        setActiveTab(R.id.navigation_home)
    }

    private fun setupBackButton() {
        // Back button
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            onBackPressed()
        }

        // Handle system back press
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
    }

    private fun setupBottomNavigation() {
        // Home
        findViewById<LinearLayout>(R.id.navigation_home).setOnClickListener {
            setActiveTab(R.id.navigation_home)
            navigateTo(Welcome::class.java)
        }

        // History
        findViewById<LinearLayout>(R.id.navigation_history).setOnClickListener {
            setActiveTab(R.id.navigation_history)
            navigateTo(History::class.java)
        }

        // Favorites
        findViewById<LinearLayout>(R.id.navigation_favorites).setOnClickListener {
            setActiveTab(R.id.navigation_favorites)
            navigateTo(Favorites::class.java)
        }

        // Profile
        findViewById<LinearLayout>(R.id.navigation_profile).setOnClickListener {
            setActiveTab(R.id.navigation_profile)
            navigateTo(Profile::class.java)
        }
    }

    private fun setActiveTab(activeTabId: Int) {

        val homeLayout = findViewById<LinearLayout>(R.id.navigation_home)
        val historyLayout = findViewById<LinearLayout>(R.id.navigation_history)
        val favoritesLayout = findViewById<LinearLayout>(R.id.navigation_favorites)
        val profileLayout = findViewById<LinearLayout>(R.id.navigation_profile)

        val homeText = homeLayout.getChildAt(1) as TextView
        val historyText = historyLayout.getChildAt(1) as TextView
        val favoritesText = favoritesLayout.getChildAt(1) as TextView
        val profileText = profileLayout.getChildAt(1) as TextView

        // Reset all text colors to default
        homeText.setTextColor(Color.DKGRAY)
        historyText.setTextColor(Color.DKGRAY)
        favoritesText.setTextColor(Color.DKGRAY)
        profileText.setTextColor(Color.DKGRAY)

        // Set the active tab color
        val activeColor = ContextCompat.getColor(this, R.color.brand_green)

        when (activeTabId) {
            R.id.navigation_home -> homeText.setTextColor(activeColor)
            R.id.navigation_history -> historyText.setTextColor(activeColor)
            R.id.navigation_favorites -> favoritesText.setTextColor(activeColor)
            R.id.navigation_profile -> profileText.setTextColor(activeColor)
        }
    }

    private fun navigateTo(destination: Class<*>) {
        val intent = Intent(this, destination)

        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
    }
}