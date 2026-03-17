package com.example.password_management

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.password_management.model.PasswordEntry
import com.example.password_management.repository.AuthRepository
import java.util.UUID

class AddPasswordActivity : AppCompatActivity() {
    private lateinit var repository: AuthRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_password)

        repository = AuthRepository(this)
        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnSave = findViewById<Button>(R.id.btnSavePassword)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val ivArrow = findViewById<ImageView>(R.id.ivCategoryArrow)
        
        val header = findViewById<LinearLayout>(R.id.header)
        val tvTitle = header.getChildAt(1) as TextView

        val etSite = findViewById<EditText>(R.id.etNewSite)
        val etPass = findViewById<EditText>(R.id.etNewPass)
        val etConfirm = findViewById<EditText>(R.id.etConfirmPass)
        val atvCategory = findViewById<AutoCompleteTextView>(R.id.atvCategory)

        // Predefined categories
        val categories = arrayOf("E-banking", "Social Media", "Web Accounts", "Credit Card", "E-mail", "Others")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, categories)
        atvCategory.setAdapter(adapter)

        ivArrow.setOnClickListener { atvCategory.showDropDown() }
        atvCategory.setOnClickListener { atvCategory.showDropDown() }

        // Check if we are in Edit Mode
        val isEditMode = intent.getBooleanExtra("isEditMode", false)
        val existingId = intent.getStringExtra("entryId")
        
        if (isEditMode) {
            tvTitle.text = "Edit Password"
            etSite.setText(intent.getStringExtra("siteName"))
            etPass.setText(intent.getStringExtra("password"))
            etConfirm.setText(intent.getStringExtra("password"))
            atvCategory.setText(intent.getStringExtra("category"))
            atvCategory.isEnabled = false 
            ivArrow.visibility = android.view.View.GONE
        }

        btnBack.setOnClickListener { finish() }

        btnSave.setOnClickListener {
            val siteName = etSite.text.toString().trim()
            val passwordValue = etPass.text.toString().trim()
            val confirmValue = etConfirm.text.toString().trim()
            val category = atvCategory.text.toString().trim()

            if (siteName.isEmpty() || passwordValue.isEmpty() || confirmValue.isEmpty() || category.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (passwordValue != confirmValue) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save logic
            if (isEditMode && existingId != null) {
                repository.deletePasswordEntry(existingId)
            }
            
            val newEntry = PasswordEntry(
                id = existingId ?: UUID.randomUUID().toString(),
                siteName = siteName,
                password = passwordValue,
                category = category
            )
            
            repository.savePasswordEntry(newEntry)

            val message = if (isEditMode) "$siteName updated!" else "$siteName saved to DeepLock!"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
