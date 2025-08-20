package com.gmzy.tucalculadora.presentation

import CaratulaScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.gmzy.tucalculadora.presentation.screens.*
import com.gmzy.tucalculadora.presentation.theme.*
import com.gmzy.tureproductor.FullMusicPlayerScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "caratula") {

        // 📄 Carátula
        composable("caratula") {
            CaratulaScreen(navController)
        }

        // 🧭 MENÚ PRINCIPAL
        composable("menu") {
            MenuScreen(onNavigate = { route ->
                navController.navigate(route)
            })
        }

        // 🔢 Calculadora
        composable("calculadora") {
            CalculadoraScreen(onNavigateToCronometro = {
                navController.navigate("cronometro")
            })
        }

        // ⏱️ Cronómetro
        composable("cronometro") {
            CronometroScreen(
                onNavigateBack = { navController.navigate("menu") },
                onNavigateToGame = { navController.navigate("nanobot_game") }
            )
        }

        // 🎮 Juego
        composable("nanobot_game") {
            NanoBotGame(navController)
        }

        // 💀 Game Over
        composable(
            route = "gameover/{score}",
            arguments = listOf(navArgument("score") { type = NavType.IntType })
        ) { backStackEntry ->
            val score = backStackEntry.arguments?.getInt("score") ?: 0
            GameOverScreen(navController = navController, score = score)
        }

        // 🎵 Pantallas adicionales
        composable("musica") { FullMusicPlayerScreen() }

        composable("mensaje") {
            MensajeScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToRelojAnalogico = { navController.navigate("reloj") }
            )
        }

        // ✅ SOLO UNA RUTA PARA RELOJ
        composable("reloj") {
            RelojAnalogoScreen(
                onNavigateToResumen = { navController.navigate("resumen") }
            )
        }

        composable("actividad") {
            ActividadSemanaScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToMensaje = { navController.navigate("mensaje") }
            )
        }

        composable("yoga") { YogaScreen() }
        composable("ritmo") { RitmoCarreraScreen() }
        composable("resumen") { ResumenEntrenamientoScreen() }
        composable("estadistica") { EstadisticaScreen() }
        composable("conexion") { ConexionDispositivoScreen() }
        composable("pasos") { PasosScreen() }
    }
}
