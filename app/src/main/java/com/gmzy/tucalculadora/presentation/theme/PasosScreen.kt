package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import kotlinx.coroutines.delay

@Composable
fun PasosScreen() {
    var currentSteps by remember { mutableStateOf(0f) }
    val goalSteps = 8000f
    val progress = (currentSteps / goalSteps).coerceIn(0f, 1f)

    val tips = listOf(
        "Camina 10 min después de comer",
        "Toma las escaleras",
        "Haz una caminata corta cada hora",
        "Camina al hablar por teléfono",
        "Ponte metas pequeñas diarias"
    )

    // Simulación de pasos automáticos
    LaunchedEffect(Unit) {
        while (currentSteps < goalSteps) {
            delay(1500)
            currentSteps += (100..250).random()
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Icon(
                    imageVector = Icons.Default.DirectionsWalk,
                    contentDescription = "Pasos",
                    tint = Color.White,
                    modifier = Modifier.size(50.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                CircularProgressIndicator(
                    progress = progress,
                    modifier = Modifier.size(70.dp),
                    startAngle = 270f,
                    endAngle = 270f + 360f,
                    strokeWidth = 6.dp,
                    indicatorColor = Color(0xFF00E676), // Verde brillante
                    trackColor = Color.DarkGray
                )
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "${currentSteps.toInt()} / ${goalSteps.toInt()} pasos",
                    style = MaterialTheme.typography.title2,
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

            if (currentSteps >= goalSteps) {
                item {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "🎯 ¡Meta alcanzada!",
                        style = MaterialTheme.typography.title3,
                        color = Color(0xFF00C853),
                        fontSize = 12.sp
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Tips para caminar más",
                    style = MaterialTheme.typography.title3,
                    color = Color.LightGray,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
            }

            // Lista de tips estilo Apple Fitness
            items(tips) { tip ->
                Chip(
                    label = { Text(tip, fontSize = 12.sp, color = Color.White) },
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth(0.95f)
                        .padding(vertical = 4.dp),
                    colors = ChipDefaults.chipColors(
                        backgroundColor = Color(0xFF1C1C1E) // Estilo iOS oscuro
                    )
                )
            }
        }
    }
}
