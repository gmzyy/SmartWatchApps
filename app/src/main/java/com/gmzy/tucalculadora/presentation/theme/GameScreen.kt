package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import com.gmzy.tucalculadora.presentation.theme.DirectionButton

@Composable
fun GameScreen(
    round: Int,
    health: Int,
    timer: Int,
    result: String,
    onMove: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier.align(Alignment.TopCenter),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Ronda: $round", color = Color.White, style = MaterialTheme.typography.title2)
            Text("Vida: $health", color = Color.White, style = MaterialTheme.typography.body1)
            Text("Tiempo: $timer", color = Color.White, style = MaterialTheme.typography.caption1)
            Text(result, color = Color.White, style = MaterialTheme.typography.body1)
        }

         Box(modifier = Modifier.fillMaxSize()) {
            DirectionButton("ATTACK", Modifier.align(Alignment.TopCenter), onMove)
            DirectionButton("DEFENSE", Modifier.align(Alignment.BottomCenter), onMove)
            DirectionButton("SPEED", Modifier.align(Alignment.CenterStart), onMove)
            DirectionButton("HACK", Modifier.align(Alignment.CenterEnd), onMove)
        }
    }
}
