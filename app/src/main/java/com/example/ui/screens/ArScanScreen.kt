package com.example.ui.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SampleInspectionPreset
import com.example.ui.components.ArCanvasOverlay
import com.example.ui.components.CameraPreview
import com.example.ui.components.DiagnosticReportHud
import com.example.ui.theme.*
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ArScanScreen(
    currentBitmap: Bitmap?,
    currentReport: com.example.data.model.DiagnosticReport?,
    selectedPreset: SampleInspectionPreset?,
    isAnalyzing: Boolean,
    isSpeaking: Boolean,
    onPresetSelected: (SampleInspectionPreset) -> Unit,
    onPhotoCaptured: (Bitmap) -> Unit,
    onAnalyzeImage: () -> Unit,
    onToggleSpeech: () -> Unit,
    onSaveReport: () -> Unit,
    onResetScan: () -> Unit,
    onNavigateToPromptEditor: () -> Unit,
    onNavigateToHistory: () -> Unit
) {
    val context = LocalContext.current
    val cameraPermissionState = rememberPermissionState(android.Manifest.permission.CAMERA)

    var isLiveCameraMode by remember { mutableStateOf(false) }

    // Gallery picker launcher
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            try {
                val inputStream = context.contentResolver.openInputStream(it)
                val bitmap = BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                bitmap?.let { bmp ->
                    isLiveCameraMode = false
                    onPhotoCaptured(bmp)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = CyberGreen.copy(alpha = 0.15f),
                            shape = CircleShape,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.CenterFocusWeak,
                                    contentDescription = null,
                                    tint = CyberGreen,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Column {
                            Text(
                                text = "AR TASK MONITOR",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = IndustrialTextPrimary
                            )
                            Text(
                                text = "Gemini Vision Physical Diagnostics",
                                fontSize = 10.sp,
                                color = CyberGreen
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToPromptEditor) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "System Instructions",
                            tint = IndustrialTextSecondary
                        )
                    }
                    IconButton(onClick = onNavigateToHistory) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Inspection Logs",
                            tint = NeonCyan
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = IndustrialDarkBackground.copy(alpha = 0.9f)
                )
            )
        },
        containerColor = IndustrialDarkBackground
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Main AR Viewport (Photo image or Live Camera Preview)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
            ) {
                if (isLiveCameraMode && cameraPermissionState.status.isGranted) {
                    CameraPreview(
                        onImageCaptured = { bmp ->
                            isLiveCameraMode = false
                            onPhotoCaptured(bmp)
                        },
                        onError = { }
                    )
                } else if (currentBitmap != null) {
                    Image(
                        bitmap = currentBitmap.asImageBitmap(),
                        contentDescription = "Target Hardware View",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Select a Sample Preset or Open Camera to begin scan.",
                            color = IndustrialTextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }

                // AR Overlay Canvas
                ArCanvasOverlay(
                    modifier = Modifier.fillMaxSize(),
                    targetCoordinates = currentReport?.targetCoordinates,
                    identifiedComponent = currentReport?.identifiedComponent ?: "Hardware",
                    isHazard = currentReport?.isHazard ?: false,
                    isScanning = isAnalyzing
                )

                // Top Mode Toggle Bar
                Row(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 12.dp)
                        .background(
                            color = IndustrialDarkSurface.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .border(1.dp, IndustrialCardBorder, RoundedCornerShape(24.dp))
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = !isLiveCameraMode,
                        onClick = { isLiveCameraMode = false },
                        label = { Text("Preset / Upload", fontSize = 11.sp) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.PhotoLibrary,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyberGreen,
                            selectedLabelColor = Color.Black
                        )
                    )

                    FilterChip(
                        selected = isLiveCameraMode,
                        onClick = {
                            if (!cameraPermissionState.status.isGranted) {
                                cameraPermissionState.launchPermissionRequest()
                            }
                            isLiveCameraMode = true
                        },
                        label = { Text("Live Camera", fontSize = 11.sp) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Videocam,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp)
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CyberGreen,
                            selectedLabelColor = Color.Black
                        )
                    )
                }

                // Loading Spinner Indicator when analyzing
                if (isAnalyzing) {
                    Surface(
                        color = IndustrialDarkBackground.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            CircularProgressIndicator(
                                color = CyberGreen,
                                strokeWidth = 3.dp,
                                modifier = Modifier.size(24.dp)
                            )
                            Text(
                                text = "Analyzing physical task & hazards...",
                                color = IndustrialTextPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Bottom Controls & HUD Section
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
            ) {
                // Preset Selection Carousel (if not analyzing and no active report sheet expanded)
                if (currentReport == null && !isAnalyzing && !isLiveCameraMode) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(IndustrialDarkSurface.copy(alpha = 0.9f))
                            .padding(vertical = 12.dp)
                    ) {
                        Text(
                            text = "SELECT INSPECTION PRESET TARGET",
                            style = MaterialTheme.typography.labelSmall,
                            color = IndustrialTextSecondary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                        )

                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(SampleInspectionPreset.SAMPLES) { preset ->
                                val isSelected = selectedPreset?.id == preset.id
                                Surface(
                                    onClick = { onPresetSelected(preset) },
                                    color = if (isSelected) CyberGreen.copy(alpha = 0.2f) else IndustrialCardBorder,
                                    shape = RoundedCornerShape(12.dp),
                                    border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, CyberGreen) else null,
                                    modifier = Modifier.width(180.dp)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = preset.category.uppercase(),
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = NeonCyan
                                            )
                                            if (preset.mockReport.isHazard) {
                                                Icon(
                                                    Icons.Default.Warning,
                                                    contentDescription = null,
                                                    tint = DangerRed,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                        }
                                        Text(
                                            text = preset.title,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = IndustrialTextPrimary,
                                            maxLines = 1
                                        )
                                        Text(
                                            text = preset.description,
                                            fontSize = 10.sp,
                                            color = IndustrialTextSecondary,
                                            maxLines = 1,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }
                                }
                            }
                        }

                        // Bottom Action Row (Gallery Upload & Analyze Button)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = { galleryLauncher.launch("image/*") },
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = IndustrialTextPrimary),
                                border = androidx.compose.foundation.BorderStroke(1.dp, IndustrialCardBorder),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    Icons.Default.UploadFile,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Upload Photo", fontSize = 12.sp)
                            }

                            Button(
                                onClick = onAnalyzeImage,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CyberGreen,
                                    contentColor = Color.Black
                                ),
                                modifier = Modifier.weight(1.2f)
                            ) {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("ANALYZE TARGET", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }

                // Diagnostic Report HUD Overlay Sheet
                if (currentReport != null) {
                    DiagnosticReportHud(
                        report = currentReport,
                        isSpeaking = isSpeaking,
                        onToggleSpeech = onToggleSpeech,
                        onSaveReport = onSaveReport,
                        onResetScan = onResetScan
                    )
                }
            }
        }
    }
}
