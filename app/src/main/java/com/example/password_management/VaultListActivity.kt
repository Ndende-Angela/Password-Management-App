package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class VaultListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vault_list)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        // Setup Category Clicks
        setupCategoryClick(R.id.catEBanking, "E-banking")
        setupCategoryClick(R.id.catSocialMedia, "Social Media")
        setupCategoryClick(R.id.catWebAccounts, "Web Accounts")
        setupCategoryClick(R.id.catCreditCard, "Credit Card")
        setupCategoryClick(R.id.catEmailAccounts, "E-mail Accounts")
        setupCategoryClick(R.id.catOthers, "Others")

        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAddPassword)
        val btnSettings = findViewById<ImageView>(R.id.btnSettings)
        
        btnSettings?.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageView>(R.id.btnGenerator)?.setOnClickListener {
            val intent = Intent(this, GeneratorActivity::class.java)
            startActivity(intent)
        }

        fabAdd?.setOnClickListener {
            val intent = Intent(this, AddPasswordActivity::class.java)
            startActivity(intent)
        }

        // Setup listeners for list items
        findViewById<TextView>(R.id.btnDetails)?.setOnClickListener {
            val intent = Intent(this, PasswordDetailsActivity::class.java)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.btnEdit)?.setOnClickListener {
            // In a real app, you would pass account data via Intent
            val intent = Intent(this, AddPasswordActivity::class.java)
            intent.putExtra("isEditMode", true)
            intent.putExtra("siteName", "Facebook")
            intent.putExtra("password", "••••••••")
            intent.putExtra("category", "Social Media")
            startActivity(intent)
        }

        findViewById<TextView>(R.id.btnDelete)?.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun setupCategoryClick(viewId: Int, categoryName: String) {
        findViewById<View>(viewId)?.setOnClickListener {
            val intent = Intent(this, CategoryActivity::class.java)
            intent.putExtra("category_name", categoryName)
            startActivity(intent)
        }
    }

    private fun showDeleteConfirmationDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Delete Account")
        builder.setMessage("Are you sure you want to delete this account? This action cannot be undone.")
        
        builder.setPositiveButton("DELETE") { dialog, _ ->
            Toast.makeText(this, "Account deleted successfully", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }
        
        builder.setNegativeButton("CANCEL") { dialog, _ ->
            dialog.dismiss()
        }

        val alertDialog = builder.create()
        alertDialog.show()

        alertDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_light))
        alertDialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(ContextCompat.getColor(this, android.R.color.white))
    }
}
