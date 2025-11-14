package com.example.dragonballapi.ui.navigation

import androidx.compose.ui.Modifier
import androidx.navigation.navArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.NavType
import com.example.dragonballapi.ui.detail.DragonBallDetailScreen
import com.example.dragonballapi.ui.detail.PlanetDetailScreen
import com.example.dragonballapi.ui.list.DragonBallListScreen
import com.example.dragonballapi.ui.list.PlanetListScreen
import com.example.dragonballapi.ui.main.FirstPageScreen

sealed class Route(val route: String) {
    object FirstPage : Route("first_page")

    // Personajes
    object CharacterList : Route("character_list")
    object CharacterDetail : Route("character_detail/{characterId}") {
        fun createRoute(id: Long) = "character_detail/$id"
    }

    // Planetas
    object PlanetList : Route("planet_list")
    object PlanetDetail : Route("planet_detail/{planetId}") {
        fun createRoute(id: Long) = "planet_detail/$id"
    }
}

// Personajes
fun NavGraphBuilder.dragonBallListDestination(
    modifier: Modifier = Modifier,
    navController: NavController, // ✅ ahora sí se recibe
    onNavigateToDetails: (Long) -> Unit
) {
    composable(Route.CharacterList.route) {
        DragonBallListScreen(
            navController = navController, // ✅ se pasa correctamente
            modifier = modifier,
            onShowDetail = onNavigateToDetails
        )
    }
}

fun NavGraphBuilder.dragonBallDetailDestination(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    composable(
        route = Route.CharacterDetail.route,
        arguments = listOf(navArgument("characterId") { type = NavType.LongType })
    ) {
        DragonBallDetailScreen(modifier = modifier, navController = navController)
    }
}

// Planetas
fun NavGraphBuilder.planetListDestination(
    modifier: Modifier = Modifier,
    navController: NavController, // ✅ se agrega navController
    onNavigateToDetails: (Long) -> Unit
) {
    composable(Route.PlanetList.route) {
        PlanetListScreen(
            navController = navController, // ✅ se pasa correctamente
            modifier = modifier,
            onShowDetail = onNavigateToDetails
        )
    }
}

fun NavGraphBuilder.planetDetailNavDestination(
    modifier: Modifier = Modifier,
    navController: NavController
) {
    composable(
        route = Route.PlanetDetail.route,
        arguments = listOf(navArgument("planetId") { type = NavType.LongType })
    ) {
        PlanetDetailScreen(modifier = modifier, navController = navController)
    }
}
