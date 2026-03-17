package com.example.password_management.repository

import android.content.Context
import com.example.password_management.model.PasswordEntry
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AuthRepository(private val context: Context) {
    private val firebaseAuth = FirebaseAuth.getInstance()
    private val prefs = context.getSharedPreferences("SecurityAnswers", Context.MODE_PRIVATE)
    private val vaultPrefs = context.getSharedPreferences("VaultData", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun getCurrentUser(): FirebaseUser? = firebaseAuth.currentUser

    fun login(email: String, pass: String): Task<AuthResult> {
        return firebaseAuth.signInWithEmailAndPassword(email, pass)
    }

    fun register(email: String, pass: String): Task<AuthResult> {
        return firebaseAuth.createUserWithEmailAndPassword(email, pass)
    }

    fun saveSecurityAnswers(userId: String, surname: String, petName: String, desert: String) {
        val editor = prefs.edit()
        editor.putString("${userId}_surname", surname)
        editor.putString("${userId}_petName", petName)
        editor.putString("${userId}_desert", desert)
        editor.apply()
    }

    fun getSecurityAnswers(userId: String): Triple<String, String, String> {
        val surname = prefs.getString("${userId}_surname", "") ?: ""
        val petName = prefs.getString("${userId}_petName", "") ?: ""
        val desert = prefs.getString("${userId}_desert", "") ?: ""
        return Triple(surname, petName, desert)
    }

    fun savePasswordEntry(entry: PasswordEntry) {
        val userId = getCurrentUser()?.uid ?: "global"
        val entries = getPasswordEntries(userId).toMutableList()
        entries.add(entry)
        
        val json = gson.toJson(entries)
        vaultPrefs.edit().putString("${userId}_vault", json).apply()
    }

    fun getPasswordEntries(userId: String): List<PasswordEntry> {
        val json = vaultPrefs.getString("${userId}_vault", null) ?: return emptyList()
        val type = object : TypeToken<List<PasswordEntry>>() {}.type
        return gson.fromJson(json, type)
    }

    fun getEntriesByCategory(userId: String, category: String): List<PasswordEntry> {
        return getPasswordEntries(userId).filter { it.category == category }
    }

    fun deletePasswordEntry(entryId: String) {
        val userId = getCurrentUser()?.uid ?: "global"
        val entries = getPasswordEntries(userId).toMutableList()
        entries.removeAll { it.id == entryId }
        
        val json = gson.toJson(entries)
        vaultPrefs.edit().putString("${userId}_vault", json).apply()
    }

    fun logout() {
        firebaseAuth.signOut()
    }
}
