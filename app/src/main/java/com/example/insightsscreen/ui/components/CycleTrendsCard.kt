package com.example.insightsscreen.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.theme.*



data class CycleData(
    val month: String,
    val days: Int,
    val redHeightFraction: Float,
    val greenPositionFraction: Float
)



@Composable
fun CycleTrendsCard() {

    val data = listOf(
        CycleData("Jan", 28, 0.22f, 0.50f),
        CycleData("Feb", 30, 0.30f, 0.65f),
        CycleData("Mar", 28, 0.25f, 0.55f),
        CycleData("Apr", 32, 0.35f, 0.72f),
        CycleData("May", 28, 0.25f, 0.55f),
        CycleData("Jun", 28, 0.22f, 0.50f)
    )

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Cycle Trends",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = CardWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp, horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .border(0.5.dp, DividerColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = TextLight
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(220.dp)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize().padding(horizontal = 4.dp)) {
                        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f)
                        val startY = 40.dp.toPx()
                        val endY = 185.dp.toPx()
                        val middleY = (startY + endY) / 2
                        
                        listOf(startY, middleY, endY).forEach { y ->
                            drawLine(
                                color = DividerColor,
                                start = Offset(0f, y),
                                end = Offset(size.width, y),
                                pathEffect = pathEffect,
                                strokeWidth = 1f
                            )
                        }
                    }


                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        data.forEach {
                            CycleBar(it, 32)
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .border(0.5.dp, DividerColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = TextLight
                    )
                }
            }
        }
    }
}


@Composable
fun CycleBar(cycle: CycleData, maxDays: Int) {
    val maxBarHeight = 145.dp
    val barHeight = maxBarHeight * (cycle.days.toFloat() / maxDays)
    val barWidth = 14.dp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(36.dp)
    ) {
        Text(
            text = cycle.days.toString(),
            fontSize = 12.sp,
            fontWeight = if (cycle.days == 30) FontWeight.Bold else FontWeight.Medium,
            color = TextDark
        )

        Spacer(modifier = Modifier.height(10.dp))

        Box(
            modifier = Modifier
                .height(maxBarHeight)
                .width(barWidth),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(barHeight)
                    .clip(RoundedCornerShape(50))
                    .background(PurpleAreaLight)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(barHeight * cycle.redHeightFraction)
                    .clip(RoundedCornerShape(50))
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                PinkMenstrual.copy(alpha = 0.7f),
                                PinkMenstrual
                            )
                        )
                    ),
                contentAlignment = Alignment.BottomCenter
            ) {
                Icon(
                    imageVector = Icons.Default.WaterDrop,
                    contentDescription = null,
                    modifier = Modifier
                        .padding(bottom = 6.dp)
                        .size(8.dp),
                    tint = Color.White
                )
            }

            val greenYOffset = -(barHeight * cycle.greenPositionFraction) + 14.dp
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp)
                    .offset(y = greenYOffset)
                    .clip(RoundedCornerShape(50))
                    .background(GreenOvulation),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Schedule,
                    contentDescription = null,
                    modifier = Modifier.size(12.dp),
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = cycle.month,
            fontSize = 12.sp,
            color = if (cycle.month == "Mar") TextDark else TextMedium,
            fontWeight = if (cycle.month == "Mar") FontWeight.Bold else FontWeight.Normal
        )
    }
}
