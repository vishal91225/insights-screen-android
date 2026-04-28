package com.example.insightsscreen.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.theme.*

@Composable
fun BodySignalsCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Text("Symptom Trends", fontSize = 15.sp, color = TextDark, fontWeight = FontWeight.SemiBold)
            Text("Compared to last cycle", fontSize = 12.sp, color = TextMedium)
            Spacer(Modifier.height(12.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .size(220.dp)
                        .align(Alignment.Center)
                ) {
                    val stroke = size.width * 0.195f
                    val inset = stroke / 2f
                    val arcSize = androidx.compose.ui.geometry.Size(
                        size.width - stroke, size.height - stroke
                    )
                    val topLeft = androidx.compose.ui.geometry.Offset(inset, inset)
                    val gap = 3f

                    var start = -90f
                    val segments = listOf(
                        Pair(DonutMood,     360f * 0.30f),
                        Pair(DonutBloating, 360f * 0.31f),
                        Pair(DonutFatigue,  360f * 0.21f),
                        Pair(DonutAcne,     360f * 0.17f),
                    )
                    segments.forEach { (color, sweep) ->
                        drawArc(
                            color = color,
                            startAngle = start + gap / 2f,
                            sweepAngle = sweep - gap,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(
                                width = stroke,
                                cap = androidx.compose.ui.graphics.StrokeCap.Butt
                            )
                        )
                        start += sweep
                    }
                }

                DonutLabel("30%", "Mood",
                    Modifier
                        .align(Alignment.TopStart)
                        .padding(start = 8.dp, top = 28.dp)
                )
                DonutLabel("31%", "Bloating",
                    Modifier
                        .align(Alignment.TopEnd)
                        .padding(end = 0.dp, top = 40.dp)
                )
                DonutLabel("17%", "Acne",
                    Modifier
                        .align(Alignment.BottomStart)
                        .padding(start = 8.dp, bottom = 16.dp)
                )
                DonutLabel("21%", "Fatigue",
                    Modifier
                        .align(Alignment.BottomEnd)
                        .padding(end = 0.dp, bottom = 8.dp)
                )
            }
        }
    }
}

@Composable
fun DonutLabel(percent: String, label: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(66.dp)
            .clip(CircleShape)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                percent,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )
            Text(
                label,
                fontSize = 10.sp,
                color = TextMedium
            )
        }
    }
}