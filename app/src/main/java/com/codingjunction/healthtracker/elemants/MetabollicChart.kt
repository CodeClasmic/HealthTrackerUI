package com.codingjunction.healthtracker.elemants

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun MetabolicChart(modifier: Modifier = Modifier) {

    val data = listOf(30f, 45f, 35f, 75f, 55f) // Jan → May

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {

        Canvas(modifier = Modifier.matchParentSize()) {

            val width = size.width
            val height = size.height

            val maxY = 80f
            val minY = 20f

            val stepX = width / (data.size - 1)

            fun mapY(value: Float): Float {
                return height - ((value - minY) / (maxY - minY)) * height
            }

            // ===============================
            // 📏 DOTTED GRID LINES
            // ===============================
            val gridValues = listOf(25f, 50f, 75f)

            gridValues.forEach { value ->
                val y = mapY(value)

                drawLine(
                    color = Color.LightGray,
                    start = Offset(0f, y),
                    end = Offset(width, y),
                    strokeWidth = 1.5f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
                )
            }

            // ===============================
            // 📈 CURVE PATH
            // ===============================
            val path = Path()

            data.forEachIndexed { i, value ->
                val x = i * stepX
                val y = mapY(value)

                if (i == 0) {
                    path.moveTo(x, y)
                } else {
                    val prevX = (i - 1) * stepX
                    val prevY = mapY(data[i - 1])

                    val midX = (prevX + x) / 2

                    path.quadraticBezierTo(
                        prevX, prevY,
                        midX, (prevY + y) / 2
                    )
                    path.quadraticBezierTo(
                        midX, (prevY + y) / 2,
                        x, y
                    )
                }
            }

            // ===============================
            // 🌫️ FILL AREA
            // ===============================
            val fillPath = Path().apply {
                addPath(path)
                lineTo(width, height)
                lineTo(0f, height)
                close()
            }

            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE8B5B5),
                        Color.Transparent
                    )
                )
            )

            drawPath(
                path = path,
                color = Color(0xFFD67A7A),
                style = Stroke(width = 4f)
            )

            data.forEachIndexed { i, value ->
                val x = i * stepX
                val y = mapY(value)

                // outer glow
                drawCircle(
                    color = Color(0xFFD67A7A).copy(alpha = 0.2f),
                    radius = 14f,
                    center = Offset(x, y)
                )

                // inner white circle
                drawCircle(
                    color = Color.White,
                    radius = 8f,
                    center = Offset(x, y)
                )

                // center dot
                drawCircle(
                    color = Color(0xFFD67A7A),
                    radius = 4f,
                    center = Offset(x, y)
                )
            }
        }
    }
}