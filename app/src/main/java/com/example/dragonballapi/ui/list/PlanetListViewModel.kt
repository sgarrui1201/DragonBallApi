package com.example.dragonballapi.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballapi.data.model.Planet
import com.example.dragonballapi.data.repository.PlanetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlanetListViewModel @Inject constructor(
    private val repository: PlanetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<PlanetListUiState>(PlanetListUiState.Initial)
    val uiState: StateFlow<PlanetListUiState> = _uiState.asStateFlow()

    // Variable CRÍTICA para evitar crashes
    private var currentJob: Job? = null

    private var searchJob: Job? = null
    private var isFilteringFavorites = false

    init {
        loadAll()
    }

    fun loadAll() {
        isFilteringFavorites = false
        // Cancelamos tareas anteriores
        currentJob?.cancel()

        currentJob = viewModelScope.launch {
            _uiState.value = PlanetListUiState.Loading
            repository.observeAll().collect { planets ->
                if (planets.isNotEmpty()) {
                    _uiState.value = PlanetListUiState.Success(planets.asListItemUiState())
                }
            }
        }
    }

    fun onSearch(query: String) {
        if (query.isBlank()) {
            loadAll()
            return
        }

        // Cancelamos tareas anteriores
        currentJob?.cancel()
        searchJob?.cancel()

        currentJob = viewModelScope.launch {
            repository.search(query).collect { results ->
                _uiState.value = PlanetListUiState.Success(results.asListItemUiState())
            }
        }
    }

    fun onToggleFilterFavorites() {
        isFilteringFavorites = !isFilteringFavorites

        // Cancelamos la tarea anterior para evitar el conflicto
        currentJob?.cancel()

        currentJob = viewModelScope.launch {
            if (isFilteringFavorites) {
                repository.observeFavorites().collect { results ->
                    _uiState.value = PlanetListUiState.Success(results.asListItemUiState())
                }
            } else {
                // Volver a cargar todos
                repository.observeAll().collect { planets ->
                    _uiState.value = PlanetListUiState.Success(planets.asListItemUiState())
                }
            }
        }
    }

    fun onDelete(id: Long) {
        viewModelScope.launch {
            repository.delete(id)
        }
    }

    fun onToggleFavorite(id: Long) {
        viewModelScope.launch {
            val planet = repository.readOne(id)
            if (planet != null) {
                repository.toggleFavorite(planet)
            }
        }
    }
}

sealed class PlanetListUiState {
    object Initial : PlanetListUiState()
    object Loading : PlanetListUiState()
    data class Success(val planets: List<PlanetListItemUiState>) : PlanetListUiState()
}

data class PlanetListItemUiState(
    val id: Long,
    val name: String,
    val artwork: String,
    val isFavorite: Boolean
)

fun Planet.asListItemUiState(): PlanetListItemUiState =
    PlanetListItemUiState(id = id, name = name, artwork = image, isFavorite = isFavorite)

fun List<Planet>.asListItemUiState(): List<PlanetListItemUiState> =
    this.map(Planet::asListItemUiState)