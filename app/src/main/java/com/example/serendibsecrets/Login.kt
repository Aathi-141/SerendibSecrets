package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        handleBackPress()
        setupPasswordToggle()
        setupClickListeners()
    }

    private fun handleBackPress() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                navigateTo(CreateAccount::class.java)
            }
        })
    }

    private fun setupPasswordToggle() {
        val togglePassword = findViewById<TextView>(R.id.togglePassword)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        togglePassword.setOnClickListener {
            togglePasswordVisibility(etPassword, togglePassword)
        }
    }

    private fun togglePasswordVisibility(editText: EditText, toggleView: TextView) {
        val cursorPosition = editText.selectionStart
        val isPasswordVisible = editText.transformationMethod is PasswordTransformationMethod

        if (isPasswordVisible) {
            editText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            toggleView.text = "🔓" // Open lock emoji when visible
        } else {
            editText.transformationMethod = PasswordTransformationMethod.getInstance()
            toggleView.text = "👁️" // Eye emoji when hidden
        }

        editText.setSelection(cursorPosition)
    }

    private fun setupClickListeners() {
        // Back button -> go to CreateAccount
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            navigateTo(CreateAccount::class.java)
        }

        // Login button -> go to Welcome page
        findViewById<Button>(R.id.btnLogin).setOnClickListener {
            navigateTo(Welcome::class.java)
        }


        findViewById<TextView>(R.id.txtForgotPassword).setOnClickListener {

        }

        // Sign up prompt -> go to SignUp
        findViewById<TextView>(R.id.txtSignUpPrompt).setOnClickListener {
            navigateTo(SignUp::class.java)
        }
    }

    private fun navigateTo(destination: Class<*>) {
        startActivity(Intent(this, destination))
        finish() // prevents user from returning to this screen with back button
    }
}