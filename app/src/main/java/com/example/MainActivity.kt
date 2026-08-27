package com.example

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.ArScanScreen
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.PromptEditorScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                val snackbarHostState = remember { SnackbarHostState() }

                val currentBitmap by viewModel.currentBitmap.collectAsStateWithLifecycle()
                val currentReport by viewModel.currentReport.collectAsStateWithLifecycle()
                val selectedPreset by viewModel.selectedPreset.collectAsStateWithLifecycle()
                val availablePresets by viewModel.availablePresets.collectAsStateWithLifecycle()
                val isAnalyzing by viewModel.isAnalyzing.collectAsStateWithLifecycle()
                val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
                val currentLanguage by viewModel.currentLanguage.collectAsStateWithLifecycle()
                val systemInstruction by viewModel.systemInstruction.collectAsStateWithLifecycle()
                val historyLogs by viewModel.historyLogs.collectAsStateWithLifecycle()

                val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()
                val infoMessage by viewModel.infoMessage.collectAsStateWithLifecycle()

                LaunchedEffect(errorMessage) {
                    errorMessage?.let {
                        snackbarHostState.showSnackbar(it)
                        viewModel.clearMessages()
                    }
                }

                LaunchedEffect(infoMessage) {
                    infoMessage?.let {
                        snackbarHostState.showSnackbar(it)
                        viewModel.clearMessages()
                    }
                }

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "ar_scan",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("ar_scan") {
                            ArScanScreen(
                                currentBitmap = currentBitmap,
                                currentReport = currentReport,
                                selectedPreset = selectedPreset,
                                availablePresets = availablePresets,
                                isAnalyzing = isAnalyzing,
                                isSpeaking = isSpeaking,
                                currentLanguage = currentLanguage,
                                onLanguageChanged = { viewModel.setLanguage(it) },
                                onPresetSelected = { viewModel.selectPreset(it) },
                                onAddCustomAppliance = { title, cat, desc, issue, isHazard ->
                                    viewModel.addCustomAppliance(title, cat, desc, issue, isHazard)
                                },
                                onPhotoCaptured = { viewModel.setCapturedBitmap(it) },
                                onAnalyzeImage = { viewModel.analyzeCurrentImage() },
                                onToggleSpeech = { viewModel.toggleSpeech() },
                                onSaveReport = { viewModel.saveCurrentReportToHistory() },
                                onResetScan = { viewModel.selectPreset(selectedPreset ?: availablePresets.firstOrNull() ?: com.example.data.model.SampleInspectionPreset.SAMPLES[0]) },
                                onNavigateToPromptEditor = { navController.navigate("prompt_editor") },
                                onNavigateToHistory = { navController.navigate("history") }
                            )
                        }

                        composable("history") {
                            HistoryScreen(
                                logs = historyLogs,
                                language = currentLanguage,
                                onSelectReport = { report ->
                                    viewModel.openSavedReport(report)
                                    navController.popBackStack()
                                },
                                onDeleteLog = { id -> viewModel.deleteHistoryLog(id) },
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }

                        composable("prompt_editor") {
                            PromptEditorScreen(
                                currentInstruction = systemInstruction,
                                language = currentLanguage,
                                onSaveInstruction = { newPrompt ->
                                    viewModel.updateSystemInstruction(newPrompt)
                                    navController.popBackStack()
                                },
                                onResetInstruction = {
                                    viewModel.resetSystemInstruction()
                                },
                                onNavigateBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
