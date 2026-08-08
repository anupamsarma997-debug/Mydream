package com.example.data.model

import androidx.compose.ui.graphics.Color

data class NormalizedBoundingBox(
    val yMin: Float, // 0 to 1000
    val xMin: Float, // 0 to 1000
    val yMax: Float, // 0 to 1000
    val xMax: Float  // 0 to 1000
) {
    fun isValid(): Boolean {
        return (yMax > yMin) && (xMax > xMin) && yMax <= 1000f && xMax <= 1000f
    }
}

data class DiagnosticReport(
    val safetyStatus: String, // "Safe to proceed" or "HAZARD DETECTED - STOP"
    val identifiedComponent: String,
    val issueDetected: String,
    val targetCoordinates: NormalizedBoundingBox?,
    val requiredTools: List<String>,
    val stepByStepFix: List<String>,
    val criticalWarning: String,
    val rawJson: String = ""
) {
    val isHazard: Boolean
        get() = safetyStatus.contains("HAZARD", ignoreCase = true) || safetyStatus.contains("STOP", ignoreCase = true)

    val statusColor: Color
        get() = if (isHazard) Color(0xFFFF1744) else Color(0xFF00E676)
}
