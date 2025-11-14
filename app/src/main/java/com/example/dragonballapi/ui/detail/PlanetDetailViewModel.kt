package com.example.dragonballapi.ui.detail

import androidx.lifecycle.SavedStateHandle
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

// Estado UI que contiene todos los datos del planeta
data class PlanetDetailUiState(
    val name: String = "",
    val artwork: String = "",
    val isDestroyed: Boolean = false,
    val description: String = ""
)

@HiltViewModel
class PlanetDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: PlanetRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlanetDetailUiState())
    val uiState: StateFlow<PlanetDetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val id = savedStateHandle.get<Long>("planetId") ?: return@launch
            val planet = repository.readOne(id)
            planet?.let {
                _uiState.value = it.toDetailUiState()
            }
        }
    }
}

// Mapeo del modelo Planet al estado UI
fun Planet.toDetailUiState(): PlanetDetailUiState = PlanetDetailUiState(
    name = this.name,
    artwork = this.image,
    isDestroyed = this.isDestroyed,
    description = this.description ?: ""
)
