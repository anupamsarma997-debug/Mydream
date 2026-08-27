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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.DiagnosticReport
import com.example.data.model.LanguageStrings
import com.example.data.model.SampleInspectionPreset
import com.example.ui.components.ArCanvasOverlay
import com.example.ui.components.CameraPreview
import com.example.ui.components.DiagnosticReportHud
import com.example.ui.components.LanguageSelectorDialog
import com.example.ui.theme.*
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ArScanScreen(
    currentBitmap: Bitmap?,
    currentReport: DiagnosticReport?,
    selectedPreset: SampleInspectionPreset?,
    availablePresets: List<SampleInspectionPreset>,
    isAnalyzing: Boolean,
    isSpeaking: Boolean,
    currentLanguage: AppLanguage = AppLanguage.ENGLISH,
    onLanguageChanged: (AppLanguage) -> Unit = {},
    onPresetSelected: (SampleInspectionPreset) -> Unit,
    onAddCustomAppliance: (title: String, category: String, description: String, issue: String, isHazard: Boolean) -> Unit,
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
    var showAddApplianceDialog by remember { mutableStateOf(false) }
    var showLanguageDialog by remember { mutableStateOf(false) }
    var selectedCategoryFilter by remember { mutableStateOf("ALL") }

    // Filter presets based on selected tab
    val filteredPresets = remember(availablePresets, selectedCategoryFilter) {
        when (selectedCategoryFilter) {
            "APPLIANCES" -> availablePresets.filter { it.category == "Appliance" }
            "ELECTRONICS" -> availablePresets.filter { it.category == "Electronic" }
            "OTHER" -> availablePresets.filter { it.category != "Appliance" && it.category != "Electronic" }
            else -> availablePresets
        }
    }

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
                                text = LanguageStrings.getAppTitle(currentLanguage),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = IndustrialTextPrimary,
                                maxLines = 1
                            )
                            Text(
                                text = LanguageStrings.getAppSubtitle(currentLanguage),
                                fontSize = 10.sp,
                                color = CyberGreen,
                                maxLines = 1
                            )
                        }
                    }
                },
                actions = {
                    // Language Switcher Chip Button
                    Surface(
                        onClick = { showLanguageDialog = true },
                        color = CyberGreen.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, CyberGreen),
                        modifier = Modifier.padding(end = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(currentLanguage.flagEmoji, fontSize = 13.sp)
                            Text(
                                text = currentLanguage.code.uppercase(),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = CyberGreen
                            )
                        }
                    }

                    IconButton(onClick = { showAddApplianceDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.AddCircle,
                            contentDescription = "Add Appliance",
                            tint = CyberGreen
                        )
                    }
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
                    containerColor = IndustrialDarkBackground.copy(alpha = 0.95f)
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
                            text = "Select an Appliance or Open Camera to begin scan.",
                            color = IndustrialTextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }

                // AR Overlay Canvas
                ArCanvasOverlay(
                    modifier = Modifier.fillMaxSize(),
                    targetCoordinates = currentReport?.targetCoordinates,
                    identifiedComponent = currentReport?.identifiedComponent ?: (selectedPreset?.title ?: "Hardware"),
                    isHazard = currentReport?.isHazard ?: false,
                    isScanning = isAnalyzing,
                    language = currentLanguage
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
                        label = { Text(LanguageStrings.getPresetsChip(currentLanguage), fontSize = 11.sp) },
                        leadingIcon = {
                            Icon(
                                Icons.Default.DevicesOther,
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
                        label = { Text(LanguageStrings.getLiveCameraChip(currentLanguage), fontSize = 11.sp) },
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
                                text = LanguageStrings.getAnalyzingMessage(currentLanguage),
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
                // Preset & Quick Appliance Section (if not analyzing and no active report sheet expanded)
                if (currentReport == null && !isAnalyzing && !isLiveCameraMode) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(IndustrialDarkSurface.copy(alpha = 0.95f))
                            .padding(vertical = 10.dp)
                    ) {
                        // Section Header with Add Button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = LanguageStrings.getSessionTitle(currentLanguage),
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberGreen,
                                fontWeight = FontWeight.Bold
                            )

                            TextButton(
                                onClick = { showAddApplianceDialog = true },
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                modifier = Modifier.height(28.dp)
                            ) {
                                Icon(
                                    Icons.Default.Add,
                                    contentDescription = null,
                                    tint = CyberGreen,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(LanguageStrings.getAddDevice(currentLanguage), fontSize = 11.sp, color = CyberGreen, fontWeight = FontWeight.Bold)
                            }
                        }

                        // Category Filter Chips
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                "ALL" to "${LanguageStrings.getFilterAll(currentLanguage)} (${availablePresets.size})",
                                "APPLIANCES" to LanguageStrings.getFilterAppliances(currentLanguage),
                                "ELECTRONICS" to LanguageStrings.getFilterElectronics(currentLanguage),
                                "OTHER" to LanguageStrings.getFilterOther(currentLanguage)
                            ).forEach { (key, label) ->
                                val isSelected = selectedCategoryFilter == key
                                SuggestionChip(
                                    onClick = { selectedCategoryFilter = key },
                                    label = { Text(label, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                                    colors = SuggestionChipDefaults.suggestionChipColors(
                                        containerColor = if (isSelected) CyberGreen.copy(alpha = 0.25f) else IndustrialCardBorder,
                                        labelColor = if (isSelected) CyberGreen else IndustrialTextSecondary
                                    ),
                                    border = if (isSelected) androidx.compose.foundation.BorderStroke(1.dp, CyberGreen) else null,
                                    modifier = Modifier.height(26.dp)
                                )
                            }
                        }

                        // Horizontal Appliance Cards Carousel
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            // Quick Add Action Card
                            item {
                                Surface(
                                    onClick = { showAddApplianceDialog = true },
                                    color = IndustrialCardBorder.copy(alpha = 0.6f),
                                    shape = RoundedCornerShape(12.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, CyberGreen.copy(alpha = 0.5f)),
                                    modifier = Modifier
                                        .width(130.dp)
                                        .height(115.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            Icons.Default.AddCircleOutline,
                                            contentDescription = "Add",
                                            tint = CyberGreen,
                                            modifier = Modifier.size(28.dp)
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = LanguageStrings.getAddDevice(currentLanguage),
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = IndustrialTextPrimary
                                        )
                                        Text(
                                            text = "AC • गीजर • TV",
                                            fontSize = 9.sp,
                                            color = IndustrialTextSecondary
                                        )
                                    }
                                }
                            }

                            // Preset Items (AC, Geyser, Wi-Fi, TV, Kettle, etc.)
                            items(filteredPresets, key = { it.id }) { preset ->
                                val isSelected = selectedPreset?.id == preset.id
                                val categoryIcon = getCategoryIcon(preset.id, preset.category)

                                Surface(
                                    onClick = { onPresetSelected(preset) },
                                    color = if (isSelected) CyberGreen.copy(alpha = 0.2f) else IndustrialCardBorder,
                                    shape = RoundedCornerShape(12.dp),
                                    border = if (isSelected) androidx.compose.foundation.BorderStroke(1.5.dp, CyberGreen) else null,
                                    modifier = Modifier.width(185.dp)
                                ) {
                                    Column(modifier = Modifier.padding(10.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(
                                                    imageVector = categoryIcon,
                                                    contentDescription = null,
                                                    tint = NeonCyan,
                                                    modifier = Modifier.size(13.dp)
                                                )
                                                Text(
                                                    text = preset.category.uppercase(),
                                                    fontSize = 9.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = NeonCyan
                                                )
                                            }

                                            if (preset.mockReport.isHazard) {
                                                Icon(
                                                    Icons.Default.Warning,
                                                    contentDescription = null,
                                                    tint = DangerRed,
                                                    modifier = Modifier.size(12.dp)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(4.dp))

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

                                        Spacer(modifier = Modifier.height(8.dp))

                                        // Explicit "+ ADD / INSPECT" button
                                        Button(
                                            onClick = { onPresetSelected(preset) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (isSelected) CyberGreen else IndustrialDarkSurface,
                                                contentColor = if (isSelected) Color.Black else CyberGreen
                                            ),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(26.dp)
                                        ) {
                                            Icon(
                                                if (isSelected) Icons.Default.Check else Icons.Default.Add,
                                                contentDescription = null,
                                                modifier = Modifier.size(12.dp)
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                if (isSelected) LanguageStrings.getActiveBadge(currentLanguage) else LanguageStrings.getAddInspect(currentLanguage),
                                                fontSize = 9.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Bottom Action Row (Gallery Upload & Analyze Button)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, top = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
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
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(LanguageStrings.getUploadPhoto(currentLanguage), fontSize = 12.sp)
                            }

                            Button(
                                onClick = onAnalyzeImage,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = CyberGreen,
                                    contentColor = Color.Black
                                ),
                                modifier = Modifier.weight(1.3f)
                            ) {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(LanguageStrings.getDiagnoseButton(currentLanguage), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }
                    }
                }

                // Diagnostic Report HUD Overlay Sheet
                if (currentReport != null) {
                    DiagnosticReportHud(
                        report = currentReport,
                        language = currentLanguage,
                        isSpeaking = isSpeaking,
                        onToggleSpeech = onToggleSpeech,
                        onSaveReport = onSaveReport,
                        onResetScan = onResetScan
                    )
                }
            }
        }
    }

    // Language Selector Dialog
    if (showLanguageDialog) {
        LanguageSelectorDialog(
            currentLanguage = currentLanguage,
            onLanguageSelected = { newLang ->
                onLanguageChanged(newLang)
                showLanguageDialog = false
            },
            onDismiss = { showLanguageDialog = false }
        )
    }

    // Add Appliance / Device Dialog
    if (showAddApplianceDialog) {
        AddApplianceDialog(
            language = currentLanguage,
            onDismiss = { showAddApplianceDialog = false },
            onAdd = { title, category, description, issue, isHazard ->
                onAddCustomAppliance(title, category, description, issue, isHazard)
                showAddApplianceDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddApplianceDialog(
    language: AppLanguage = AppLanguage.ENGLISH,
    onDismiss: () -> Unit,
    onAdd: (title: String, category: String, description: String, issue: String, isHazard: Boolean) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Appliance") }
    var description by remember { mutableStateOf("") }
    var issue by remember { mutableStateOf("") }
    var isHazard by remember { mutableStateOf(true) }

    val quickOptions = listOf(
        "AC (Air Conditioner)" to "Appliance",
        "Geyser (Water Heater)" to "Appliance",
        "Wi-Fi Router" to "Electronic",
        "Smart T.V." to "Electronic",
        "Electronic Kettle" to "Appliance",
        "Microwave Oven" to "Appliance",
        "Induction Cooktop" to "Appliance",
        "Inverter / UPS" to "Electrical"
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.AddCircle, contentDescription = null, tint = CyberGreen)
                Text(
                    text = LanguageStrings.getAddApplianceDialogTitle(language),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = IndustrialTextPrimary
                )
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = LanguageStrings.getQuickSelectTitle(language),
                    fontSize = 12.sp,
                    color = IndustrialTextSecondary
                )

                // Quick selector chips
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(quickOptions) { (name, cat) ->
                        SuggestionChip(
                            onClick = {
                                title = name
                                category = cat
                                description = "Inspection for $name"
                                issue = "Fault or maintenance required on $name"
                            },
                            label = { Text(name, fontSize = 10.sp) },
                            colors = SuggestionChipDefaults.suggestionChipColors(
                                containerColor = IndustrialCardBorder,
                                labelColor = IndustrialTextPrimary
                            )
                        )
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(LanguageStrings.getApplianceNameLabel(language)) },
                    placeholder = { Text("e.g. Split AC, Geyser, Wi-Fi, TV, Kettle") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CyberGreen,
                        unfocusedBorderColor = IndustrialCardBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Category selector
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Appliance", "Electronic", "Electrical", "Automotive").forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat, fontSize = 11.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = CyberGreen,
                                selectedLabelColor = Color.Black
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(LanguageStrings.getModelLabel(language)) },
                    placeholder = { Text("e.g. 1.5 Ton Inverter AC / 25L Storage Geyser") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CyberGreen,
                        unfocusedBorderColor = IndustrialCardBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = issue,
                    onValueChange = { issue = it },
                    label = { Text(LanguageStrings.getObservedIssueLabel(language)) },
                    placeholder = { Text("e.g. Water dripping, heating element scale, no wifi signal") },
                    maxLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CyberGreen,
                        unfocusedBorderColor = IndustrialCardBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                // Hazard Toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(IndustrialCardBorder.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            Icons.Default.Warning,
                            contentDescription = null,
                            tint = if (isHazard) DangerRed else IndustrialTextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(LanguageStrings.getHazardToggleLabel(language), fontSize = 12.sp, color = IndustrialTextPrimary)
                    }
                    Switch(
                        checked = isHazard,
                        onCheckedChange = { isHazard = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = DangerRed,
                            checkedTrackColor = DangerRed.copy(alpha = 0.3f)
                        )
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        onAdd(title, category, description, issue, isHazard)
                    }
                },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CyberGreen,
                    contentColor = Color.Black
                )
            ) {
                Text(LanguageStrings.getAddInspect(language), fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(LanguageStrings.getCancelButton(language), color = IndustrialTextSecondary)
            }
        },
        containerColor = IndustrialDarkSurface
    )
}

fun getCategoryIcon(id: String, category: String): ImageVector {
    return when {
        id.contains("ac") || id.contains("air") -> Icons.Default.AcUnit
        id.contains("geyser") || id.contains("water") -> Icons.Default.WaterDrop
        id.contains("wifi") || id.contains("router") -> Icons.Default.Wifi
        id.contains("tv") || id.contains("screen") -> Icons.Default.Tv
        id.contains("kettle") || id.contains("catal") -> Icons.Default.Coffee
        category == "Appliance" -> Icons.Default.Kitchen
        category == "Electronic" -> Icons.Default.Devices
        category == "Automotive" -> Icons.Default.DirectionsCar
        else -> Icons.Default.ElectricalServices
    }
}
