package com.example.dragonballapi.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage

@Composable
fun PlanetDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: PlanetDetailViewModel = hiltViewModel(),
    navController: NavController? = null
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    PlanetDetailScreen(
        modifier = modifier,
        name = uiState.name,
        artwork = uiState.artwork,
        isDestroyed = uiState.isDestroyed,
        description = uiState.description,
        onBackClick = { navController?.popBackStack() }
    )
}

@Composable
fun PlanetDetailScreen(
    modifier: Modifier = Modifier,
    name: String,
    artwork: String,
    isDestroyed: Boolean,
    description: String,
    onBackClick: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        AsyncImage(
            model = artwork,
            contentDescription = name,
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Destruido: ${if (isDestroyed) "Sí" else "No"}")
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = description)

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onBackClick) {
            Text("Volver atrás")
        }
    }
}
