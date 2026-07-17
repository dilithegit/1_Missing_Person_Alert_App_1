package com.example.missingpersonalert.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.missingpersonalert.data.model.Report
import kotlinx.coroutines.flow.Flow

@Dao
interface ReportDao {
    @Query("SELECT * FROM missing_reports ORDER BY created_at DESC")
    fun getAllReports(): Flow<List<Report>>

    @Query("SELECT * FROM missing_reports WHERE reporter_id = :reporterId ORDER BY created_at DESC")
    fun getMyReports(reporterId: String): Flow<List<Report>>

    @Query("SELECT * FROM missing_reports WHERE status = 'verified' ORDER BY created_at DESC")
    fun getVerifiedReports(): Flow<List<Report>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReports(reports: List<Report>)

    @Query("DELETE FROM missing_reports")
    suspend fun clearAll()
}
