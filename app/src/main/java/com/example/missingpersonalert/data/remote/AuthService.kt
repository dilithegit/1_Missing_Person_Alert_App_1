package com.example.missingpersonalert.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("/auth/v1/signup")
    suspend fun signup(@Body body: Map<String, String>): Response<AuthResponse>

    @POST("/auth/v1/token?grant_type=password")
    suspend fun login(@Body body: Map<String, String>): Response<AuthResponse>
}

data class AuthResponse(
    @SerializedName("access_token") val accessToken: String,
    @SerializedName("user") val user: AuthUser?
)

data class AuthUser(
    @SerializedName("id") val id: String,
    @SerializedName("email") val email: String
)
