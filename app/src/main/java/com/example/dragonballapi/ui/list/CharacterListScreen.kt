package com.example.dragonballapi.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import androidx.navigation.NavController


@Composable
fun DragonBallListScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: DragonBallListViewModel = hiltViewModel(),
    onShowDetail: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = modifier.fillMaxSize()) {

        // Botón de volver atrás
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(8.dp)) {
            Text("Volver")
        }

        when (uiState) {
            is ListUiState.Initial -> {}
            is ListUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is ListUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    items((uiState as ListUiState.Success).characters, key = { it.id }) { character ->
                        DragonBallListItemCard(
                            characterId = character.id,
                            name = character.name,
                            artwork = character.artwork,
                            onShowDetail = onShowDetail
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DragonBallListItemCard(
    modifier: Modifier = Modifier,
    characterId: Long,
    name: String,
    artwork: String,
    onShowDetail: (Long) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(128.dp)
            .clickable { onShowDetail(characterId) }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = artwork,
                contentDescription = name,
                modifier = Modifier.size(64.dp),
                contentScale = ContentScale.Fit
            )
            Text(
                text = name,
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}
