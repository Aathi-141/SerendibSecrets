package com.example.serendibsecrets

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val splashDelay = 3000L // 3 seconds
    private lateinit var handler: Handler
    private lateinit var navigateRunnable: Runnable
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialize handler and runnable
        handler = Handler(Looper.getMainLooper())
        sharedPref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE)

        navigateRunnable = Runnable {
            navigateNext()
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Auto-delay navigation after 3 seconds
        handler.postDelayed(navigateRunnable, splashDelay)

        // Navigate immediately if user taps anywhere on splash

        findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.main).setOnClickListener {
            handler.removeCallbacks(navigateRunnable)
            navigateNext()
        }
    }

    private fun navigateNext() {
        val isLoggedIn = sharedPref.getBoolean("isLoggedIn", false)

        val intent = if (isLoggedIn) {
            Intent(this, Welcome::class.java)
        } else {
            Intent(this, Onboarding1::class.java)
        }

        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Remove any pending callbacks to prevent memory leaks
        handler.removeCallbacks(navigateRunnable)
    }
}