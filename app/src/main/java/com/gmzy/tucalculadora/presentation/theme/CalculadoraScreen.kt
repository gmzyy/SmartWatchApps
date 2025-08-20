package com.gmzy.tucalculadora.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import kotlin.math.*

@Composable
fun CalculadoraScreen(onNavigateToCronometro: () -> Unit) {
    var input by remember { mutableStateOf("") }
    var mostrarAvanzado by remember { mutableStateOf(false) }

    val botonesBasicos = listOf(
        listOf("7", "8", "9", "/"),
        listOf("4", "5", "6", "*"),
        listOf("1", "2", "3", "-"),
        listOf("0", ".", "=", "+")
    )

    val botonesAvanzados = listOf(
        listOf("√", "x²", "%", "C")
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        timeText = { TimeText() }
    ) {
        ScalingLazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Text(
                    text = input.takeLast(18),
                    fontSize = 20.sp,
                    color = Color.White,
                    textAlign = TextAlign.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                )
            }

            if (mostrarAvanzado) {
                botonesAvanzados.forEach { fila ->
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            fila.forEach { texto ->
                                CalcButton(texto) { input = manejarEntrada(input, texto) }
                            }
                        }
                    }
                }
            }

            botonesBasicos.forEach { fila ->
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        fila.forEach { texto ->
                            CalcButton(texto) { input = manejarEntrada(input, texto) }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = { mostrarAvanzado = !mostrarAvanzado },
                        modifier = Modifier.width(60.dp)
                    ) {
                        Text(if (mostrarAvanzado) "Ocultar" else "Avanzado", fontSize = 10.sp)
                    }

                    Button(onClick = onNavigateToCronometro) {
                        Text("Cronómetro", fontSize = 10.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun CalcButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(42.dp)
            .shadow(2.dp, CircleShape),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = Color(0xFF222222),
            contentColor = Color.White
        )
    ) {
        Text(text = text, fontSize = 14.sp)
    }
}

fun manejarEntrada(actual: String, boton: String): String {
    return when (boton) {
        "=" -> try {
            val resultado = evaluarExpresion(actual)
            if (resultado % 1.0 == 0.0)
                resultado.toInt().toString()
            else
                String.format("%.2f", resultado)
        } catch (_: Exception) {
            "Error"
        }

        "C" -> ""
        "√" -> try {
            sqrt(actual.toDouble()).toString()
        } catch (_: Exception) {
            "Error"
        }

        "x²" -> try {
            val num = actual.toDouble()
            (num * num).toString()
        } catch (_: Exception) {
            "Error"
        }

        "%" -> try {
            (actual.toDouble() / 100).toString()
        } catch (_: Exception) {
            "Error"
        }

        else -> {
            if (boton == "." && actual.takeLastWhile { it.isDigit() || it == '.' }.contains(".")) actual
            else actual + boton
        }
    }
}

fun evaluarExpresion(expr: String): Double {
    val tokens = Regex("(?<=[+\\-*/])|(?=[+\\-*/])").split(expr).map { it.trim() }
    if (tokens.isEmpty()) return 0.0

    var resultado = tokens[0].toDoubleOrNull() ?: return 0.0
    var i = 1
    while (i < tokens.size - 1) {
        val op = tokens[i]
        val num = tokens[i + 1].toDoubleOrNull() ?: return 0.0
        when (op) {
            "+" -> resultado += num
            "-" -> resultado -= num
            "*" -> resultado *= num
            "/" -> resultado /= num
        }
        i += 2
    }
    return resultado
}
