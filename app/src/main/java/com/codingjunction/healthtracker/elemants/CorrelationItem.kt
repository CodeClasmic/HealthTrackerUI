package com.codingjunction.healthtracker.elemants

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.getColor

@Composable
fun CorrelationRow(
    label: String,
    value: Float,
    color: Color,
    totalBoxes: Int = 10
) {

    val filledBoxes = (value * totalBoxes).toInt()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            fontSize = 12.sp,
            modifier = Modifier.width(80.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            for (i in 0 until totalBoxes) {

                if (i < filledBoxes) {
                    val alpha = 1f - (i * 0.1f)

                    Box(
                        modifier = Modifier
                            .size(width = 28.dp, height = 16.dp)
                            .background(
                                color.copy(alpha = alpha.coerceAtLeast(0.3f)),
                                RoundedCornerShape(6.dp)
                            )
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(width = 28.dp, height = 16.dp)
                            .background(
                                Color(0xFFEDEDED),
                                RoundedCornerShape(6.dp)
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun StrengthBox(color: Color, alpha: Float) {
    Box(
        modifier = Modifier
            .size(width = 28.dp, height = 16.dp)
            .background(
                color = color.copy(alpha = alpha),
                shape = RoundedCornerShape(6.dp)
            )
    )
}

@Composable
fun StrengthRow(
    label: String,
    color: Color,
    filledCount: Int,
    total: Int = 10
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = label,
            fontSize = 12.sp,
            modifier = Modifier.width(70.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {

            for (i in 0 until total) {

                if (i < filledCount) {

                    val alpha = 1f - (i * 0.1f)

                    StrengthBox(color, alpha.coerceAtLeast(0.3f))
                } else {
                    StrengthBox(Color.LightGray, 0.4f)
                }
            }
        }
    }
}