package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.DiagnosticEntity
import com.example.data.model.AppLanguage
import com.example.data.model.DiagnosticReport
import com.example.data.model.LanguageStrings
import com.example.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    logs: List<Pair<DiagnosticEntity, DiagnosticReport>>,
    language: AppLanguage = AppLanguage.ENGLISH,
    onSelectReport: (DiagnosticReport) -> Unit,
    onDeleteLog: (Long) -> Unit,
    onNavigateBack: () -> Unit
) {
    val dateFormat = SimpleDateFormat("MMM dd, yyyy - HH:mm", language.locale)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(LanguageStrings.getHistoryTitle(language), fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = IndustrialDarkSurface
                )
            )
        },
        containerColor = IndustrialDarkBackground
    ) { innerPadding ->
        if (logs.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Default.Assignment,
                        contentDescription = null,
                        tint = IndustrialTextSecondary,
                        modifier = Modifier.size(48.dp)
                    )
                    Text(
                        text = LanguageStrings.getNoHistoryFound(language),
                        color = IndustrialTextSecondary,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(logs, key = { it.first.id }) { (entity, report) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = IndustrialDarkSurface),
                        border = CardDefaults.outlinedCardBorder().copy(
                            brush = androidx.compose.ui.graphics.SolidColor(
                                if (report.isHazard) DangerRed else CyberGreen
                            )
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectReport(report) }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = if (report.isHazard) DangerRed.copy(alpha = 0.2f) else CyberGreen.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = report.safetyStatus.uppercase(),
                                        color = if (report.isHazard) DangerRed else CyberGreen,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = dateFormat.format(Date(entity.timestamp)),
                                        fontSize = 10.sp,
                                        color = IndustrialTextSecondary
                                    )
                                    IconButton(
                                        onClick = { onDeleteLog(entity.id) },
                                        modifier = Modifier.size(32.dp)
                                    ) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = IndustrialTextSecondary,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = report.identifiedComponent,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = IndustrialTextPrimary
                            )

                            Text(
                                text = report.issueDetected,
                                fontSize = 12.sp,
                                color = IndustrialTextSecondary,
                                modifier = Modifier.padding(top = 2.dp)
                            )

                            if (report.requiredTools.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = LanguageStrings.getToolsPrefix(language) + report.requiredTools.joinToString(", "),
                                    fontSize = 11.sp,
                                    color = NeonCyan
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
