package com.example.ui.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.speech.tts.TextToSpeech
import android.util.Base64
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.DiagnosticEntity
import com.example.data.local.DiagnosticRepository
import com.example.data.model.DiagnosticReport
import com.example.data.model.NormalizedBoundingBox
import com.example.data.model.SampleInspectionPreset
import com.example.data.remote.GeminiApiService
import com.example.data.remote.GeminiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream
import java.util.Locale

class MainViewModel(application: Application) : AndroidViewModel(application), TextToSpeech.OnInitListener {

    private val apiService = GeminiApiService()
    private val geminiRepository = GeminiRepository(apiService)

    private val database = AppDatabase.getDatabase(application)
    private val repository = DiagnosticRepository(database.diagnosticDao())

    // Active image bitmap being displayed in AR scanner
    private val _currentBitmap = MutableStateFlow<Bitmap?>(null)
    val currentBitmap: StateFlow<Bitmap?> = _currentBitmap.asStateFlow()

    // Active diagnostic report
    private val _currentReport = MutableStateFlow<DiagnosticReport?>(null)
    val currentReport: StateFlow<DiagnosticReport?> = _currentReport.asStateFlow()

    // Active selected preset (if any)
    private val _selectedPreset = MutableStateFlow<SampleInspectionPreset?>(null)
    val selectedPreset: StateFlow<SampleInspectionPreset?> = _selectedPreset.asStateFlow()

    // Analysis Loading State
    private val _isAnalyzing = MutableStateFlow(false)
    val isAnalyzing: StateFlow<Boolean> = _isAnalyzing.asStateFlow()

    // System Instructions Prompt
    private val _systemInstruction = MutableStateFlow(GeminiApiService.DEFAULT_SYSTEM_INSTRUCTION)
    val systemInstruction: StateFlow<String> = _systemInstruction.asStateFlow()

    // Error Message
    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Toast / Info Message
    private val _infoMessage = MutableStateFlow<String?>(null)
    val infoMessage: StateFlow<String?> = _infoMessage.asStateFlow()

