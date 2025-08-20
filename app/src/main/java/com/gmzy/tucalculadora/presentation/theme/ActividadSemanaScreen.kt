package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.DirectionsRun
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*

@Composable
fun ActividadSemanaScreen(
    onNavigateToMensaje: () -> Unit,
    onNavigateBack: () -> Unit
) {
    val limeGreen = Color(0xFFCCFF00)
    val listState = rememberScalingLazyListState()

    Scaffold(
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = {
            PositionIndicator(scalingLazyListState = listState)
        }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(
                    text = "1 run this week",
                    color = limeGreen,
                    style = MaterialTheme.typography.body1.copy(fontSize = 16.sp)
                )
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ActivityIcon(Icons.Filled.DirectionsRun, limeGreen)
                    ActivityIcon(Icons.Filled.AccessibilityNew, limeGreen)
                    ActivityIcon(Icons.Filled.DirectionsBike, limeGreen)
                }
            }

            item {
                Chip(
                    onClick = onNavigateToMensaje,
                    label = { Text("→ Mensajes") },
                    icon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Ir al chat"
                        )
                    },
                    colors = ChipDefaults.primaryChipColors(
                        backgroundColor = Color.DarkGray,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.width(140.dp)
                )
            }

            item {
                Chip(
                    onClick = onNavigateBack,
                    label = { Text("← Volver") },
                    icon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    },
                    colors = ChipDefaults.primaryChipColors(
                        backgroundColor = Color.DarkGray,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.width(140.dp)
                )
            }
        }
    }
}

@Composable
fun ActivityIcon(icon: ImageVector, backgroundColor: Color) {
    Box(
        modifier = Modifier
            .size(48.dp)
            .background(color = backgroundColor, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.size(28.dp)
        )
    }
}
