package com.example.password_management

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.password_management.viewmodel.LoginViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        window.statusBarColor = ContextCompat.getColor(this, R.color.login_purple_bg)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val etUser = findViewById<EditText>(R.id.etUsername)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val tvRegister = findViewById<TextView>(R.id.tvCreateAccount)

        viewModel.loginResult.observe(this) { result ->
            result.onSuccess {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, VaultListActivity::class.java))
                finish()
            }
            result.onFailure {
                Toast.makeText(this, "Login Failed: ${it.message}", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.failedAttempts.observe(this) { attempts ->
            if (attempts >= 5) {
                Toast.makeText(this, "Too many failed attempts. Identity verification required.", Toast.LENGTH_LONG).show()
                showRecoveryDialog()
            }
        }

        btnLogin.setOnClickListener {
            val email = etUser.text.toString().trim()
            val password = etPass.text.toString().trim()
            viewModel.login(email, password)
        }

        tvRegister?.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun showRecoveryDialog() {
        val builder = AlertDialog.Builder(this)
        val inflater = layoutInflater
        val dialogView = inflater.inflate(R.layout.dialog_recovery, null)
        builder.setView(dialogView)

        val etSurname = dialogView.findViewById<EditText>(R.id.etRecoverSurname)
        val etPetName = dialogView.findViewById<EditText>(R.id.etRecoverPetName)
        val etRecoverDesert = dialogView.findViewById<EditText>(R.id.etRecoverDesert)
        val btnVerify = dialogView.findViewById<Button>(R.id.btnVerifyRecovery)

        val alertDialog = builder.create()
        alertDialog.show()

        btnVerify.setOnClickListener {
            val surname = etSurname.text.toString().trim()
            val pet = etPetName.text.toString().trim()
            val desert = etRecoverDesert.text.toString().trim()

            if (viewModel.verifyIdentity(surname, pet, desert)) {
                alertDialog.dismiss()
                Toast.makeText(this, "Identity Verified! Access Granted.", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, VaultListActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Incorrect answers. Please try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
