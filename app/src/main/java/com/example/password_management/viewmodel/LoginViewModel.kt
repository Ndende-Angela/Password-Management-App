package com.example.password_management.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.password_management.repository.AuthRepository
import com.google.firebase.auth.AuthResult

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AuthRepository(application)

    private val _loginResult = MutableLiveData<Result<AuthResult?>>()
    val loginResult: LiveData<Result<AuthResult?>> = _loginResult

    private val _failedAttempts = MutableLiveData(0)
    val failedAttempts: LiveData<Int> = _failedAttempts

    fun login(email: String, pass: String) {
        if (email.isEmpty() || pass.isEmpty()) {
            _loginResult.value = Result.failure(Exception("Please enter email and password"))
            return
        }

        repository.login(email, pass)
            .addOnSuccessListener {
                _failedAttempts.value = 0
                _loginResult.value = Result.success(it)
            }
            .addOnFailureListener {
                _failedAttempts.value = (_failedAttempts.value ?: 0) + 1
                _loginResult.value = Result.failure(it)
            }
    }

    fun verifyIdentity(surname: String, petName: String, desert: String): Boolean {
        // If logged in but verification needed (or if we use it for backdoor)
        // Usually recovery is for when you FORGOT password. 
        // But the user workflow says: verification dialog shown after 5 failed attempts.
        
        // Since we don't have the UID yet (login failed), 
        // the "Backdoor" logic might need to match answers globally 
        // or we need a different way to identify the user.
        
        // For the sake of this workflow, we'll assume the verification 
        // checks against the LAST registered account or a specific identifier.
        // In a real app, you'd probably ask for the email first.
        
        val savedAnswers = repository.getSecurityAnswers("global_recovery") // Simplified
        return surname == savedAnswers.first &&
                petName == savedAnswers.second &&
                desert == savedAnswers.third
    }
}
