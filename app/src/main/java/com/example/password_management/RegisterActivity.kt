package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.password_management.viewmodel.RegisterViewModel

class RegisterActivity : AppCompatActivity() {
    
    private val viewModel: RegisterViewModel by viewModels()
    private var isPassVisible = false
    private var isConfirmPassVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val etEmail = findViewById<EditText>(R.id.etRegEmail)
        val etPassword = findViewById<EditText>(R.id.etRegPassword)
        val etConfirm = findViewById<EditText>(R.id.etRegConfirmPassword)
        val etSurname = findViewById<EditText>(R.id.etFavSurname)
        val etPetName = findViewById<EditText>(R.id.etPetName)
        val etDesert = findViewById<EditText>(R.id.etFavDesert)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvBackToLogin = findViewById<TextView>(R.id.tvBackToLogin)
        
        val ivShowPass = findViewById<ImageView>(R.id.ivShowRegPass)
        val ivShowConfirmPass = findViewById<ImageView>(R.id.ivShowRegConfirmPass)

        viewModel.registerResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
                
                // LEAD DIRECTLY TO VAULT: Clear activity stack so user is "logged in"
                val intent = Intent(this, VaultListActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
            result.onFailure {
                Toast.makeText(this, "Registration Failed: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

        ivShowPass?.setOnClickListener {
            isPassVisible = !isPassVisible
            etPassword.inputType = if (isPassVisible) 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD 
            else 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            etPassword.setSelection(etPassword.text.length)
        }

        ivShowConfirmPass?.setOnClickListener {
            isConfirmPassVisible = !isConfirmPassVisible
            etConfirm.inputType = if (isConfirmPassVisible) 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD 
            else 
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            etConfirm.setSelection(etConfirm.text.length)
        }

        btnRegister.setOnClickListener {
            viewModel.register(
                etEmail.text.toString().trim(),
                etPassword.text.toString().trim(),
                etConfirm.text.toString().trim(),
                etSurname.text.toString().trim(),
                etPetName.text.toString().trim(),
                etDesert.text.toString().trim()
            )
        }

        tvBackToLogin.setOnClickListener {
            finish()
        }
    }
}
