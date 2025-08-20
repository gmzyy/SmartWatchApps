package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.*

@Composable
fun ConexionDispositivoScreen() {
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
                Text(
                    text = "Peloton App",
                    style = MaterialTheme.typography.title2,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Connected to mobile",
                    style = MaterialTheme.typography.body1,
                    color = Color.LightGray
                )
            }
        }
    }
}
