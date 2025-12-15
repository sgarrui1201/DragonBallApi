package com.example.dragonballapi.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import androidx.navigation.NavController

@Composable
fun PlanetListScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: PlanetListViewModel = hiltViewModel(),
    onShowDetail: (Long) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var isFilterActive by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize()) {

        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = { navController.popBackStack() }) { Text("<") }

            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    viewModel.onSearch(it)
                },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Buscar planeta...") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = {
                            searchQuery = ""
                            viewModel.onSearch("")
                        }) { Icon(Icons.Default.Close, null) }
                    }
                },
                singleLine = true
            )

            FilledTonalIconButton(
                onClick = {
                    isFilterActive = !isFilterActive
                    viewModel.onToggleFilterFavorites()
                },
                colors = IconButtonDefaults.filledTonalIconButtonColors(
                    containerColor = if (isFilterActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Icon(
                    Icons.Default.Star,
                    null,
                    tint = if (isFilterActive) Color.Yellow else Color.Gray
                )
            }
        }

        when (uiState) {
            is PlanetListUiState.Initial -> {}
            is PlanetListUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is PlanetListUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    items((uiState as PlanetListUiState.Success).planets, key = { it.id }) { planet ->
                        PlanetListItemCard(
                            planetId = planet.id,
                            name = planet.name,
                            artwork = planet.artwork,
                            isFavorite = planet.isFavorite,
                            onShowDetail = onShowDetail,
                            onDelete = { viewModel.onDelete(it) },
                            onFavorite = { id -> viewModel.onToggleFavorite(id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PlanetListItemCard(
    modifier: Modifier = Modifier,
    planetId: Long,
    name: String,
    artwork: String,
    isFavorite: Boolean,
    onShowDetail: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    onFavorite: (Long) -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(128.dp)
            .clickable { onShowDetail(planetId) }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxSize().padding(8.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = artwork,
                    contentDescription = name,
                    modifier = Modifier.size(64.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = name, style = MaterialTheme.typography.headlineSmall)
            }
            Row {
                IconButton(onClick = { onFavorite(planetId) }) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Favorito",
                        tint = if (isFavorite) Color.Red else Color.Gray
                    )
                }
                IconButton(onClick = { onDelete(planetId) }) {
                    Icon(Icons.Default.Delete, "Eliminar", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}