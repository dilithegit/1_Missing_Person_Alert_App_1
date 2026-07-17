package com.example.missingpersonalert.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.missingpersonalert.data.model.Report

@Database(entities = [Report::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun reportDao(): ReportDao
}
