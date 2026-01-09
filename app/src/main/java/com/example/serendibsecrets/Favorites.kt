package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class Favorites : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_favorites)

        setupBackButton()
        setupUnfavoriteButtons()
        setupNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    private fun setupUnfavoriteButtons() {
        val unfavoriteButtons = listOf(
            R.id.unfavoriteBiriyani,
            R.id.unfavoriteUpma,
            R.id.unfavoriteDhal,
            R.id.unfavoriteKevum,
            R.id.unfavoriteStringHopper,
            R.id.unfavoriteJilebi,
            R.id.unfavoriteHelapa
        )

        for (id in unfavoriteButtons) {
            val button = findViewById<ImageButton>(id)
            button?.setOnClickListener {
                val parent = button.parent as LinearLayout
                val container = parent.parent as LinearLayout
                container.removeView(parent)
                Toast.makeText(this, "Removed from favorites", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupNavigation() {
        val homeLayout = findViewById<LinearLayout>(R.id.navigation_home)
        val historyLayout = findViewById<LinearLayout>(R.id.navigation_history)
        val favoritesLayout = findViewById<LinearLayout>(R.id.navigation_favorites)
        val profileLayout = findViewById<LinearLayout>(R.id.navigation_profile)


        val homeText = homeLayout.getChildAt(1) as TextView
        val historyText = historyLayout.getChildAt(1) as TextView
        val favoritesText = favoritesLayout.getChildAt(1) as TextView
        val profileText = profileLayout.getChildAt(1) as TextView

        val activeColor = ContextCompat.getColor(this, R.color.brand_green)
        val inactiveColor = android.graphics.Color.DKGRAY

        // Highlight favorites tab as active
        favoritesText.setTextColor(activeColor)

        // Set click listeners
        homeLayout.setOnClickListener {
            startActivity(Intent(this, Welcome::class.java))
        }

        historyLayout.setOnClickListener {
            startActivity(Intent(this, History::class.java))
        }

        favoritesLayout.setOnClickListener {

        }

        profileLayout.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
        }
    }
}