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

class Kottu : AppCompatActivity() {

    private var isFavorite = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kottu)

        setupTabs()
        setupButtons()
        setupNavigation()
    }

    private fun setupTabs() {
        val tabIngredients = findViewById<TextView>(R.id.tabIngredients)
        val tabPreparation = findViewById<TextView>(R.id.tabPreparation)
        val tabTips = findViewById<TextView>(R.id.tabTips)

        val contentIngredients = findViewById<TextView>(R.id.contentIngredients)
        val contentPreparation = findViewById<TextView>(R.id.contentPreparation)
        val contentTips = findViewById<TextView>(R.id.contentTips)

        // Set click listeners for tabs
        tabIngredients.setOnClickListener {
            showTab(contentIngredients, contentPreparation, contentTips)
            highlightTab(tabIngredients, tabPreparation, tabTips)
        }

        tabPreparation.setOnClickListener {
            showTab(contentPreparation, contentIngredients, contentTips)
            highlightTab(tabPreparation, tabIngredients, tabTips)
        }

        tabTips.setOnClickListener {
            showTab(contentTips, contentIngredients, contentPreparation)
            highlightTab(tabTips, tabIngredients, tabPreparation)
        }

        // Show ingredients tab by default
        showTab(contentIngredients, contentPreparation, contentTips)
        highlightTab(tabIngredients, tabPreparation, tabTips)
    }

    private fun showTab(show: View, hide1: View, hide2: View) {
        show.visibility = View.VISIBLE
        hide1.visibility = View.GONE
        hide2.visibility = View.GONE
    }

    private fun highlightTab(activeTab: TextView, inactiveTab1: TextView, inactiveTab2: TextView) {
        val activeColor = ContextCompat.getColor(this, R.color.brand_green)
        val inactiveColor = ContextCompat.getColor(this, R.color.beige_background)

        activeTab.setTextColor(activeColor)
        inactiveTab1.setTextColor(inactiveColor)
        inactiveTab2.setTextColor(inactiveColor)


        activeTab.setBackgroundResource(R.drawable.tab_background_selected)
        inactiveTab1.setBackgroundResource(R.drawable.tab_background)
        inactiveTab2.setBackgroundResource(R.drawable.tab_background)
    }

    private fun setupButtons() {
        // Back button
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }

        // Favorite button
        val favoriteBtn = findViewById<ImageButton>(R.id.favoriteButton)
        favoriteBtn.setOnClickListener {
            isFavorite = !isFavorite
            updateFavoriteButton(favoriteBtn)

            val message = if (isFavorite) "Added to Favorites" else "Removed from Favorites"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }

        // Set initial favorite button state
        updateFavoriteButton(favoriteBtn)

        // Share button
        findViewById<ImageButton>(R.id.shareButton).setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Check out this delicious Kottu Roti recipe!")
            }
            startActivity(Intent.createChooser(shareIntent, "Share recipe"))
        }
    }

    private fun updateFavoriteButton(button: ImageButton) {
        val starIcon = if (isFavorite) android.R.drawable.btn_star_big_on else android.R.drawable.btn_star_big_off
        button.setImageResource(starIcon)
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

        // Home
        homeLayout.setOnClickListener {
            homeText.setTextColor(activeColor)
            historyText.setTextColor(inactiveColor)
            favoritesText.setTextColor(inactiveColor)
            profileText.setTextColor(inactiveColor)
            startActivity(Intent(this, Welcome::class.java))
        }

        // History
        historyLayout.setOnClickListener {
            homeText.setTextColor(inactiveColor)
            historyText.setTextColor(activeColor)
            favoritesText.setTextColor(inactiveColor)
            profileText.setTextColor(inactiveColor)
            startActivity(Intent(this, History::class.java))
        }

        // Favorites
        favoritesLayout.setOnClickListener {
            homeText.setTextColor(inactiveColor)
            historyText.setTextColor(inactiveColor)
            favoritesText.setTextColor(activeColor)
            profileText.setTextColor(inactiveColor)
            startActivity(Intent(this, Favorites::class.java))
        }

        // Profile
        profileLayout.setOnClickListener {
            homeText.setTextColor(inactiveColor)
            historyText.setTextColor(inactiveColor)
            favoritesText.setTextColor(inactiveColor)
            profileText.setTextColor(activeColor)
            startActivity(Intent(this, Profile::class.java))
        }

        // Set home as active initially
        homeText.setTextColor(activeColor)
    }
}