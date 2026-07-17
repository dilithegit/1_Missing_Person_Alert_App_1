package com.example.missingpersonalert.data.model

import com.google.gson.annotations.SerializedName
import java.util.UUID

data class Tip(
    @SerializedName("id")
    val id: String = UUID.randomUUID().toString(),
    
    @SerializedName("report_id")
    val reportId: String,
    
    @SerializedName("location")
    val location: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("submitted_by")
    val submittedBy: String,
    
    @SerializedName("created_at")
    val createdAt: String? = null
)
