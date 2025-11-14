package com.example.dragonballapi.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil3.compose.AsyncImage
@Composable
fun DragonBallDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: DragonBallDetailViewModel = hiltViewModel(),
    navController: NavController? = null
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DragonBallDetailScreen(
        modifier = modifier,
        name = uiState.name,
        artwork = uiState.artwork,
        ki = uiState.ki,
        maxKi = uiState.maxKi,
        race = uiState.race,
        gender = uiState.gender,
        affiliation = uiState.affiliation,
        description = uiState.description,
        onBackClick = { navController?.popBackStack() }
    )
}

@Composable
fun DragonBallDetailScreen(
    modifier: Modifier = Modifier,
    name: String,
    artwork: String,
    ki: String,
    maxKi: String,
    race: String,
    gender: String,
    affiliation: String,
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
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        AsyncImage(
            model = artwork,
            contentDescription = name,
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Ki: $ki")
        Text("Max Ki: $maxKi")
        Text("Raza: $race")
        Text("Género: $gender")
        Text("Afiliación: $affiliation")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Descripción: $description")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onBackClick) {
            Text("Volver atrás")
        }
    }
}
