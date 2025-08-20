package com.gmzy.tucalculadora.presentation.theme
import com.gmzy.tucalculadora.R

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.key.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.wear.compose.foundation.lazy.ScalingLazyColumn
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Scaffold
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import kotlinx.coroutines.delay
import kotlin.math.hypot
import kotlin.random.Random

data class SleepPhase(
    val startMinutes: Int,
    val endMinutes: Int,
    val label: String,
    val color: Color
)

fun calcularTiempoTotalSueño(fases: List<SleepPhase>): Pair<Int, Int> {
    val totalMinutos = fases.sumOf { it.endMinutes - it.startMinutes }
    return Pair(totalMinutos / 60, totalMinutos % 60)
}

fun calcularTiempoPorFase(fases: List<SleepPhase>, faseBuscada: String): Pair<Int, Int> {
    val minutos = fases
        .filter { it.label == faseBuscada }
        .sumOf { it.endMinutes - it.startMinutes }
    return Pair(minutos / 60, minutos % 60)
}

@Composable
fun EstadisticaScreen() {
    val fases = listOf(
        SleepPhase(300, 360, "Sueño ligero", Color(0xFF90CAF9)),
        SleepPhase(360, 660, "Sueño profundo", Color(0xFF6A1B9A))
    )

    val totalSueño = calcularTiempoTotalSueño(fases)
    val tiempoLigero = calcularTiempoPorFase(fases, "Sueño ligero")
    val tiempoProfundo = calcularTiempoPorFase(fases, "Sueño profundo")

    val inicioMinutos = fases.minOfOrNull { it.startMinutes } ?: 0
    val finMinutos = fases.maxOfOrNull { it.endMinutes } ?: 0
    val inicioHora = String.format("%02d:%02d", inicioMinutos / 60, inicioMinutos % 60)
    val finHora = String.format("%02d:%02d", finMinutos / 60, finMinutos % 60)

    val horasPorDia = mapOf(
        "Lun" to 6.5f,
        "Mar" to 7.2f,
        "Mié" to 6.8f,
        "Jue" to 7.5f,
        "Vie" to 8.0f,
        "Sáb" to 9.2f,
        "Dom" to 8.5f
    )
    val promedio = horasPorDia.values.average()

    Scaffold(
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(top = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = "Tiempo dormido",
                    style = MaterialTheme.typography.title2,
                    color = Color(0xFF8000FF)
                )
            }


            item {
                Text(
                    text = "${totalSueño.first}h ${totalSueño.second}min",
                    style = MaterialTheme.typography.title2,
                    color = Color.White
                )
            }

            item {
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(Color(0xFF90CAF9), CircleShape)
                        )
                        Text("${tiempoLigero.first}h ${tiempoLigero.second}min", fontSize = 10.sp, color = Color.White)
                        Text("Ligero", fontSize = 10.sp, color = Color.Gray)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(Color(0xFF6A1B9A), CircleShape)
                        )
                        Text("${tiempoProfundo.first}h ${tiempoProfundo.second}min", fontSize = 10.sp, color = Color.White)
                        Text("Profundo", fontSize = 10.sp, color = Color.Gray)
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                ) {
                    BarraSuenoAjustada(fases)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(inicioHora, fontSize = 10.sp, color = Color.Gray)
                    Text(finHora, fontSize = 10.sp, color = Color.Gray)
                }
            }

            item {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    "Sueño semanal",
                    fontSize = 12.sp,
                    color = Color.White
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    horasPorDia.forEach { (dia, horas) ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .width(20.dp)
                                    .height((horas * 6).dp)
                                    .background(
                                        color = when {
                                            horas >= 8 -> Color(0xFF9C27B0)
                                            horas >= 7 -> Color(0xFFDAB0FF)
                                            else -> Color(0xFFF44336)
                                        },
                                        shape = RoundedCornerShape(4.dp)
                                    )
                            )
                            Text(
                                "%.1f".format(horas),
                                fontSize = 10.sp,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                dia,
                                fontSize = 10.sp,
                                color = Color.White
                            )
                        }
                    }
                }

                Text(
                    "Promedio: ${"%.1f".format(promedio)} hrs",
                    fontSize = 10.sp,
                    color = Color.LightGray
                )
            }
        }
    }
}

@Composable
fun BarraSuenoAjustada(fases: List<SleepPhase>) {
    val inicioMinutos = fases.minOfOrNull { it.startMinutes } ?: 0
    val finMinutos = fases.maxOfOrNull { it.endMinutes } ?: 0
    val duracionTotal = (finMinutos - inicioMinutos).toFloat()

    Canvas(modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(2.dp))) {
        val widthPerMinute = size.width / duracionTotal
        drawRect(color = Color(0xFF2E2E2E), size = size)

        fases.forEach { fase ->
            val startX = (fase.startMinutes - inicioMinutos) * widthPerMinute
            val endX = (fase.endMinutes - inicioMinutos) * widthPerMinute
            drawRect(
                color = fase.color,
                topLeft = Offset(x = startX, y = 0f),
                size = androidx.compose.ui.geometry.Size(
                    width = endX - startX,
                    height = size.height
                )
            )
        }

        val primeraHora = (inicioMinutos / 60) + 1
        val ultimaHora = finMinutos / 60
        for (hora in primeraHora..ultimaHora) {
            val minutosHora = hora * 60
            if (minutosHora in inicioMinutos..finMinutos) {
                val posX = (minutosHora - inicioMinutos) * widthPerMinute
                drawLine(
                    color = Color.Gray,
                    start = Offset(x = posX, y = 0f),
                    end = Offset(x = posX, y = size.height),
                    strokeWidth = 1f
                )
                drawLine(
                    color = Color.Gray,
                    start = Offset(x = posX, y = size.height - 6.dp.toPx()),
                    end = Offset(x = posX, y = size.height),
                    strokeWidth = 2f
                )
            }
        }
    }
}
