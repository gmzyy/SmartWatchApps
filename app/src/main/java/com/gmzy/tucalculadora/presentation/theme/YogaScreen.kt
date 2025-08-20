package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*

@Composable
fun YogaScreen() {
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
                // Ícono de yoga / fitness
                Icon(
                    imageVector = Icons.Default.FitnessCenter,
                    contentDescription = "Yoga Icon",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Título
                Text(
                    text = "Power Yoga",
                    style = MaterialTheme.typography.title2,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Botón iniciar
                Button(
                    onClick = { /* acción */ },
                    modifier = Modifier.defaultMinSize(minWidth = 80.dp)
                ) {
                    Text("Start", color = Color.Black)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Sesión anterior
                Text(
                    text = "Last session 45m",
                    style = MaterialTheme.typography.caption1,
                    color = Color.LightGray
                )
            }
        }
    }
}
