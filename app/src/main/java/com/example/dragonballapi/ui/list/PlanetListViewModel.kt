package com.example.dragonballapi.ui.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballapi.data.model.Planet
import com.example.dragonballapi.data.repository.PlanetRepository
import dagger.hilt.android.lifecycle.HiltViewModel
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

    init {
        viewModelScope.launch {
            _uiState.value = PlanetListUiState.Loading
            val planets = repository.readAll()
            _uiState.value = PlanetListUiState.Success(planets.asListItemUiState())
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
    val artwork: String
)

fun Planet.asListItemUiState(): PlanetListItemUiState =
    PlanetListItemUiState(id = id, name = name, artwork = image)

fun List<Planet>.asListItemUiState(): List<PlanetListItemUiState> =
    this.map(Planet::asListItemUiState)
