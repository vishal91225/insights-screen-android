package com.example.insightsscreen.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.theme.*

@Composable
fun StabilitySummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text(
                "Based on your recent logs and symptom patterns.",
                fontSize = 13.sp, color = TextMedium, lineHeight = 18.sp
            )
            Spacer(Modifier.height(14.dp))
            Text("Stability Score", fontSize = 14.sp, color = TextDark, fontWeight = FontWeight.Medium)
            Text("78%", fontSize = 34.sp, color = TextDark, fontWeight = FontWeight.Bold,
                lineHeight = 38.sp)
            Spacer(Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.height(100.dp).padding(end = 6.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("32d", "28d", "24d").forEach {
                        Text(it, fontSize = 10.sp, color = TextLight)
                    }
                }
                Box(modifier = Modifier.weight(1f).height(100.dp)) {
                    StabilityAreaChart(Modifier.fillMaxSize())
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = (-50).dp, y = (-8).dp)
                            .background(Color(0xFF1C1C1E), RoundedCornerShape(8.dp))
                            .padding(horizontal = 12.dp, vertical = 7.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Stability", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                            Text("Improving", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(start = 30.dp),
                horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("Jan", "Feb", "Mar", "Apr").forEachIndexed { i, m ->
                    Text(m, fontSize = 11.sp,
                        color = if (m == "Mar") TextDark else TextLight,
                        fontWeight = if (m == "Mar") FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
    }
}

@Composable
fun StabilityAreaChart(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val lower = listOf(Offset(0f, 0.05f), Offset(w*0.33f, 0.07f), Offset(w*0.66f, 0.40f), Offset(w, 0.60f))
        val upper = listOf(Offset(0f, 0.15f), Offset(w*0.33f, 0.20f), Offset(w*0.66f, 0.65f), Offset(w, 0.90f))

        fun toY(v: Float) = h - v * h

        val upperFill = Path().apply {
            moveTo(0f, h)
            upper.forEach { lineTo(it.x, toY(it.y)) }
            lineTo(w, h); close()
        }
        drawPath(upperFill, brush = Brush.verticalGradient(
            colors = listOf(PurpleAreaLight.copy(alpha = 0.45f), PurpleAreaLight.copy(alpha = 0.1f)),
            startY = 0f, endY = h
        ))

        val lowerFill = Path().apply {
            moveTo(0f, h)
            lower.forEach { lineTo(it.x, toY(it.y)) }
            lineTo(w, h); close()
        }
        drawPath(lowerFill, brush = Brush.verticalGradient(
            colors = listOf(PurpleAreaDark.copy(alpha = 0.55f), PurpleAreaDark.copy(alpha = 0.2f)),
            startY = 0f, endY = h
        ))

        val dotX = w * 0.66f
        val dotY = toY(0.40f)
        drawCircle(color = GreenOvulation, radius = 9f, center = Offset(dotX, dotY))

        drawLine(
            color = TextLight,
            start = Offset(dotX, dotY + 10f),
            end = Offset(dotX, h),
            strokeWidth = 1.5f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
        )
    }
}