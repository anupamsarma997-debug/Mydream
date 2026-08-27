package com.example.data.remote

import com.example.data.model.DiagnosticReport
import com.example.data.model.NormalizedBoundingBox
import org.json.JSONArray
import org.json.JSONObject

class GeminiRepository(private val apiService: GeminiApiService) {

    suspend fun analyzeImage(
        base64Jpeg: String,
        userPrompt: String = "Analyze this physical task, machine component, or electrical circuit.",
        customSystemInstruction: String? = null,
        languageName: String? = null
    ): DiagnosticReport {
        val rawResponseText = apiService.analyzeImageWithGemini(
            base64Jpeg = base64Jpeg,
            userPrompt = userPrompt,
            customSystemInstruction = customSystemInstruction,
            languageName = languageName
        )

        return parseJsonToDiagnosticReport(rawResponseText)
    }

    fun parseJsonToDiagnosticReport(rawJsonText: String): DiagnosticReport {
        var cleanJson = rawJsonText.trim()
        if (cleanJson.startsWith("```json")) {
            cleanJson = cleanJson.substringAfter("```json").substringBeforeLast("```").trim()
        } else if (cleanJson.startsWith("```")) {
            cleanJson = cleanJson.substringAfter("```").substringBeforeLast("```").trim()
        }

        try {
            val json = JSONObject(cleanJson)

            val safetyStatus = json.optString("safety_status", "Safe to proceed")
            val component = json.optString("identified_component", "Unknown Component")
            val issue = json.optString("issue_detected", "No visible anomalies detected.")

            var boundingBox: NormalizedBoundingBox? = null
            val arCoordsObj = json.optJSONObject("ar_overlay_coordinates")
            val coordsStr = arCoordsObj?.optString("target_part") ?: json.optString("ar_overlay_coordinates")

            if (!coordsStr.isNull_or_blank()) {
                val numbers = coordsStr
                    .replace("[", "")
                    .replace("]", "")
                    .split(",")
                    .mapNotNull { it.trim().toFloatOrNull() }

                if (numbers.size >= 4) {
                    boundingBox = NormalizedBoundingBox(
                        yMin = numbers[0],
                        xMin = numbers[1],
                        yMax = numbers[2],
                        xMax = numbers[3]
                    )
                }
            }

            val toolsList = mutableListOf<String>()
            val toolsArray = json.optJSONArray("required_tools")
            if (toolsArray != null) {
                for (i in 0 until toolsArray.length()) {
                    toolsList.add(toolsArray.getString(i))
                }
            }

            val stepsList = mutableListOf<String>()
            val stepsArray = json.optJSONArray("step_by_step_fix")
            if (stepsArray != null) {
                for (i in 0 until stepsArray.length()) {
                    stepsList.add(stepsArray.getString(i))
                }
            }

            val criticalWarning = json.optString("critical_warning", "Exercise caution around electrical and mechanical hardware.")

            return DiagnosticReport(
                safetyStatus = safetyStatus,
                identifiedComponent = component,
                issueDetected = issue,
                targetCoordinates = boundingBox,
                requiredTools = toolsList,
                stepByStepFix = stepsList,
                criticalWarning = criticalWarning,
                rawJson = cleanJson
            )
        } catch (e: Exception) {
            // Fallback if model output is slightly off JSON format
            return DiagnosticReport(
                safetyStatus = "HAZARD DETECTED - STOP",
                identifiedComponent = "Diagnostic Target",
                issueDetected = "Analysis completed with raw model response.",
                targetCoordinates = NormalizedBoundingBox(250f, 250f, 750f, 750f),
                requiredTools = listOf("Standard Diagnostic Tools", "Safety Gloves"),
                stepByStepFix = listOf(
                    "Step 1: Inspect hardware visually.",
                    "Step 2: Verify power is disconnected before touching.",
                    "Step 3: Consult equipment manual for full service specs."
                ),
                criticalWarning = "Raw Response: ${rawJsonText.take(200)}...",
                rawJson = rawJsonText
            )
        }
    }

    private fun String?.isNull_or_blank(): Boolean {
        return this == null || this.trim().isEmpty()
    }
}
