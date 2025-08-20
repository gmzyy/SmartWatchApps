package com.gmzy.tucalculadora.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*

data class Mensaje(
    val contenido: String,
    val hora: String,
    val autor: String,
    val isUser: Boolean
)

@Composable
fun MensajeScreen(
    onNavigateBack: () -> Unit,
    onNavigateToRelojAnalogico: () -> Unit
) {
    val mensajes = listOf(
        Mensaje("¡Hola! ¿Cómo estás?", "12:30", "Jessica", false),
        Mensaje("Todo bien, ¿y tú?", "12:31", "Yo", true),
        Mensaje("Aquí saliendo del trabajo.", "12:32", "Jessica", false),
        Mensaje("Nos vemos más tarde", "12:33", "Yo", true),
        Mensaje("Sí, ¡va!", "12:34", "Jessica", false)
    )

    val listState = rememberScalingLazyListState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        timeText = { TimeText() },
        vignette = { Vignette(vignettePosition = VignettePosition.TopAndBottom) },
        positionIndicator = { PositionIndicator(scalingLazyListState = listState) }
    ) {
        ScalingLazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(10.dp)
        ) {
            items(mensajes.size) { index ->
                ChatBubble(mensaje = mensajes[index])
                Spacer(modifier = Modifier.height(8.dp))
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

                Chip(
                    onClick = onNavigateToRelojAnalogico,
                    label = { Text("→ Reloj Análogo") },
                    icon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Ir a reloj análogo"
                        )
                    },
                    colors = ChipDefaults.primaryChipColors(
                        backgroundColor = Color.DarkGray,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))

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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun ChatBubble(mensaje: Mensaje) {
    val bubbleColor = if (mensaje.isUser) Color(0xFF4CAF50) else Color(0xFF2C2C2E)
    val textColor = if (mensaje.isUser) Color.Black else Color.White
    val alignment = if (mensaje.isUser) Arrangement.End else Arrangement.Start

    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = alignment,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (!mensaje.isUser) {
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Avatar",
                tint = Color(0xFF90CAF9),
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(6.dp))
        }

        Column(
            horizontalAlignment = if (mensaje.isUser) Alignment.End else Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .background(
                        color = bubbleColor,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(10.dp)
                    .widthIn(max = 180.dp)
            ) {
                Text(
                    text = mensaje.contenido,
                    fontSize = 14.sp,
                    color = textColor
                )
            }

            Text(
                text = mensaje.hora,
                fontSize = 10.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 2.dp),
                textAlign = TextAlign.End
            )
        }

        if (mensaje.isUser) {
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = "Avatar",
                tint = Color(0xFF4CAF50),
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
            )
        }
    }
}
