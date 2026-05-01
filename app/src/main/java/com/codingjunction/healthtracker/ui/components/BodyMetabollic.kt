package com.codingjunction.healthtracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codingjunction.healthtracker.elemants.MetabolicChart

@Composable
fun BodyMetabolicCard() {
    Spacer(modifier = Modifier.height(10.dp))

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = "Body & Metabolic Trends",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            shape = RoundedCornerShape(20.dp),
            tonalElevation = 2.dp,
            shadowElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .background(Color.White)
                    .padding(16.dp)
            ) {

                // 🔹 Header Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Column {
                        Text("Your weight", fontSize = 16.sp)
                        Text("in kg", fontSize = 12.sp, color = Color.Gray)
                    }

                    // Toggle
                    Row(
                        modifier = Modifier
                            .background(Color(0xFFF1F1F1), RoundedCornerShape(12.dp))
                            .padding(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .background(Color.Black, RoundedCornerShape(10.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text("Monthly", color = Color.White, fontSize = 12.sp)
                        }

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            "Weekly",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 🔹 Chart + Y Axis
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                ) {

                    // Chart
                    MetabolicChart(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 32.dp)
                    )

                    // Y-axis labels
                    Column(
                        modifier = Modifier
                            .fillMaxHeight()
                            .align(Alignment.CenterStart),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("75", "50", "25").forEach {
                            Text(it, fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 🔹 X-axis Months
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    listOf("Jan", "Feb", "Mar", "Apr", "May").forEach {
                        Text(it, fontSize = 12.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}