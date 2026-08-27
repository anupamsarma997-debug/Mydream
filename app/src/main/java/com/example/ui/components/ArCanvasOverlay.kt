package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.NormalizedBoundingBox
import com.example.ui.theme.CyberGreen
import com.example.ui.theme.DangerRed
import com.example.ui.theme.ElectricAmber
import com.example.ui.theme.NeonCyan

@Composable
fun ArCanvasOverlay(
    modifier: Modifier = Modifier,
    targetCoordinates: NormalizedBoundingBox?,
    identifiedComponent: String,
    isHazard: Boolean,
    isScanning: Boolean = false,
    language: com.example.data.model.AppLanguage = com.example.data.model.AppLanguage.ENGLISH
) {
    // Pulse animation for hazard / target highlight
    val infiniteTransition = rememberInfiniteTransition(label = "ArPulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.95f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "AlphaPulse"
    )

    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ScanLine"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val widthPx = constraints.maxWidth.toFloat()
        val heightPx = constraints.maxHeight.toFloat()

        val activeColor = if (isHazard) DangerRed else CyberGreen
        val glowColor = if (isHazard) DangerRed.copy(alpha = pulseAlpha) else CyberGreen.copy(alpha = pulseAlpha)

        val density = LocalDensity.current

        Canvas(modifier = Modifier.fillMaxSize()) {
            if (isScanning) {
                // Draw scanning laser effect across full canvas
                val currentLaserY = heightPx * scanLineY
                drawLine(
                    color = NeonCyan,
                    start = Offset(0f, currentLaserY),
                    end = Offset(widthPx, currentLaserY),
                    strokeWidth = 3.dp.toPx()
                )
                drawRect(
                    color = NeonCyan.copy(alpha = 0.15f),
                    topLeft = Offset(0f, (currentLaserY - 40.dp.toPx()).coerceAtLeast(0f)),
                    size = Size(widthPx, 40.dp.toPx())
                )
            }

            if (targetCoordinates != null && targetCoordinates.isValid()) {
                // Map normalized 0..1000 coordinates to actual Canvas pixels
                val left = (targetCoordinates.xMin / 1000f) * widthPx
                val top = (targetCoordinates.yMin / 1000f) * heightPx
                val right = (targetCoordinates.xMax / 1000f) * widthPx
                val bottom = (targetCoordinates.yMax / 1000f) * heightPx

                val boxWidth = right - left
                val boxHeight = bottom - top
                val cornerLength = (boxWidth.coerceAtMost(boxHeight) * 0.25f).coerceIn(16.dp.toPx(), 48.dp.toPx())

                // 1. Semi-transparent background tint inside target area
                drawRect(
                    color = activeColor.copy(alpha = 0.12f),
                    topLeft = Offset(left, top),
                    size = Size(boxWidth, boxHeight)
                )

                // 2. Dashed bounding box outline
                drawRoundRect(
                    color = activeColor.copy(alpha = 0.6f),
                    topLeft = Offset(left, top),
                    size = Size(boxWidth, boxHeight),
                    cornerRadius = CornerRadius(8.dp.toPx()),
                    style = Stroke(
                        width = 2.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 12f), 0f)
                    )
                )

                // 3. Thick L-shaped AR corner reticles
                val strokeWidthPx = 4.dp.toPx()

                // Top-Left corner
                drawPath(
                    path = Path().apply {
                        moveTo(left, top + cornerLength)
                        lineTo(left, top)
                        lineTo(left + cornerLength, top)
                    },
                    color = glowColor,
                    style = Stroke(width = strokeWidthPx)
                )

                // Top-Right corner
                drawPath(
                    path = Path().apply {
                        moveTo(right - cornerLength, top)
                        lineTo(right, top)
                        lineTo(right, top + cornerLength)
                    },
                    color = glowColor,
                    style = Stroke(width = strokeWidthPx)
                )

                // Bottom-Right corner
                drawPath(
                    path = Path().apply {
                        moveTo(right, bottom - cornerLength)
                        lineTo(right, bottom)
                        lineTo(right - cornerLength, bottom)
                    },
                    color = glowColor,
                    style = Stroke(width = strokeWidthPx)
                )

                // Bottom-Left corner
                drawPath(
                    path = Path().apply {
                        moveTo(left + cornerLength, bottom)
                        lineTo(left, bottom)
                        lineTo(left, bottom - cornerLength)
                    },
                    color = glowColor,
                    style = Stroke(width = strokeWidthPx)
                )

                // 4. Center Crosshair
                val centerX = left + boxWidth / 2f
                val centerY = top + boxHeight / 2f
                val crosshairSize = 12.dp.toPx()

                drawLine(
                    color = activeColor,
                    start = Offset(centerX - crosshairSize, centerY),
                    end = Offset(centerX + crosshairSize, centerY),
                    strokeWidth = 2.dp.toPx()
                )
                drawLine(
                    color = activeColor,
                    start = Offset(centerX, centerY - crosshairSize),
                    end = Offset(centerX, centerY + crosshairSize),
                    strokeWidth = 2.dp.toPx()
                )
                drawCircle(
                    color = activeColor,
                    radius = 4.dp.toPx(),
                    center = Offset(centerX, centerY)
                )

                // 5. Draw AR Target Badge Label above box
                val textPaint = android.graphics.Paint().apply {
                    color = android.graphics.Color.WHITE
                    textSize = with(density) { 12.sp.toPx() }
                    isAntiAlias = true
                    isFakeBoldText = true
                }

                val labelText = com.example.data.model.LanguageStrings.getTargetBadgeLabel(language, identifiedComponent)
                val textBounds = android.graphics.Rect()
                textPaint.getTextBounds(labelText, 0, labelText.length, textBounds)

                val paddingPx = 8.dp.toPx()
                val bgHeight = textBounds.height() + paddingPx * 2
                val bgWidth = textBounds.width() + paddingPx * 2
                val bgTop = (top - bgHeight - 6.dp.toPx()).coerceAtLeast(0f)

                // Label background pill
                drawRoundRect(
                    color = if (isHazard) DangerRed else Color(0xFF1E293B),
                    topLeft = Offset(left, bgTop),
                    size = Size(bgWidth, bgHeight),
                    cornerRadius = CornerRadius(6.dp.toPx())
                )

                // Draw text string
                drawContext.canvas.nativeCanvas.drawText(
                    labelText,
                    left + paddingPx,
                    bgTop + bgHeight - paddingPx * 1.1f,
                    textPaint
                )
            }
        }
    }
}
