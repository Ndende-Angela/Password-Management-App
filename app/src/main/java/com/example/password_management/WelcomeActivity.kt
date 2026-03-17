package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.password_management.repository.AuthRepository

class WelcomeActivity : AppCompatActivity() {
    private lateinit var authRepository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        authRepository = AuthRepository(this)

        // Step 1: Logic - Check if user is already logged in
        val currentUser = authRepository.getCurrentUser()
        
        val btnStart = findViewById<Button>(R.id.btnGetStarted)
        btnStart.setOnClickListener {
            if (currentUser != null) {
                // If logged in: Navigate directly to Vault
                startActivity(Intent(this, VaultListActivity::class.java))
            } else {
                // If not logged in: Navigate to Login (MainActivity)
                startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }
    }
}
