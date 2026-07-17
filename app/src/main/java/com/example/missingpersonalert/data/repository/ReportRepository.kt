package com.example.missingpersonalert.data.repository

import com.example.missingpersonalert.data.local.ReportDao
import com.example.missingpersonalert.data.model.Report
import com.example.missingpersonalert.data.remote.SupabaseService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReportRepository @Inject constructor(
    private val supabaseService: SupabaseService,
    private val reportDao: ReportDao
) {
    fun getLocalReports(): Flow<List<Report>> = reportDao.getAllReports()
    fun getLocalVerifiedReports(): Flow<List<Report>> = reportDao.getVerifiedReports()
    fun getLocalMyReports(userId: String): Flow<List<Report>> = reportDao.getMyReports(userId)

    suspend fun refreshReports() {
        try {
            val reports = supabaseService.getReports()
            reportDao.insertReports(reports)
        } catch (e: Exception) {
            // Handle error (could emit to a flow or just log)
        }
    }

    suspend fun submitReport(report: Report): Result<Report> {
        return try {
            val response = supabaseService.submitReport(report)
            if (response.isSuccessful && !response.body().isNullOrEmpty()) {
                val submitted = response.body()!![0]
                reportDao.insertReports(listOf(submitted))
                Result.success(submitted)
            } else {
                Result.failure(Exception("Submission failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun verifyReport(reportId: String, status: String): Result<Unit> {
        return try {
            val body = mapOf("status" to status)
            val response = supabaseService.updateReportStatus("eq.$reportId", body)
            if (response.isSuccessful) {
                refreshReports() // Sync local DB
                Result.success(Unit)
            } else {
                Result.failure(Exception("Verification failed"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
