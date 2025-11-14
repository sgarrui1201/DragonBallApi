package com.example.dragonballapi.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dragonballapi.ui.common.AppTopBar
import com.example.dragonballapi.ui.detail.DragonBallDetailScreen
import com.example.dragonballapi.ui.detail.PlanetDetailScreen
import com.example.dragonballapi.ui.list.DragonBallListScreen
import com.example.dragonballapi.ui.list.PlanetListScreen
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
            dragonBallListDestination(contentModifier,navController) { characterId ->
                navController.navigate(Route.CharacterDetail.createRoute(characterId))
            }
            dragonBallDetailDestination(contentModifier, navController)

            // Planetas
            planetListNavDestination(contentModifier,navController) { planetId ->
                navController.navigate(Route.PlanetDetail.createRoute(planetId))
            }
            planetDetailNavDestination(contentModifier, navController)
        }
    }
}


fun NavGraphBuilder.dragonBallListNavDestination(
    modifier: Modifier = Modifier,
    navController: NavController,
    onNavigateToDetails: (Long) -> Unit
) {
    composable(Route.CharacterList.route) {
        DragonBallListScreen(
            navController = navController,
            modifier = modifier,
            onShowDetail = onNavigateToDetails
        )
    }
}
fun NavGraphBuilder.planetListNavDestination(
    modifier: Modifier = Modifier,
    navController: NavController,
    onNavigateToDetails: (Long) -> Unit
) {
    composable(Route.PlanetList.route) {
        PlanetListScreen(
            navController = navController,
            modifier = modifier,
            onShowDetail = onNavigateToDetails
        )
    }
}
