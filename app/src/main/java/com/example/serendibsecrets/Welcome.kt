package com.example.serendibsecrets

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class Welcome : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        setupClickListeners()
        setupBottomNavigation()
        setActiveTab(R.id.navigation_home) // Set home as active when activity starts
    }

    private fun setupClickListeners() {

        findViewById<Button>(R.id.viewRecipeButton).setOnClickListener {
            navigateTo(Kottu::class.java)
        }


        findViewById<Button>(R.id.exploreButton).setOnClickListener {
            navigateTo(ExploreRecipes::class.java)
        }



        findViewById<ImageView>(R.id.backButton).setOnClickListener {
            goBackToCreateAccount()
        }

    }

    // --- NEW FUNCTION ---
    /**
     * Handles navigation back to the CreateAccount activity.
     * Finishes the current activity to remove it from the back stack.
     */
    private fun goBackToCreateAccount() {
        val intent = Intent(this, CreateAccount::class.java)
        startActivity(intent)
        finish() // Finish this activity so user returns to CreateAccount
    }

    // --- NEW CODE ---
    /**
     * Overrides the default back button press behavior.
     * Instead of exiting the app, it navigates to the CreateAccount activity.
     */
    override fun onBackPressed() {
        goBackToCreateAccount()
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navigation_home).setOnClickListener {
            setActiveTab(R.id.navigation_home)
            // Already on home screen, no need to navigate
        }

        findViewById<LinearLayout>(R.id.navigation_history).setOnClickListener {
            setActiveTab(R.id.navigation_history)
            navigateTo(History::class.java)
        }

        findViewById<LinearLayout>(R.id.navigation_favorites).setOnClickListener {
            setActiveTab(R.id.navigation_favorites)
            navigateTo(Favorites::class.java)
        }

        findViewById<LinearLayout>(R.id.navigation_profile).setOnClickListener {
            setActiveTab(R.id.navigation_profile)
            navigateTo(Profile::class.java)
        }
    }

    private fun setActiveTab(activeTabId: Int) {
        // Get references to all navigation text views
        val homeText = findViewById<TextView>(R.id.homeText)
        val historyText = findViewById<TextView>(R.id.historyText)
        val favoritesText = findViewById<TextView>(R.id.favoritesText)
        val profileText = findViewById<TextView>(R.id.profileText)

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
        startActivity(Intent(this, destination))
    }
}