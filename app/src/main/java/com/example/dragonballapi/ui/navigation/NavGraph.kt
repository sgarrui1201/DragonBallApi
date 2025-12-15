package com.example.dragonballapi.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dragonballapi.ui.common.AppTopBar
import com.example.dragonballapi.ui.main.FirstPageScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { AppTopBar(backStackEntry) }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)

        NavHost(navController = navController, startDestination = Route.FirstPage.route) {

            // Pantalla inicial con botones
            composable(Route.FirstPage.route) {
                FirstPageScreen(navController = navController, modifier = contentModifier)
            }

            // Personajes
            dragonBallListDestination(
                modifier = contentModifier,
                navController = navController
            ) { characterId ->
                navController.navigate(Route.CharacterDetail.createRoute(characterId))
            }

            dragonBallDetailDestination(
                modifier = contentModifier,
                navController = navController
            )

            // Planetas
            planetListDestination( // Corregido: antes llamabas a planetListNavDestination
                modifier = contentModifier,
                navController = navController
            ) { planetId ->
                navController.navigate(Route.PlanetDetail.createRoute(planetId))
            }

            planetDetailDestination( // Corregido: renombrado en route.kt
                modifier = contentModifier,
                navController = navController
            )
        }
    }
}

// ¡IMPORTANTE! He borrado las funciones que tenías aquí abajo
// porque ya están definidas en route.kt. Tenerlas duplicadas causa errores.