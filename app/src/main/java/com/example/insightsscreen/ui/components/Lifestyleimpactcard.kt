package com.example.insightsscreen.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.theme.*

data class CorrelationRow(val label: String, val filled: Int, val color: Color)

@Composable
fun LifestyleImpactCard() {
    val rows = listOf(
        CorrelationRow("Sleep", 7, GridSleep),
        CorrelationRow("Hydrate", 3, GridHydrate),
        CorrelationRow("Caffeine", 5, GridCaffeine),
        CorrelationRow("Exercise", 4, Color(0xFFF0BEBE)),
    )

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
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Correlation Strength", fontSize = 14.sp, color = TextDark, fontWeight = FontWeight.SemiBold)
                Row(
                    modifier = Modifier
                        .background(Color(0xFFF2F2F7), RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("4 months", fontSize = 12.sp, color = TextMedium)
                    Icon(Icons.Default.KeyboardArrowDown, null, tint = TextMedium, modifier = Modifier.size(14.dp))
                }
            }
            Spacer(Modifier.height(14.dp))
            rows.forEach { row ->
                GridRow(row)
                Spacer(Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun GridRow(row: CorrelationRow) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            row.label, fontSize = 12.sp, color = TextMedium,
            modifier = Modifier.width(56.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            repeat(10) { idx ->
                val filled = idx < row.filled
                val alpha = if (filled) maxOf(0.4f, 1f - idx * 0.08f) else 1f
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(if (filled) row.color.copy(alpha = alpha) else GridEmpty)
                )
            }
        }
    }
}