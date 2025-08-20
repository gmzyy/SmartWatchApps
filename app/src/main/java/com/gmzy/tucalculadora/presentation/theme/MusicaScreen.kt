package com.gmzy.tureproductor

import android.media.MediaPlayer
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.*
import com.gmzy.tucalculadora.R
import kotlinx.coroutines.delay

data class Song(
    val id: String,
    val title: String,
    val artist: String,
    val imageRes: Int,
    val audioRes: Int
)

@Composable
fun FullMusicPlayerScreen() {
    val context = LocalContext.current

    val songs = listOf(
        Song("1", "Weird Fishes", "Radiohead", R.drawable.rainw, R.raw.weirdfishes),
        Song("2", "Still Loving You", "Scorpions", R.drawable.still, R.raw.stilllovingyou)
    )

    var selectedIndex by remember { mutableStateOf(-1) }
    val selectedSong by rememberUpdatedState(songs.getOrNull(selectedIndex))

    var isPlaying by remember { mutableStateOf(false) }
    var currentPosition by remember { mutableStateOf(0) }
    var duration by remember { mutableStateOf(1) }
    var mediaPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    // Monitorea cambios en la canción seleccionada
    LaunchedEffect(selectedSong?.id) {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null

        selectedSong?.let { song ->
            mediaPlayer = MediaPlayer.create(context, song.audioRes).apply {
                setOnPreparedListener {
                    duration = this.duration
                    start()
                    isPlaying = true
                }
                setOnCompletionListener {
                    isPlaying = false
                }
            }
        }
    }

    // Actualiza el progreso mientras se reproduce
    LaunchedEffect(isPlaying) {
        while (isPlaying) {
            mediaPlayer?.let {
                if (it.isPlaying) {
                    currentPosition = it.currentPosition
                    duration = it.duration.coerceAtLeast(1)
                }
            }
            delay(500)
        }
    }

    // Libera recursos al salir
    DisposableEffect(Unit) {
        onDispose {
            mediaPlayer?.release()
            mediaPlayer = null
        }
    }

    Scaffold {
        if (selectedSong == null) {
            // 🎵 Lista
            ScalingLazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                itemsIndexed(songs) { index, song ->
                    Card(
                        onClick = { selectedIndex = index },
                        modifier = Modifier
                            .fillMaxWidth(0.9f)
                            .padding(10.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {
                            Image(
                                painter = painterResource(id = song.imageRes),
                                contentDescription = null,
                                modifier = Modifier.size(100.dp)
                            )
                            Text(song.title, color = Color.White, fontSize = 16.sp)
                            Text(song.artist, color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }
            }
        } else {
            // 🎧 Reproductor
            ScalingLazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Text(selectedSong!!.title, color = Color.White, fontSize = 18.sp)
                    Text(selectedSong!!.artist, color = Color.LightGray, fontSize = 14.sp)
                }

                item {
                    Image(
                        painter = painterResource(id = selectedSong!!.imageRes),
                        contentDescription = null,
                        modifier = Modifier
                            .size(140.dp)
                            .padding(10.dp)
                    )
                }

                item {
                    Slider(
                        value = currentPosition.toFloat(),
                        onValueChange = {},
                        valueRange = 0f..duration.toFloat(),
                        modifier = Modifier.fillMaxWidth(0.8f)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(0.8f)
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(formatTime(currentPosition), color = Color.White, fontSize = 10.sp)
                        Text(formatTime(duration), color = Color.White, fontSize = 10.sp)
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = {
                            if (selectedIndex > 0) {
                                selectedIndex -= 1
                            }
                        }) {
                            Icon(Icons.Default.SkipPrevious, contentDescription = null, tint = Color.White)
                        }

                        IconButton(onClick = {
                            mediaPlayer?.let {
                                if (isPlaying) {
                                    it.pause()
                                    isPlaying = false
                                } else {
                                    it.start()
                                    isPlaying = true
                                }
                            }
                        }) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(36.dp)
                            )
                        }

                        IconButton(onClick = {
                            if (selectedIndex < songs.lastIndex) {
                                selectedIndex += 1
                            }
                        }) {
                            Icon(Icons.Default.SkipNext, contentDescription = null, tint = Color.White)
                        }
                    }
                }

                item {
                    Text(
                        "Toca para volver",
                        color = Color.Gray,
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(top = 8.dp)
                            .clickable {
                                mediaPlayer?.stop()
                                mediaPlayer?.release()
                                mediaPlayer = null
                                selectedIndex = -1
                                isPlaying = false
                            }
                    )
                }

                item {
                    Text("© 2025 Tu App Pro", fontSize = 10.sp, color = Color.White)
                }
            }
        }
    }
}

fun formatTime(ms: Int): String {
    val totalSecs = ms / 1000
    val mins = totalSecs / 60
    val secs = totalSecs % 60
    return String.format("%02d:%02d", mins, secs)
}
