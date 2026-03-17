package com.example.password_management.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.password_management.repository.AuthRepository
import com.google.firebase.auth.AuthResult

class RegisterViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application)

    private val _registerResult = MutableLiveData<Result<AuthResult?>>()
    val registerResult: LiveData<Result<AuthResult?>> = _registerResult

    fun register(
        email: String,
        pass: String,
        confirmPass: String,
        surname: String,
        petName: String,
        desert: String
    ) {
        val trimmedEmail = email.trim()

        if (trimmedEmail.isEmpty() || pass.isEmpty() || confirmPass.isEmpty() ||
            surname.isEmpty() || petName.isEmpty() || desert.isEmpty()
        ) {
            _registerResult.value = Result.failure(Exception("All fields are required"))
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
            _registerResult.value = Result.failure(Exception("Please enter a valid email address (e.g. name@domain.com)"))
            return
        }

        if (pass.length < 6) {
            _registerResult.value = Result.failure(Exception("Password must be at least 6 characters"))
            return
        }

        if (pass != confirmPass) {
            _registerResult.value = Result.failure(Exception("Passwords do not match"))
            return
        }

        repository.register(trimmedEmail, pass)
            .addOnSuccessListener { authResult ->
                val userId = authResult.user?.uid ?: "unknown"
                repository.saveSecurityAnswers(userId, surname, petName, desert)
                _registerResult.value = Result.success(authResult)
            }
            .addOnFailureListener {
                _registerResult.value = Result.failure(it)
            }
    }
}
