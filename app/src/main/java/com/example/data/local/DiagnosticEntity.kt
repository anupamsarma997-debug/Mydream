package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diagnostic_logs")
data class DiagnosticEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val safetyStatus: String,
    val identifiedComponent: String,
    val issueDetected: String,
    val targetCoordinatesJson: String, // [ymin, xmin, ymax, xmax]
    val requiredToolsJson: String,     // JSON Array string
    val stepByStepFixJson: String,     // JSON Array string
    val criticalWarning: String,
    val imagePath: String? = null,
    val isCompleted: Boolean = false
)
