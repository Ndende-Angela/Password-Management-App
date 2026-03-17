package com.example.password_management

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class PasswordDetailsActivity : AppCompatActivity() {

    private var isEmailVisible = false
    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_details)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        
        val tvEmail = findViewById<TextView>(R.id.tvDetailEmail)
        val tvPassword = findViewById<TextView>(R.id.tvDetailPassword)
        val ivShowEmail = findViewById<ImageView>(R.id.ivShowEmail)
        val ivShowPassword = findViewById<ImageView>(R.id.ivShowPassword)

        btnBack.setOnClickListener { finish() }

        // Toggle Email visibility
        ivShowEmail.setOnClickListener {
            isEmailVisible = !isEmailVisible
            if (isEmailVisible) {
                tvEmail.text = "user_example@gmail.com" // Actual data would come from Intent extras
                ivShowEmail.setImageResource(android.R.drawable.ic_menu_close_clear_cancel)
            } else {
                tvEmail.text = "••••••••••••••••"
                ivShowEmail.setImageResource(android.R.drawable.ic_menu_view)
            }
        }

        // Toggle Password visibility
        ivShowPassword.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                tvPassword.text = "SecurePass123" // Actual data would come from Intent extras
                ivShowPassword.setImageResource(android.R.drawable.ic_menu_close_clear_cancel)
            } else {
                tvPassword.text = "••••••••"
                ivShowPassword.setImageResource(android.R.drawable.ic_menu_view)
            }
        }
    }
}
