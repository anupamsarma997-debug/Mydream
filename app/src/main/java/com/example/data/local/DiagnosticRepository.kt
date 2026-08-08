package com.example.data.local

import com.example.data.model.DiagnosticReport
import com.example.data.model.NormalizedBoundingBox
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray

class DiagnosticRepository(private val dao: DiagnosticDao) {

    val allLogs: Flow<List<Pair<DiagnosticEntity, DiagnosticReport>>> = dao.getAllLogs().map { entities ->
        entities.map { entity ->
            entity to parseReportFromEntity(entity)
        }
    }

    suspend fun saveReport(report: DiagnosticReport, imagePath: String? = null): Long {
        val toolsJson = JSONArray(report.requiredTools).toString()
        val stepsJson = JSONArray(report.stepByStepFix).toString()
        val coordsJson = report.targetCoordinates?.let {
            "[${it.yMin.toInt()}, ${it.xMin.toInt()}, ${it.yMax.toInt()}, ${it.xMax.toInt()}]"
        } ?: "[]"

        val entity = DiagnosticEntity(
            safetyStatus = report.safetyStatus,
            identifiedComponent = report.identifiedComponent,
            issueDetected = report.issueDetected,
            targetCoordinatesJson = coordsJson,
            requiredToolsJson = toolsJson,
            stepByStepFixJson = stepsJson,
            criticalWarning = report.criticalWarning,
            imagePath = imagePath
        )
        return dao.insertLog(entity)
    }

    suspend fun deleteLog(id: Long) {
        dao.deleteLogById(id)
    }

    suspend fun deleteAll() {
        dao.deleteAllLogs()
    }

    private fun parseReportFromEntity(entity: DiagnosticEntity): DiagnosticReport {
        val toolsList = mutableListOf<String>()
        try {
            val toolsArr = JSONArray(entity.requiredToolsJson)
            for (i in 0 until toolsArr.length()) {
                toolsList.add(toolsArr.getString(i))
            }
        } catch (_: Exception) {}

        val stepsList = mutableListOf<String>()
        try {
            val stepsArr = JSONArray(entity.stepByStepFixJson)
            for (i in 0 until stepsArr.length()) {
                stepsList.add(stepsArr.getString(i))
            }
        } catch (_: Exception) {}

        var coords: NormalizedBoundingBox? = null
        try {
            val coordsClean = entity.targetCoordinatesJson
                .replace("[", "")
                .replace("]", "")
                .trim()
            if (coordsClean.isNotEmpty()) {
                val parts = coordsClean.split(",").map { it.trim().toFloat() }
                if (parts.size >= 4) {
                    coords = NormalizedBoundingBox(parts[0], parts[1], parts[2], parts[3])
                }
            }
        } catch (_: Exception) {}

        return DiagnosticReport(
            safetyStatus = entity.safetyStatus,
            identifiedComponent = entity.identifiedComponent,
            issueDetected = entity.issueDetected,
            targetCoordinates = coords,
            requiredTools = toolsList,
            stepByStepFix = stepsList,
            criticalWarning = entity.criticalWarning,
            rawJson = ""
        )
    }
}
