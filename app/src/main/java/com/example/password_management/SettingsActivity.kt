package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import com.google.android.material.switchmaterial.SwitchMaterial

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        val tvEmail = findViewById<TextView>(R.id.tvSettingsEmail)
        
        // Appearance Section
        val switchDarkMode = findViewById<SwitchMaterial>(R.id.switchDarkMode)

        // Security Enhancement Switches
        val switchBiometric = findViewById<SwitchMaterial>(R.id.switchBiometric)
        val switchAutoLock = findViewById<SwitchMaterial>(R.id.switchAutoLock)
        val switchClearClipboard = findViewById<SwitchMaterial>(R.id.switchClearClipboard)

        // Notification Switches
        val switchCreated = findViewById<SwitchMaterial>(R.id.switchNotifyCreated)
        val switchModified = findViewById<SwitchMaterial>(R.id.switchNotifyModified)
        val switchDeleted = findViewById<SwitchMaterial>(R.id.switchNotifyDeleted)

        val prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE)
        tvEmail.text = prefs.getString("email", "No account found")

        // Dark Mode Initialization
        val isDarkMode = prefs.getBoolean("isDarkMode", true)
        switchDarkMode?.isChecked = isDarkMode
        switchDarkMode?.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("isDarkMode", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        // Initialize Switch States from Prefs
        switchBiometric?.isChecked = prefs.getBoolean("biometric", false)
        switchAutoLock?.isChecked = prefs.getBoolean("autoLock", true)
        switchClearClipboard?.isChecked = prefs.getBoolean("clearClipboard", true)
        
        switchCreated?.isChecked = prefs.getBoolean("notifyCreated", true)
        switchModified?.isChecked = prefs.getBoolean("notifyModified", true)
        switchDeleted?.isChecked = prefs.getBoolean("notifyDeleted", true)

        // Switch Listeners
        switchBiometric?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("biometric", isChecked).apply() }
        switchAutoLock?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("autoLock", isChecked).apply() }
        switchClearClipboard?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("clearClipboard", isChecked).apply() }
        
        switchCreated?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("notifyCreated", isChecked).apply() }
        switchModified?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("notifyModified", isChecked).apply() }
        switchDeleted?.setOnCheckedChangeListener { _, isChecked -> prefs.edit().putBoolean("notifyDeleted", isChecked).apply() }

        btnBack.setOnClickListener { finish() }

        btnLogout.setOnClickListener {
            val intent = Intent(this, WelcomeActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
            finish()
        }

        findViewById<TextView>(R.id.btnCreateMaster).setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.btnSwitchMaster).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        findViewById<TextView>(R.id.btnDeleteMaster).setOnClickListener {
            Toast.makeText(this, "Delete Master Account feature coming soon!", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnAddEmail).setOnClickListener {
            Toast.makeText(this, "Add Email feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }
}
