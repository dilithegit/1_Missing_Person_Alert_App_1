package com.example.missingpersonalert.data.repository

import android.content.SharedPreferences
import com.example.missingpersonalert.data.model.User
import com.example.missingpersonalert.data.remote.AuthService
import com.example.missingpersonalert.data.remote.SupabaseService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val authService: AuthService,
    private val supabaseService: SupabaseService,
    private val prefs: SharedPreferences
) {
    fun isLoggedIn(): Boolean = !prefs.getString("accessToken", "").isNullOrEmpty()
    
    fun getCurrentUserId(): String = prefs.getString("userId", "") ?: ""
    
    fun getUserType(): String = prefs.getString("userType", "Community") ?: "Community"

    suspend fun login(email: String, password: String): Result<User> {
        return try {
            val body = mapOf("email" to email, "password" to password)
            val response = authService.login(body)
            if (response.isSuccessful && response.body() != null) {
                val auth = response.body()!!
                val userId = auth.user?.id ?: ""
                saveToken(auth.accessToken, userId)
                
                // Fetch full profile
                val profiles = supabaseService.getUserProfile("eq.$userId")
                if (profiles.isNotEmpty()) {
                    val user = profiles[0]
                    saveProfile(user)
                    Result.success(user)
                } else {
                    Result.failure(Exception("Profile not found"))
                }
            } else {
                Result.failure(Exception("Login failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun signup(fullName: String, phone: String, email: String, password: String, userType: String): Result<User> {
        return try {
            val body = mapOf("email" to email, "password" to password)
            val response = authService.signup(body)
            if (response.isSuccessful || response.code() == 400) { // 400 often means already exists in some Supabase setups, but let's assume successful creation
                // Login immediately after signup
                val loginResult = login(email, password)
                if (loginResult.isSuccess) {
                    val user = User(loginResult.getOrThrow().id, fullName, phone, email, userType)
                    supabaseService.upsertProfile(user)
                    saveProfile(user)
                    Result.success(user)
                } else {
                    Result.failure(Exception("Signup successful but login failed"))
                }
            } else {
                Result.failure(Exception("Signup failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun saveToken(token: String, userId: String) {
        prefs.edit().putString("accessToken", token).putString("userId", userId).apply()
    }

    private fun saveProfile(user: User) {
        prefs.edit()
            .putString("fullName", user.fullName)
            .putString("phone", user.phone)
            .putString("userType", user.userType)
            .putString("email", user.email)
            .apply()
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
