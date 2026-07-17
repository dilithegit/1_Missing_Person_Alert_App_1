package com.example.missingpersonalert.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import java.util.UUID

@Entity(tableName = "missing_reports")
data class Report(
    @PrimaryKey
    @SerializedName("id")
    val id: String = UUID.randomUUID().toString(),
    
    @SerializedName("missing_name")
    val missingName: String,
    
    @SerializedName("age")
    val age: Int,
    
    @SerializedName("gender")
    val gender: String,
    
    @SerializedName("last_seen_location")
    val lastSeenLocation: String,
    
    @SerializedName("last_seen_date")
    val lastSeenDate: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("clothes_worn")
    val clothesWorn: String,
    
    @SerializedName("photo_url")
    val photoUrl: String?,
    
    @SerializedName("reporter_id")
    val reporterId: String,
    
    @SerializedName("reporter_phone")
    val reporterPhone: String,
    
    @SerializedName("status")
    val status: String = "pending_verification",
    
    @SerializedName("created_at")
    val createdAt: String? = null
)
