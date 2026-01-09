package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class History : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        setupBackButton()
        setupDeleteButtons()
        setupNavigation()
    }

    private fun setupBackButton() {
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    private fun setupDeleteButtons() {
        val items = listOf(
            Pair(R.id.deletePolRoti, R.id.itemPolRoti),
            Pair(R.id.deleteKesari, R.id.itemKesari),
            Pair(R.id.deleteCashew, R.id.itemCashew),
            Pair(R.id.deleteMango, R.id.itemMango),
            Pair(R.id.deleteWatalappan, R.id.itemWatalappan)
        )

        for ((deleteId, itemId) in items) {
            val deleteBtn = findViewById<ImageButton>(deleteId)
            val itemLayout = findViewById<LinearLayout>(itemId)
            deleteBtn.setOnClickListener { itemLayout.visibility = View.GONE }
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

        // Highlight history tab as active
        historyText.setTextColor(activeColor)

        // Set click listeners
        homeLayout.setOnClickListener {
            startActivity(Intent(this, Welcome::class.java))
        }

        historyLayout.setOnClickListener {

        }

        favoritesLayout.setOnClickListener {
            startActivity(Intent(this, Favorites::class.java))
        }

        profileLayout.setOnClickListener {
            startActivity(Intent(this, Profile::class.java))
        }
    }
}