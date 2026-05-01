package com.codingjunction.healthtracker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codingjunction.healthtracker.elemants.CorrelationRow

@Composable
fun LifeStyleImpact() {

    var selectedRange by remember { mutableStateOf("4 months") }
    var expanded by remember { mutableStateOf(false) }

    val data = listOf(
        Triple("Sleep", 0.8f, Color(0xFFB39DDB)),
        Triple("Hydrate", 0.4f, Color(0xFFE89A9A)),
        Triple("Caffeine", 0.6f, Color(0xFF6D8F7A)),
        Triple("Exercise", 0.5f, Color(0xFFE8B5B5))
    )

    Spacer(modifier = Modifier.height(10.dp))

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(
            text = "Lifestyle Impact",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 2.dp,
            shadowElevation = 4.dp,
            color = Color.White,
            shape = RoundedCornerShape(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(
                    start = 20.dp,
                    top = 20.dp,
                    end = 20.dp,
                    bottom = 30.dp
                )
            ) {

                // 🔹 Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Text("Correlation Strength", fontSize = 16.sp)

                    Box {
                        Row(
                            modifier = Modifier
                                .background(
                                    Color(0xFFF2F2F2),
                                    RoundedCornerShape(10.dp)
                                )
                                .clickable { expanded = true }
                                .padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(selectedRange, fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("▼", fontSize = 10.sp)
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            listOf("2 months", "4 months", "6 months").forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = {
                                        selectedRange = it
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 🔹 Rows
                data.forEach { (label, value, color) ->
                    CorrelationRow(label, value, color)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}