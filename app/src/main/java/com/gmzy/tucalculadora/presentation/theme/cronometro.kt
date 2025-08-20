package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import kotlinx.coroutines.delay

@Composable
fun CronometroScreen(
    onNavigateBack: () -> Unit,
    onNavigateToGame: () -> Unit
) {
    var running by remember { mutableStateOf(false) }
    var time by remember { mutableStateOf(0L) }

    LaunchedEffect(running) {
        while (running) {
            delay(1000L)
            time += 1
        }
    }

    Scaffold(
        modifier = Modifier.background(Color.Black),
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) }
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp) // mejor espaciado
        ) {
            item {
                Text(
                    text = formatTime(time),
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )
            }

            item {
                Button(
                    onClick = { running = !running },
                    shape = CircleShape,
                    modifier = Modifier.size(64.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = if (running) Color(0xFFFF8A65) else Color(0xFF81C784),
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        imageVector = if (running) Icons.Default.Pause else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = Color.Black
                    )
                }
            }

            item {
                Button(
                    onClick = {
                        running = false
                        time = 0
                    },
                    shape = CircleShape,
                    modifier = Modifier
                        .size(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color.Gray,
                        contentColor = Color.Black
                    )
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset")
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onNavigateBack,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF90CAF9),
                        contentColor = Color.Black
                    )
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Volver")
                }
            }

            item {
                Button(
                    onClick = onNavigateToGame,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFD1C4E9),
                        contentColor = Color.Black
                    )
                ) {
                    Icon(Icons.Default.VideogameAsset, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ir al Juego")
                }
            }
        }
    }
}

fun formatTime(time: Long): String {
    val minutes = time / 60
    val seconds = time % 60
    return "%02d:%02d".format(minutes, seconds)
}
