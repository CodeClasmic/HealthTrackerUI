package com.codingjunction.healthtracker.ui.components

import android.view.Surface
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.codingjunction.healthtracker.elemants.DonutChart
import com.codingjunction.healthtracker.elemants.LabelBubble
import com.codingjunction.healthtracker.model.SymptomData

@Composable
fun BodySignal()
{
    val data = listOf(
        SymptomData("Mood", 30f, Color(0xFFE8B5B5)),
        SymptomData("Bloating", 31f, Color(0xFFC5B6E8)),
        SymptomData("Fatigue", 21f, Color(0xFFE89A9A)),
        SymptomData("Acne", 17f, Color(0xFF8FAFA5))
    )
    Spacer(modifier = Modifier.height(10.dp))
    Column(modifier = Modifier.fillMaxWidth())
    {
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Body Signals",
            color = Color.Black,
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(8.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            tonalElevation = 2.dp,
            shadowElevation = 4.dp,
            color = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
        {
            Column(
                modifier = Modifier.padding(
                    start = 30.dp,
                    top = 30.dp,
                    end = 30.dp,
                    bottom = 40.dp
                )
            )
            {
                Text(
                    text = "Symptom Trends",
                    fontSize = 16.sp
                )
                Text(
                    text = "Compared to last Cycle",
                    fontSize = 12.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(16.dp))

                Box(
                    modifier = Modifier.fillMaxWidth()
                        .height(260.dp),
                    contentAlignment = Alignment.Center
                )
                {
                    DonutChart(data)

                    LabelBubble("30%\nMood", Alignment.TopStart, (30).dp, (-20).dp)
                    LabelBubble("31%\nBloating", Alignment.TopEnd, (-20).dp, (-20).dp)
                    LabelBubble("21%\nFatigue", Alignment.BottomEnd, (-20).dp, (30).dp)
                    LabelBubble("17%\nAcne", Alignment.BottomStart, (-10).dp, (-30).dp)
                }
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

    }
}