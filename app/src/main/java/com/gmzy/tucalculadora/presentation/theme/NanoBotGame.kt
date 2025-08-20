package com.gmzy.tucalculadora.presentation.theme
import com.gmzy.tucalculadora.R

import android.graphics.BitmapFactory
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.key.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.wear.compose.material.Text
import kotlinx.coroutines.delay
import kotlin.math.hypot
import kotlin.random.Random

@Composable
fun NanoBotGame(navController: NavHostController) {
    val canvasSize = 300f
    var playerPos by remember { mutableStateOf(Offset(50f, 260f)) }
    var playerVelocity by remember { mutableStateOf(Offset(4f, 0f)) }
    var bullets by remember { mutableStateOf(listOf<Offset>()) }
    var enemies by remember { mutableStateOf(generateEnemies(3, canvasSize)) }
    var boss by remember { mutableStateOf<Offset?>(null) }
    var bossHealth by remember { mutableStateOf(0) }
    var round by remember { mutableStateOf(1) }
    var score by remember { mutableStateOf(0) }
    var bgOffset by remember { mutableStateOf(0f) }
    var isJumping by remember { mutableStateOf(false) }
    var gravity by remember { mutableStateOf(Offset(0f, 2f)) }
    var ammo by remember { mutableStateOf(10) }
    var reloadTime by remember { mutableStateOf(0) }

    var killCount by remember { mutableStateOf(0) }
    var tripleShotsLeft by remember { mutableStateOf(0) }

    val context = LocalContext.current
    val bg = BitmapFactory.decodeResource(context.resources, R.drawable.grid_bg).asImageBitmap()
    val playerSprite = BitmapFactory.decodeResource(context.resources, R.drawable.player).asImageBitmap()
    val enemySprite = BitmapFactory.decodeResource(context.resources, R.drawable.scorpion).asImageBitmap()
    val bossSprite = BitmapFactory.decodeResource(context.resources, R.drawable.boss).asImageBitmap()
    val bulletSprite = BitmapFactory.decodeResource(context.resources, R.drawable.bullet1).asImageBitmap()

    LaunchedEffect(Unit) {
        while (true) {
            delay(16) // ~60fps

            // fondo
            bgOffset -= 2f
            if (bgOffset <= -canvasSize) bgOffset = 0f

            // jugador
            val newY = (playerPos.y + playerVelocity.y).coerceAtMost(260f)
            playerPos = Offset(playerPos.x, newY)

            if (isJumping) {
                playerVelocity += gravity
                if (playerPos.y >= 260f) {
                    isJumping = false
                    playerVelocity = Offset(4f, 0f)
                }
            }

            // recargar munición más rápido
            if (ammo <= 0) {
                reloadTime++
                if (reloadTime > 60) { // solo 1 segundo
                    ammo = 10
                    reloadTime = 0
                }
            }

            // balas
            bullets = bullets.map { Offset(it.x + 12f, it.y) }
                .filter { it.x < canvasSize }

            // enemigos normales
            enemies = enemies.map { Offset(it.x - (2f + round), it.y) }
                .filter { it.x > -40f }

            if (enemies.size < round + 2 && boss == null) {
                enemies += generateEnemies(1, canvasSize)
            }

            // jefe
            if (round % 5 == 0 && boss == null) {
                boss = Offset(canvasSize + 50f, 240f)
                bossHealth = 20 + round * 2
            }
            boss?.let {
                val newBoss = Offset(it.x - (1f + round / 2), it.y)
                if (newBoss.x <= -80f) {
                    navController.navigate("gameover/$score")
                }
                boss = newBoss
            }

            // colisiones
            val newEnemies = mutableListOf<Offset>()
            for (enemy in enemies) {
                var hit = false
                for (bullet in bullets) {
                    if (hypot(bullet.x - enemy.x, bullet.y - enemy.y) < 25f) {
                        hit = true
                        score += 10 * round
                        killCount++
                        if (killCount % 20 == 0) {
                            tripleShotsLeft = 10 // power-up
                        }
                        break
                    }
                }
                if (!hit) newEnemies.add(enemy)
            }
            enemies = newEnemies

            boss?.let { b ->
                val hitBullets = bullets.filter {
                    hypot(it.x - b.x, it.y - b.y) < 35f
                }
                bossHealth -= hitBullets.size
                if (bossHealth <= 0) {
                    score += 500
                    boss = null
                    round++
                }
            }

            // colisión jugador-enemigos
            enemies.forEach {
                if (hypot(it.x - playerPos.x, it.y - playerPos.y) < 30f) {
                    navController.navigate("gameover/$score")
                }
            }

            boss?.let {
                if (hypot(it.x - playerPos.x, it.y - playerPos.y) < 40f) {
                    navController.navigate("gameover/$score")
                }
            }

            score++
            if (score > round * 500 && boss == null) {
                round++
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .onKeyEvent {
                if (it.type == KeyEventType.KeyDown) {
                    when (it.key) {
                        Key.DirectionUp -> if (!isJumping) {
                            playerVelocity = Offset(0f, -15f)
                            isJumping = true
                        }
                        Key.Enter -> {
                            if (ammo > 0) {
                                if (tripleShotsLeft > 0) {
                                    bullets += Offset(playerPos.x + 20f, playerPos.y + 10f)
                                    bullets += Offset(playerPos.x + 20f, playerPos.y)
                                    bullets += Offset(playerPos.x + 20f, playerPos.y + 20f)
                                    tripleShotsLeft--
                                    ammo--
                                } else {
                                    bullets += Offset(playerPos.x + 20f, playerPos.y + 10f)
                                    ammo--
                                }
                            }
                        }
                        else -> {}
                    }
                }
                false
            }
            .focusable()
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            for (i in 0..1) {
                drawImage(
                    bg,
                    dstOffset = IntOffset((bgOffset + i * canvasSize).toInt(), 0),
                    dstSize = IntSize(canvasSize.toInt(), canvasSize.toInt())
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 8.dp)
        ) {
            Text("Ronda: $round", color = Color.White)
            Text("Puntos: $score", color = Color.White)
            Text("Balas: ${if (ammo > 0) ammo else "Recargando…"}", color = Color.Yellow)
            if (tripleShotsLeft > 0) {
                Text("Triple Disparo: $tripleShotsLeft", color = Color.Cyan)
            }
        }

        Canvas(modifier = Modifier.size(canvasSize.dp).align(Alignment.Center)) {
            drawImage(
                image = playerSprite,
                dstOffset = IntOffset(playerPos.x.toInt(), playerPos.y.toInt()),
                dstSize = IntSize(60, 60)
            )

            enemies.forEach {
                drawImage(
                    image = enemySprite,
                    dstOffset = IntOffset(it.x.toInt(), it.y.toInt()),
                    dstSize = IntSize(48, 48)
                )
            }

            bullets.forEach {
                drawImage(
                    image = bulletSprite,
                    dstOffset = IntOffset(it.x.toInt(), it.y.toInt()),
                    dstSize = IntSize(20, 20)
                )
            }

            boss?.let {
                drawImage(
                    image = bossSprite,
                    dstOffset = IntOffset(it.x.toInt(), it.y.toInt()),
                    dstSize = IntSize(96, 96)
                )
            }
        }
    }
}

fun generateEnemies(count: Int, max: Float): List<Offset> {
    return List(count) {
        Offset(
            max + Random.nextFloat() * 100f,
            260f
        )
    }
}
