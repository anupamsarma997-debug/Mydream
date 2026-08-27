package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.DiagnosticReport
import com.example.data.model.LanguageStrings
import com.example.ui.theme.*

@Composable
fun DiagnosticReportHud(
    report: DiagnosticReport,
    language: AppLanguage = AppLanguage.ENGLISH,
    isSpeaking: Boolean = false,
    onToggleSpeech: () -> Unit,
    onSaveReport: () -> Unit,
    onResetScan: () -> Unit,
    modifier: Modifier = Modifier
) {
    val completedSteps = remember { mutableStateMapOf<Int, Boolean>() }
    var expandedWarnings by remember { mutableStateOf(true) }

    val totalSteps = report.stepByStepFix.size
    val completedCount = completedSteps.values.count { it }
    val progress = if (totalSteps > 0) completedCount.toFloat() / totalSteps else 0f

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        colors = CardDefaults.cardColors(containerColor = IndustrialDarkSurface),
        border = CardDefaults.outlinedCardBorder().copy(
            brush = androidx.compose.ui.graphics.SolidColor(
                if (report.isHazard) DangerRed else CyberGreen
            )
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Drag handle / Header bar
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(IndustrialCardBorder)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Safety Status Banner
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = if (report.isHazard) DangerRed.copy(alpha = 0.2f) else CyberGreen.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = androidx.compose.ui.graphics.SolidColor(if (report.isHazard) DangerRed else CyberGreen)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (report.isHazard) Icons.Default.Warning else Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = if (report.isHazard) DangerRed else CyberGreen,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = report.safetyStatus.uppercase(),
                            color = if (report.isHazard) DangerRed else CyberGreen,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // TTS Audio button
                    IconButton(
                        onClick = onToggleSpeech,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                color = if (isSpeaking) CyberGreen.copy(alpha = 0.2f) else IndustrialCardBorder,
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = if (isSpeaking) Icons.Default.VolumeUp else Icons.Default.VolumeMute,
                            contentDescription = "Read Guidance Aloud",
                            tint = if (isSpeaking) CyberGreen else IndustrialTextPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Save report button
                    IconButton(
                        onClick = onSaveReport,
                        modifier = Modifier
                            .size(36.dp)
                            .background(IndustrialCardBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Save to History",
                            tint = CyberGreen,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    // Reset / Clear button
                    IconButton(
                        onClick = onResetScan,
                        modifier = Modifier
                            .size(36.dp)
                            .background(IndustrialCardBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Report",
                            tint = IndustrialTextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Identified Component Name & Problem
            Text(
                text = report.identifiedComponent,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = IndustrialTextPrimary
            )

            Text(
                text = report.issueDetected,
                style = MaterialTheme.typography.bodyMedium,
                color = IndustrialTextSecondary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 2.dp)
            )

            // Critical Warning Box (if applicable or present)
            if (report.criticalWarning.isNotBlank()) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    color = DangerRed.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(12.dp),
                    border = CardDefaults.outlinedCardBorder().copy(
                        brush = androidx.compose.ui.graphics.SolidColor(DangerRed.copy(alpha = 0.5f))
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandedWarnings = !expandedWarnings }
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ReportProblem,
                                    contentDescription = null,
                                    tint = DangerRed,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = LanguageStrings.getCriticalWarning(language),
                                    color = DangerRed,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                            Icon(
                                imageVector = if (expandedWarnings) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                contentDescription = null,
                                tint = DangerRed,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        AnimatedVisibility(visible = expandedWarnings) {
                            Text(
                                text = report.criticalWarning,
                                color = IndustrialTextPrimary,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }
            }

            // Tools Required Section
            if (report.requiredTools.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = LanguageStrings.getRequiredTools(language),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = NeonCyan
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    report.requiredTools.take(3).forEach { tool ->
                        AssistChip(
                            onClick = { },
                            label = { Text(tool, fontSize = 11.sp, color = IndustrialTextPrimary) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Build,
                                    contentDescription = null,
                                    tint = NeonCyan,
                                    modifier = Modifier.size(12.dp)
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = IndustrialCardBorder
                            ),
                            border = null,
                            modifier = Modifier.height(28.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Fix Checklist Progress Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = LanguageStrings.getStepByStepFix(language),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = CyberGreen
                )
                Text(
                    text = LanguageStrings.getCompletedStepsText(language, completedCount, totalSteps),
                    fontSize = 11.sp,
                    color = IndustrialTextSecondary,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(CircleShape),
                color = CyberGreen,
                trackColor = IndustrialCardBorder
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Step-by-step list
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 180.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                itemsIndexed(report.stepByStepFix) { index, stepText ->
                    val isChecked = completedSteps[index] ?: false
                    Surface(
                        color = if (isChecked) CyberGreen.copy(alpha = 0.1f) else IndustrialCardBorder,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { completedSteps[index] = !isChecked }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = { completedSteps[index] = it },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = CyberGreen,
                                    uncheckedColor = IndustrialTextSecondary
                                ),
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = stepText,
                                fontSize = 12.sp,
                                color = if (isChecked) IndustrialTextSecondary else IndustrialTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}
