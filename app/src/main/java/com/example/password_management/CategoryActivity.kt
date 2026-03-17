package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.password_management.model.PasswordEntry
import com.example.password_management.repository.AuthRepository

class CategoryActivity : AppCompatActivity() {
    private lateinit var repository: AuthRepository
    private lateinit var accountsList: LinearLayout
    private lateinit var emptyState: LinearLayout
    private var currentCategory: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category)

        repository = AuthRepository(this)
        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvTitle = findViewById<TextView>(R.id.tvCategoryTitle)
        val etSearch = findViewById<EditText>(R.id.etSearchCategory)
        emptyState = findViewById(R.id.emptyState)
        accountsList = findViewById(R.id.accountsList)

        currentCategory = intent.getStringExtra("category_name") ?: "Category"
        tvTitle.text = currentCategory

        btnBack.setOnClickListener { finish() }

        loadAccounts()
    }

    private fun loadAccounts() {
        accountsList.removeAllViews()
        val userId = repository.getCurrentUser()?.uid ?: "global"
        val entries = repository.getEntriesByCategory(userId, currentCategory)

        if (entries.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            accountsList.visibility = View.GONE
        } else {
            emptyState.visibility = View.GONE
            accountsList.visibility = View.VISIBLE
            
            for (entry in entries) {
                addAccountCard(entry)
            }
        }
    }

    private fun addAccountCard(entry: PasswordEntry) {
        val cardView = LayoutInflater.from(this).inflate(R.layout.item_password_card, accountsList, false)
        
        cardView.findViewById<TextView>(R.id.tvCardSiteName).text = entry.siteName
        
        cardView.findViewById<TextView>(R.id.btnDetails).setOnClickListener {
            val intent = Intent(this, PasswordDetailsActivity::class.java)
            intent.putExtra("entryId", entry.id)
            startActivity(intent)
        }

        cardView.findViewById<TextView>(R.id.btnEdit).setOnClickListener {
            val intent = Intent(this, AddPasswordActivity::class.java)
            intent.putExtra("isEditMode", true)
            intent.putExtra("entryId", entry.id)
            intent.putExtra("siteName", entry.siteName)
            intent.putExtra("password", entry.password)
            intent.putExtra("category", entry.category)
            startActivity(intent)
        }

        cardView.findViewById<TextView>(R.id.btnDelete).setOnClickListener {
            showDeleteConfirmationDialog(entry)
        }

        accountsList.addView(cardView)
    }

    private fun showDeleteConfirmationDialog(entry: PasswordEntry) {
        AlertDialog.Builder(this)
            .setTitle("Delete Account")
            .setMessage("Are you sure you want to delete ${entry.siteName}?")
            .setPositiveButton("DELETE") { _, _ ->
                repository.deletePasswordEntry(entry.id)
                loadAccounts()
            }
            .setNegativeButton("CANCEL", null)
            .show()
    }

    override fun onResume() {
        super.onRestoreInstanceState(null) // Not needed, but just in case
        loadAccounts()
        super.onResume()
    }
}
