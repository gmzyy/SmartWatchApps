package com.gmzy.tucalculadora.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*

@Composable
fun MenuScreen(onNavigate: (String) -> Unit) {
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
                .padding(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.Start
        ) {
            menuItems.forEach { item ->
                item {
                    MenuListItem(item = item) {
                        onNavigate(item.route)
                    }
                }
            }
        }
    }
}

@Composable
fun MenuListItem(item: MenuItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .shadow(4.dp, CircleShape)
                .background(item.color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = item.label,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = item.label,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// Modelo de ítem
data class MenuItem(val label: String, val route: String, val icon: ImageVector, val color: Color)

val menuItems = listOf(
    MenuItem("Calculadora", "calculadora", Icons.Default.Calculate, Color(0xFF4CAF50)),
    MenuItem("Cronómetro", "cronometro", Icons.Default.Timer, Color(0xFFFF9800)),
    MenuItem("Juego", "nanobot_game", Icons.Default.SportsEsports, Color(0xFF9C27B0)),
    MenuItem("Música", "musica", Icons.Default.MusicNote, Color(0xFF3F51B5)),
    MenuItem("Pasos", "pasos", Icons.Default.DirectionsWalk, Color(0xFFFF5722)),
    MenuItem("Diseños", "actividad", Icons.Default.FitnessCenter, Color(0xFFCDDC39)),
    MenuItem("Reloj", "reloj", Icons.Default.AccessTime, Color(0xFFE91E63)),
    MenuItem("Ritmo", "ritmo", Icons.Default.Favorite, Color(0xFFD32F2F)),
    MenuItem("Resumen", "resumen", Icons.Default.Summarize, Color(0xFF607D8B)),
    MenuItem("Sueño", "estadistica", Icons.Default.BarChart, Color(0xFF3F51B5)),
)
