package com.example.password_management

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import kotlin.random.Random

class GeneratorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_generator)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val spAccount = findViewById<Spinner>(R.id.spGeneratorAccount)
        val tvGeneratedPass = findViewById<TextView>(R.id.tvGeneratedPass)
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val btnCopy = findViewById<ImageView>(R.id.btnCopyPass)

        // Dummy data for spinner
        val accounts = arrayOf("Select Account...", "Facebook", "Gmail", "Instagram", "E-banking", "LinkedIn")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, accounts)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spAccount.adapter = adapter

        btnBack.setOnClickListener { finish() }

        btnGenerate.setOnClickListener {
            if (spAccount.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select an account first", Toast.LENGTH_SHORT).show()
            } else {
                val newPassword = generatePassword(16)
                tvGeneratedPass.text = newPassword
                Toast.makeText(this, "New password generated for ${spAccount.selectedItem}", Toast.LENGTH_SHORT).show()
            }
        }

        btnCopy.setOnClickListener {
            val password = tvGeneratedPass.text.toString()
            if (password != "••••••••") {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Generated Password", password)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(this, "Password copied to clipboard", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generatePassword(length: Int): String {
        val chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%^&*()_+"
        return (1..length)
            .map { chars[Random.nextInt(chars.length)] }
            .joinToString("")
    }
}
