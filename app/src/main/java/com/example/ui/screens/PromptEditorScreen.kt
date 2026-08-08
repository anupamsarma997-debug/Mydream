package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PromptEditorScreen(
    currentInstruction: String,
    onSaveInstruction: (String) -> Unit,
    onResetInstruction: () -> Unit,
    onNavigateBack: () -> Unit
) {
    var textState by remember(currentInstruction) { mutableStateOf(currentInstruction) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SYSTEM INSTRUCTIONS", fontWeight = FontWeight.Bold, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { onResetInstruction() }) {
                        Text("Reset", color = ElectricAmber)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = IndustrialDarkSurface
                )
            )
        },
        containerColor = IndustrialDarkBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = CyberGreen.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp),
                border = CardDefaults.outlinedCardBorder().copy(
                    brush = androidx.compose.ui.graphics.SolidColor(CyberGreen)
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        Icons.Default.Tune,
                        contentDescription = null,
                        tint = CyberGreen,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = "This System Instruction configures Gemini 3.5 Flash for physical task monitoring, hazard detection, and structured JSON output.",
                        fontSize = 12.sp,
                        color = IndustrialTextPrimary
                    )
                }
            }

            Text(
                text = "SYSTEM PROMPT CONFIGURATION",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = NeonCyan
            )

            OutlinedTextField(
                value = textState,
                onValueChange = { textState = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(380.dp),
                textStyle = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    color = IndustrialTextPrimary
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CyberGreen,
                    unfocusedBorderColor = IndustrialCardBorder,
                    focusedContainerColor = IndustrialDarkSurface,
                    unfocusedContainerColor = IndustrialDarkSurface
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Button(
                onClick = { onSaveInstruction(textState) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = CyberGreen,
                    contentColor = Color.Black
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Save, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("SAVE SYSTEM INSTRUCTIONS", fontWeight = FontWeight.Bold)
            }
        }
    }
}