    // TTS Speaking state
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    // Database Logs History
    val historyLogs: StateFlow<List<Pair<DiagnosticEntity, DiagnosticReport>>> = repository.allLogs.let { flow ->
        val state = MutableStateFlow<List<Pair<DiagnosticEntity, DiagnosticReport>>>(emptyList())
        viewModelScope.launch {
            flow.collect { state.value = it }
        }
        state.asStateFlow()
    }

    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(application, this)
        // Select first preset by default for instant emulator testing
        selectPreset(SampleInspectionPreset.SAMPLES[0])
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale.US
        }
    }

    fun selectPreset(preset: SampleInspectionPreset) {
        stopSpeech()
        _selectedPreset.value = preset
        _currentReport.value = preset.mockReport

        // Generate synthetic image for preset canvas if bitmap not present
        val presetBmp = generatePresetBitmap(preset)
        _currentBitmap.value = presetBmp
    }

    fun setCapturedBitmap(bitmap: Bitmap) {
        stopSpeech()
        _selectedPreset.value = null
        _currentBitmap.value = bitmap
        _currentReport.value = null

        // Automatically trigger Gemini analysis on captured image
        analyzeCurrentImage()
    }

    fun analyzeCurrentImage(customPrompt: String = "Analyze this physical task, machine component, or electrical circuit.") {
        val bmp = _currentBitmap.value
        if (bmp == null) {
            _errorMessage.value = "No image available to analyze."
            return
        }

        stopSpeech()
        _isAnalyzing.value = true
        _errorMessage.value = null

        viewModelScope.launch {
            try {
                val base64Jpeg = bitmapToBase64(bmp)
                val report = geminiRepository.analyzeImage(
                    base64Jpeg = base64Jpeg,
                    userPrompt = customPrompt,
                    customSystemInstruction = _systemInstruction.value
                )
                _currentReport.value = report
                _infoMessage.value = "Analysis complete: ${report.safetyStatus}"
            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Failed to analyze image."
                Log.e("MainViewModel", "Analysis error", e)
            } finally {
                _isAnalyzing.value = false
            }
        }
    }

    fun updateSystemInstruction(newInstruction: String) {
        _systemInstruction.value = newInstruction
        _infoMessage.value = "System Instructions updated successfully!"
    }

    fun resetSystemInstruction() {
        _systemInstruction.value = GeminiApiService.DEFAULT_SYSTEM_INSTRUCTION
        _infoMessage.value = "System Instructions reset to default."
    }

    fun toggleSpeech() {
        val report = _currentReport.value ?: return
        if (_isSpeaking.value) {
            stopSpeech()
        } else {
            val textToRead = buildString {
                append("Safety status: ${report.safetyStatus}. ")
                append("Component identified: ${report.identifiedComponent}. ")
                append("Issue: ${report.issueDetected}. ")
                if (report.criticalWarning.isNotBlank()) {
                    append("Warning: ${report.criticalWarning}. ")
                }
                append("Step-by-step fix: ")
                report.stepByStepFix.forEach { step ->
                    append("$step. ")
                }
            }
            tts?.speak(textToRead, TextToSpeech.QUEUE_FLUSH, null, "AR_VOICE")
            _isSpeaking.value = true
        }
    }

    fun stopSpeech() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun saveCurrentReportToHistory() {
        val report = _currentReport.value ?: return
        viewModelScope.launch {
            try {
                repository.saveReport(report)
                _infoMessage.value = "Inspection report saved to History!"
            } catch (e: Exception) {
                _errorMessage.value = "Failed to save report: ${e.message}"
            }
        }
    }

    fun deleteHistoryLog(id: Long) {
        viewModelScope.launch {
            repository.deleteLog(id)
            _infoMessage.value = "Log deleted from history."
        }
    }

    fun clearMessages() {
        _errorMessage.value = null
        _infoMessage.value = null
    }

    fun openSavedReport(report: DiagnosticReport) {
        _currentReport.value = report
        _selectedPreset.value = null
    }

    private fun bitmapToBase64(bitmap: Bitmap): String {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStream)
        val byteArray = outputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.NO_WRAP)
    }

    private fun generatePresetBitmap(preset: SampleInspectionPreset): Bitmap {
        val width = 800
        val height = 800
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Draw dark industrial grid background
        canvas.drawColor(Color.parseColor("#111827"))

        val gridPaint = Paint().apply {
            color = Color.parseColor("#1F2937")
            strokeWidth = 2f
        }
        for (i in 0 until width step 50) {
            canvas.drawLine(i.toFloat(), 0f, i.toFloat(), height.toFloat(), gridPaint)
            canvas.drawLine(0f, i.toFloat(), width.toFloat(), i.toFloat(), gridPaint)
        }

        // Draw synthetic component illustration based on category
        val mainPaint = Paint().apply {
            color = when (preset.category) {
                "Automotive" -> Color.parseColor("#3B82F6")
                "Electrical" -> Color.parseColor("#EAB308")
                else -> Color.parseColor("#10B981")
            }
            style = Paint.Style.STROKE
            strokeWidth = 8f
            isAntiAlias = true
        }

        val box = preset.mockReport.targetCoordinates ?: NormalizedBoundingBox(250f, 250f, 750f, 750f)
        val left = (box.xMin / 1000f) * width
        val top = (box.yMin / 1000f) * height
        val right = (box.xMax / 1000f) * width
        val bottom = (box.yMax / 1000f) * height

        // Draw component outline inside bounding box
        canvas.drawRect(left, top, right, bottom, mainPaint)

        // Draw fault highlight indicator
        val faultPaint = Paint().apply {
            color = if (preset.mockReport.isHazard) Color.parseColor("#EF4444") else Color.parseColor("#10B981")
            style = Paint.Style.FILL
            isAntiAlias = true
        }
        canvas.drawCircle((left + right) / 2f, (top + bottom) / 2f, 30f, faultPaint)

        // Draw Component Title
        val textPaint = Paint().apply {
            color = Color.WHITE
            textSize = 36f
            isFakeBoldText = true
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(preset.title.uppercase(), width / 2f, 100f, textPaint)

        val subTextPaint = Paint().apply {
            color = Color.parseColor("#9CA3AF")
            textSize = 24f
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("CATEGORY: ${preset.category.uppercase()}", width / 2f, 140f, subTextPaint)

        return bitmap
    }

    override fun onCleared() {
        super.onCleared()
        tts?.stop()
        tts?.shutdown()
    }
}
