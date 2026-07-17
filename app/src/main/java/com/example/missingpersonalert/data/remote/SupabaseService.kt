package com.example.missingpersonalert.data.remote

import com.example.missingpersonalert.data.model.Report
import com.example.missingpersonalert.data.model.Tip
import com.example.missingpersonalert.data.model.User
import retrofit2.Response
import retrofit2.http.*

interface SupabaseService {

    @GET("/rest/v1/missing_reports")
    suspend fun getReports(
        @Query("select") select: String = "*",
        @Query("status") status: String? = null,
        @Query("reporter_id") reporterId: String? = null,
        @Query("order") order: String = "created_at.desc"
    ): List<Report>

    @POST("/rest/v1/missing_reports")
    suspend fun submitReport(
        @Body report: Report,
        @Header("Prefer") prefer: String = "return=representation"
    ): Response<List<Report>>

    @PATCH("/rest/v1/missing_reports")
    suspend fun updateReportStatus(
        @Query("id") id: String,
        @Body body: Map<String, String>,
        @Header("Prefer") prefer: String = "return=representation"
    ): Response<List<Report>>

    @GET("/rest/v1/app_users")
    suspend fun getUserProfile(
        @Query("id") id: String,
        @Query("select") select: String = "*"
    ): List<User>

    @POST("/rest/v1/app_users")
    suspend fun upsertProfile(
        @Body user: User,
        @Header("Prefer") prefer: String = "return=representation,resolution=merge-duplicates"
    ): Response<List<User>>

    @POST("/rest/v1/community_tips")
    suspend fun submitTip(
        @Body tip: Tip,
        @Header("Prefer") prefer: String = "return=representation"
    ): Response<List<Tip>>
}
