package com.example.serendibsecrets

import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SignUp : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        setupPasswordToggle()
        setupClickListeners()
    }

    private fun setupPasswordToggle() {
        val togglePassword = findViewById<TextView>(R.id.togglePassword)
        val toggleConfirmPassword = findViewById<TextView>(R.id.toggleConfirmPassword)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        togglePassword.setOnClickListener {
            togglePasswordVisibility(etPassword, togglePassword)
        }

        toggleConfirmPassword.setOnClickListener {
            togglePasswordVisibility(etConfirmPassword, toggleConfirmPassword)
        }
    }

    private fun togglePasswordVisibility(editText: EditText, toggleView: TextView) {
        val cursorPosition = editText.selectionStart
        val isPasswordVisible = editText.transformationMethod is PasswordTransformationMethod

        if (isPasswordVisible) {
            editText.transformationMethod = HideReturnsTransformationMethod.getInstance()
            toggleView.text = "🔓"
        } else {
            editText.transformationMethod = PasswordTransformationMethod.getInstance()
            toggleView.text = "👁"
        }

        editText.setSelection(cursorPosition)
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            navigateTo(CreateAccount::class.java)
        }

        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            navigateTo(Welcome::class.java)
        }
    }

    private fun navigateTo(destination: Class<*>) {
        startActivity(Intent(this, destination))
        finish()
    }
}