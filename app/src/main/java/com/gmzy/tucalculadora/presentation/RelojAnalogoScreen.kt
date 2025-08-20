package com.gmzy.tucalculadora.presentation

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*
import kotlinx.coroutines.delay
import java.time.LocalTime
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RelojAnalogoScreen(
    onNavigateToResumen: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        timeText = { TimeText() }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                AnalogClock(modifier = Modifier.size(140.dp))

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Pasos: 7500",
                    style = MaterialTheme.typography.body1,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { onNavigateToResumen() },
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Ver resumen semanal"
                    )
                }
            }
        }
    }
}

@Composable
fun AnalogClock(modifier: Modifier = Modifier) {
    var currentTime by remember { mutableStateOf(LocalTime.now()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = LocalTime.now()
            delay(1000)
        }
    }

    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 2.2f

        // Círculo exterior
        drawCircle(
            color = Color.White,
            radius = radius,
            center = center,
            style = Stroke(width = 4.dp.toPx())
        )

        val hour = currentTime.hour % 12
        val minute = currentTime.minute
        val second = currentTime.second

        val hourAngle = ((hour + minute / 60f) * 30f - 90f) * (PI / 180f)
        val minuteAngle = (minute * 6f - 90f) * (PI / 180f)
        val secondAngle = (second * 6f - 90f) * (PI / 180f)

        fun drawHand(angle: Double, length: Float, color: Color, stroke: Float) {
            val end = Offset(
                x = center.x + cos(angle).toFloat() * length,
                y = center.y + sin(angle).toFloat() * length
            )
            drawLine(
                color = color,
                start = center,
                end = end,
                strokeWidth = stroke,
                cap = StrokeCap.Round
            )
        }

        drawHand(hourAngle, radius * 0.5f, Color.White, 6f)
        drawHand(minuteAngle, radius * 0.7f, Color.LightGray, 4f)
        drawHand(secondAngle, radius * 0.9f, Color.Red, 2f)
    }
}
