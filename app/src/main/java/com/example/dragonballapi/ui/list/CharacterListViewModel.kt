package com.example.dragonballapi.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.repository.DragonBallRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DragonBallListViewModel @Inject constructor(
    private val repository: DragonBallRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Initial)
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    // Variable CRÍTICA: Controla la tarea actual para poder cancelarla
    private var currentJob: Job? = null

    private var isFilteringFavorites = false

    init {
        loadAll()
    }

    fun loadAll() {
        isFilteringFavorites = false
        // 1. Cancelamos lo que se estuviera haciendo antes (búsqueda o favoritos)
        currentJob?.cancel()

        // 2. Iniciamos la nueva tarea y la guardamos en currentJob
        currentJob = viewModelScope.launch {
            _uiState.value = ListUiState.Loading
            repository.observeAll().collect { characters ->
                if (characters.isNotEmpty()) {
                    _uiState.value = ListUiState.Success(characters.asListItemUiState())
                }
            }
        }
    }

    fun onSearch(query: String) {
        if (query.isBlank()) {
            loadAll()
            return
        }

        currentJob?.cancel() // Cancelamos anterior

        currentJob = viewModelScope.launch {
            repository.search(query).collect { results ->
                _uiState.value = ListUiState.Success(results.asListItemUiState())
            }
        }
    }

    fun onToggleFilterFavorites() {
        isFilteringFavorites = !isFilteringFavorites

        currentJob?.cancel() // <--- AQUÍ ESTÁ LA CLAVE DEL ARREGLO

        currentJob = viewModelScope.launch {
            if (isFilteringFavorites) {
                repository.observeFavorites().collect { results ->
                    _uiState.value = ListUiState.Success(results.asListItemUiState())
                }
            } else {
                // Al volver a "Todos", volvemos a observar la base de datos completa
                repository.observeAll().collect { characters ->
                    _uiState.value = ListUiState.Success(characters.asListItemUiState())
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
            val character = repository.readOne(id)
            if (character != null) {
                repository.toggleFavorite(character)
            }
        }
    }
}

// ... (El resto de clases sealed y data classes se quedan igual que antes)
sealed class ListUiState {
    object Initial : ListUiState()
    object Loading : ListUiState()
    data class Success(val characters: List<ListItemUiState>) : ListUiState()
}

data class ListItemUiState(
    val id: Long,
    val name: String,
    val artwork: String,
    val isFavorite: Boolean
)

fun Character.asListItemUiState(): ListItemUiState =
    ListItemUiState(id = id, name = name, artwork = image, isFavorite = isFavorite)

fun List<Character>.asListItemUiState(): List<ListItemUiState> =
    this.map(Character::asListItemUiState)