package com.example.password_management.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.password_management.repository.AuthRepository
import com.google.firebase.auth.FirebaseUser

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuthRepository = AuthRepository(application)
    private val _user = MutableLiveData<FirebaseUser?>()
    val user: LiveData<FirebaseUser?> = _user

    init {
        _user.value = repository.getCurrentUser()
    }

    fun isUserLoggedIn(): Boolean {
        return _user.value != null
    }

    fun logout() {
        repository.logout()
        _user.value = null
    }
}
