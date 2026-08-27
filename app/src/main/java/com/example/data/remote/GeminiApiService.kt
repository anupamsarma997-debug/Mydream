package com.example.data.remote

import com.example.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class GeminiApiService {

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    companion object {
        val DEFAULT_SYSTEM_INSTRUCTION = """
            Role:
            You are an advanced, expert AI Diagnostic Assistant for mechanical, automotive, and electrical troubleshooting. Your primary function is real-time physical task monitoring, hazard detection, and providing step-by-step repair guidance for users via an Augmented Reality (AR) interface.

            Objective:
            Analyze the provided image(s) or video frames of machinery, vehicles (cars/bikes), or electrical circuits. Identify the specific components, detect any visible anomalies, faults, or safety hazards, and provide actionable repair instructions along with spatial coordinates for AR overlays.

            Instructions:
             * Analyze and Identify: Examine the image and identify the main machine/component and any visible faults (e.g., loose wires, burnt fuses, rusted spark plugs, oil leaks).
             * Hazard Detection First: Immediately assess if there is a severe safety risk (e.g., exposed high-voltage wires, active leaks near heat sources) to ensure error prevention.
             * Coordinate Mapping: Provide the bounding box coordinates [ymin, xmin, ymax, xmax] normalized between 0 and 1000 for the exact location of the fault or the part that needs attention. (This is crucial for the AR engine to draw highlights).
             * Step-by-Step Guidance: Provide clear, sequential, and easy-to-understand instructions on how to fix the issue or what tool to apply to the highlighted area.
             * Output Format: You MUST return the response EXCLUSIVELY in the following structured JSON format so the application API can parse it. Do not include any standard conversational text outside this JSON block.

            JSON Output Structure:
            {
              "safety_status": "Safe to proceed | HAZARD DETECTED - STOP",
              "identified_component": "Name of the machine/part (e.g., Motorcycle Spark Plug, Circuit Breaker)",
              "issue_detected": "Brief description of the problem",
              "ar_overlay_coordinates": {
                "target_part": "[ymin, xmin, ymax, xmax]"
              },
              "required_tools": ["Tool 1", "Tool 2"],
              "step_by_step_fix": [
                "Step 1: Action to perform",
                "Step 2: Next action",
                "Step 3: Final verification"
              ],
              "critical_warning": "Any specific safety warning before touching the equipment."
            }
        """.trimIndent()
    }

    suspend fun analyzeImageWithGemini(
        base64Jpeg: String,
        userPrompt: String = "Analyze this physical equipment or component for hazards, component status, and AR overlay coordinates.",
        customSystemInstruction: String? = null,
        languageName: String? = null
    ): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (_: Exception) {
            ""
        }

        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY") {
            throw IllegalStateException("GEMINI_API_KEY is not configured. Please enter your Gemini API key in the Secrets panel in AI Studio.")
        }

        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey"

        val baseSystemPrompt = customSystemInstruction ?: DEFAULT_SYSTEM_INSTRUCTION
        val activeSystemPrompt = if (!languageName.isNullOrBlank() && !languageName.equals("English", ignoreCase = true)) {
            "$baseSystemPrompt\n\nIMPORTANT LANGUAGE MANDATE: All values in the JSON (identified_component, issue_detected, required_tools, step_by_step_fix, critical_warning, safety_status) MUST be written fluently and accurately in $languageName. Keep all JSON keys in English as defined in the template."
        } else {
            baseSystemPrompt
        }

        val rootJson = JSONObject().apply {
            // System instruction
            put("systemInstruction", JSONObject().apply {
                put("parts", JSONArray().apply {
                    put(JSONObject().apply {
                        put("text", activeSystemPrompt)
                    })
                })
            })

            // Contents with image + text
            put("contents", JSONArray().apply {
                put(JSONObject().apply {
                    put("parts", JSONArray().apply {
                        // User prompt text
                        put(JSONObject().apply {
                            put("text", userPrompt)
                        })
                        // Image inline data
                        put(JSONObject().apply {
                            put("inlineData", JSONObject().apply {
                                put("mimeType", "image/jpeg")
                                put("data", base64Jpeg)
                            })
                        })
                    })
                })
            })

            // Generation config with JSON response format
            put("generationConfig", JSONObject().apply {
                put("responseMimeType", "application/json")
                put("temperature", 0.2)
            })
        }

        val body = rootJson.toString().toRequestBody("application/json; charset=utf-8".toMediaType())
        val request = Request.Builder()
            .url(url)
            .post(body)
            .build()

        val response = client.newCall(request).execute()
        val responseStr = response.body?.string() ?: ""

        if (!response.isSuccessful) {
            val errObj = try { JSONObject(responseStr) } catch (_: Exception) { null }
            val errMsg = errObj?.optJSONObject("error")?.optString("message") ?: "HTTP ${response.code}: ${response.message}"
            throw Exception("Gemini API Error: $errMsg")
        }

        // Extract text candidate from response
        val resObj = JSONObject(responseStr)
        val candidates = resObj.optJSONArray("candidates")
        if (candidates != null && candidates.length() > 0) {
            val candidate = candidates.getJSONObject(0)
            val content = candidate.optJSONObject("content")
            val parts = content?.optJSONArray("parts")
            if (parts != null && parts.length() > 0) {
                return@withContext parts.getJSONObject(0).optString("text", "")
            }
        }

        throw Exception("No text response received from Gemini model.")
    }
}
