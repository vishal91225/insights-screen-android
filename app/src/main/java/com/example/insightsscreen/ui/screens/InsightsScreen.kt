package com.example.insightsscreen.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.insightsscreen.ui.components.*
import com.example.insightsscreen.ui.theme.*

@Composable
fun InsightsScreen() {
    Box(modifier = Modifier.fillMaxSize().background(BackgroundGray)) {

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 90.dp)
        ) {

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(HeaderPink, BackgroundGray),
                                startY = 0f, endY = 300f
                            )
                        )
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.size(36.dp)) {
                            Box(Modifier.size(15.dp).offset(0.dp, 0.dp)
                                .clip(CircleShape).background(PurpleBar.copy(alpha = 0.55f)))
                            Box(Modifier.size(15.dp).offset(17.dp, 0.dp)
                                .clip(CircleShape).background(PurpleBar.copy(alpha = 0.40f)))
                            Box(Modifier.size(15.dp).offset(0.dp, 17.dp)
                                .clip(CircleShape).background(PurpleBar.copy(alpha = 0.35f)))
                            Box(Modifier.size(15.dp).offset(17.dp, 17.dp)
                                .clip(CircleShape).background(PurpleBar.copy(alpha = 0.25f)))
                        }
                        Spacer(Modifier.weight(1f))
                        Text(
                            "Insights",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextDark
                        )
                        Spacer(Modifier.weight(1f))
                        Spacer(Modifier.size(36.dp))
                    }
                }
            }

            item { Spacer(Modifier.height(4.dp)) }

            item {
                Text("Stability Summary", fontSize = 17.sp, fontWeight = FontWeight.Bold,
                    color = TextDark, modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))
            }
            item { StabilitySummaryCard() }

            item { Spacer(Modifier.height(20.dp)) }

            item {
                Text("Cycle Trends", fontSize = 17.sp, fontWeight = FontWeight.Bold,
                    color = TextDark, modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))
            }
            item { CycleTrendsCard() }

            item { Spacer(Modifier.height(20.dp)) }

            item {
                Text("Body & Metabolic Trends", fontSize = 17.sp, fontWeight = FontWeight.Bold,
                    color = TextDark, modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))
            }
            item { BodyMetabolicTrendsCard() }

            item { Spacer(Modifier.height(20.dp)) }

            item {
                Text("Body Signals", fontSize = 17.sp, fontWeight = FontWeight.Bold,
                    color = TextDark, modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))
            }
            item { BodySignalsCard() }

            item { Spacer(Modifier.height(20.dp)) }

            item {
                Text("Lifestyle Impact", fontSize = 17.sp, fontWeight = FontWeight.Bold,
                    color = TextDark, modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp))
            }
            item { LifestyleImpactCard() }

            item { Spacer(Modifier.height(16.dp)) }
        }

        InsightsBottomNav(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()
        )
    }
}