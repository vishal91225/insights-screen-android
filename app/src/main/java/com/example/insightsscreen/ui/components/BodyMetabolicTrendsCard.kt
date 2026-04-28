package com.example.insightsscreen.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.theme.*

@Composable
fun BodyMetabolicTrendsCard() {
    var selectedTab by remember { mutableStateOf("Monthly") }
    val data = listOf(30f, 43f, 37f, 73f, 58f)
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May")

    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("Your weight", fontSize = 14.sp, color = TextDark, fontWeight = FontWeight.SemiBold)
                    Text("in kg", fontSize = 12.sp, color = TextMedium)
                }
                // Toggle
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF2F2F7), RoundedCornerShape(20.dp))
                        .padding(3.dp)
                ) {
                    listOf("Monthly", "Weekly").forEach { tab ->
                        val sel = selectedTab == tab
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .background(if (sel) TextDark else Color.Transparent)
                                .clickable { selectedTab = tab }
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Text(
                                tab, fontSize = 12.sp,
                                color = if (sel) Color.White else TextMedium,
                                fontWeight = if (sel) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.height(160.dp).width(28.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("75", "50", "25").forEach {
                        Text(it, fontSize = 10.sp, color = TextLight)
                    }
                }
                WeightLineChart(
                    data = data,
                    modifier = Modifier.weight(1f).height(160.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 28.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                months.forEach { Text(it, fontSize = 10.sp, color = TextLight) }
            }
        }
    }
}

@Composable
fun WeightLineChart(data: List<Float>, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val minV = 0f; val maxV = 75f

        fun toX(i: Int) = i.toFloat() / (data.size - 1) * w
        fun toY(v: Float) = h - (v - minV) / (maxV - minV) * h

        val pts = data.mapIndexed { i, v -> Offset(toX(i), toY(v)) }

        listOf(75f, 50f, 25f).forEach { yv ->
            drawLine(
                color = DividerColor,
                start = Offset(0f, toY(yv)),
                end = Offset(w, toY(yv)),
                strokeWidth = 1f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
            )
        }

        val path = Path()
        path.moveTo(pts[0].x, pts[0].y)
        for (i in 0 until pts.size - 1) {
            val cx1 = pts[i].x + (pts[i+1].x - pts[i].x) / 3f
            val cx2 = pts[i+1].x - (pts[i+1].x - pts[i].x) / 3f
            path.cubicTo(cx1, pts[i].y, cx2, pts[i+1].y, pts[i+1].x, pts[i+1].y)
        }

        val fill = Path().apply {
            addPath(path)
            lineTo(pts.last().x, h); lineTo(pts.first().x, h); close()
        }
        drawPath(fill, brush = Brush.verticalGradient(
            colors = listOf(PinkChartFill.copy(alpha = 0.7f), PinkChartFill.copy(alpha = 0.05f)),
            startY = 0f, endY = h
        ))

        drawPath(path, color = PinkChart, style = Stroke(width = 2.5f,
            cap = StrokeCap.Round, join = StrokeJoin.Round))

        pts.forEach { p ->
            drawCircle(color = CardWhite, radius = 7f, center = p)
            drawCircle(color = PinkChart, radius = 5f, center = p)
        }
    }
}