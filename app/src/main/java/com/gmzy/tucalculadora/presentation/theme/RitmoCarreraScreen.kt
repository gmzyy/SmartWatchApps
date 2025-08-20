package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun RitmoCarreraScreen() {
    var latidos by remember { mutableStateOf(0) }
    var activo by remember { mutableStateOf(false) }
    val historial = remember { mutableStateListOf<Int>() }

    when {
        !activo && latidos == 0 -> VistaInicialLatidos { activo = true }
        activo -> VistaLatidos(
            latidos = latidos,
            onToggle = {
                activo = false
                historial.add(latidos)
            },
            onLatido = { latidos++ }
        )
        else -> ResumenLatidos(
            latidos = latidos,
            historial = historial,
            onRestart = {
                latidos = 0
                activo = true
            }
        )
    }
}

@Composable
fun VistaInicialLatidos(onStart: () -> Unit) {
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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text("Latidos", color = Color.White)

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = onStart,
                    modifier = Modifier.size(80.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFFFCDD2),
                        contentColor = Color.Black
                    )
                ) {
                    Text("❤️ Iniciar", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun VistaLatidos(latidos: Int, onToggle: () -> Unit, onLatido: () -> Unit) {
    var pulso by remember { mutableStateOf(true) }

    // Cada 800ms alternamos la escala (animación) y sumamos un latido
    LaunchedEffect(Unit) {
        while (true) {
            pulso = !pulso
            onLatido()
            delay(800L)
        }
    }

    val escala by animateFloatAsState(
        targetValue = if (pulso) 1.2f else 1f,
        animationSpec = androidx.compose.animation.core.tween(400),
        label = "HeartBeatScale"
    )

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
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Corazón latiendo",
                    tint = Color.Red,
                    modifier = Modifier
                        .size(100.dp)
                        .graphicsLayer {
                            scaleX = escala
                            scaleY = escala
                        }
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text("$latidos latidos", color = Color.White)

                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = onToggle,
                    modifier = Modifier.size(80.dp, 40.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFFF8A65),
                        contentColor = Color.Black
                    )
                ) {
                    Text("■ Detener", fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun ResumenLatidos(latidos: Int, historial: List<Int>, onRestart: () -> Unit) {
    val promedio = if (historial.isNotEmpty()) (historial.sum().toFloat() / historial.size).roundToInt() else 0

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            item {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.Red,
                    modifier = Modifier.size(32.dp)
                )
            }
            item {
                Text("¡Latidos registrados!", color = Color.Red)
            }
            item {
                Text("Total: $latidos", color = Color.White)
            }
            item {
                Text("Promedio: $promedio por sesión", color = Color.LightGray)
            }
            item {
                Spacer(modifier = Modifier.height(8.dp))
            }
            item {
                Text("Historial:", color = Color.LightGray)
            }
            items(historial) { h ->
                Text("• $h latidos", color = Color.LightGray)
            }
            item {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onRestart,
                    modifier = Modifier.size(64.dp, 32.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFFFFCDD2),
                        contentColor = Color.Black
                    )
                ) {
                    Text("❤️", fontSize = 14.sp)
                }
            }
        }
    }
}
