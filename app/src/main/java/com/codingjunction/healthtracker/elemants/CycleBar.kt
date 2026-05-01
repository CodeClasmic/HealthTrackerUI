package com.codingjunction.healthtracker.elemants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.codingjunction.healthtracker.model.CycleData

@Composable
fun CycleBar(item: CycleData) {

    val maxDays = 32f
    val barHeight = (item.totalDays / maxDays) * 140f

    Column(horizontalAlignment = Alignment.CenterHorizontally) {

        Text(text = item.totalDays.toString())

        Spacer(modifier = Modifier.height(6.dp))

        Box(
            modifier = Modifier
                .height(barHeight.dp)
                .width(22.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0xFF917CB1))
        ) {

            val pxPerDay = barHeight / item.totalDays

            // 🔴 PERIOD (bottom shifting)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height((item.periodLength * pxPerDay).dp)
                    .offset(y = (barHeight - (item.periodStart + item.periodLength) * pxPerDay).dp)
                    .background(Color(0xFFE57373))
            )

            // 🟢 OVULATION (middle shifting)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height((item.ovulationLength * pxPerDay).dp)
                    .offset(y = (barHeight - (item.ovulationStart + item.ovulationLength) * pxPerDay).dp)
                    .background(Color(0xFF81C784))
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(text = item.month, color = Color.Gray)
    }
}