package com.codingjunction.healthtracker.elemants

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StabilityAreaChart(modifier: Modifier = Modifier) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(140.dp)
    ) {

        Canvas(modifier = Modifier.matchParentSize()) {

            val width = size.width
            val height = size.height

            val startX = 0f
            val baseY = height

            // -------- CURVES --------
            val curve1 = Path().apply {
                moveTo(startX, baseY)
                quadraticTo(width * 0.4f, height * 0.9f, width, height * 0.75f)
            }

            val curve2 = Path().apply {
                moveTo(startX, baseY)
                quadraticTo(width * 0.5f, height * 0.7f, width, height * 0.5f)
            }

            val curve3 = Path().apply {
                moveTo(startX, baseY)
                quadraticTo(width * 0.6f, height * 0.6f, width, height * 0.3f)
            }


            val layer1 = Path().apply {
                addPath(curve1)
                lineTo(width, baseY)
                close()
            }

            drawPath(layer1, Color(0xFFD6C9EE))


            val layer2 = Path().apply {
                addPath(curve2)
                lineTo(width, height * 0.75f)
                quadraticBezierTo(width * 0.4f, height * 0.9f, startX, baseY)
                close()
            }

            drawPath(layer2, Color(0xFF8F70C7))

            // ===============================
            // 🌌 LAYER 3 (TOP BAND)
            // ===============================
            val layer3 = Path().apply {
                addPath(curve3)
                lineTo(width, height * 0.5f)
                quadraticBezierTo(width * 0.5f, height * 0.7f, startX, baseY)
                close()
            }

            drawPath(layer3, Color(0xFF6A4FBF))


            drawPath(
                path = curve3,
                color =  Color(0xFFD6C9EE),
                style = Stroke(width = 3f)
            )


            drawLine(
                color = Color(0xFF4A2EA6),
                start = Offset(0f, baseY),
                end = Offset(width, baseY),
                strokeWidth = 3f
            )


            val markerX = width * 0.6f

            drawLine(
                color = Color.Gray,
                start = Offset(markerX, 0f),
                end = Offset(markerX, baseY),
                strokeWidth = 2f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
            )

            drawCircle(
                color = Color(0xFF6D8F7A),
                radius = 10f,
                center = Offset(markerX, height * 0.55f)
            )
        }

        // LABEL
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = (-6).dp)
                .background(Color.Black, RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = "Stability Improving",
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}

