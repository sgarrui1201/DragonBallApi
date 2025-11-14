package com.example.dragonballapi.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dragonballapi.data.model.Character
import com.example.dragonballapi.data.repository.DragonBallRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Estado UI que contiene todos los datos del personaje
data class DetailUiState(
    val name: String = "",
    val artwork: String = "",
    val ki: String = "",
    val maxKi: String = "",
    val race: String = "",
    val gender: String = "",
    val description: String = "",
    val affiliation: String = ""
)

@HiltViewModel
class DragonBallDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: DragonBallRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            // Obtenemos el id del personaje desde el SavedStateHandle
            val id = savedStateHandle.get<Long>("characterId") ?: return@launch
            val character = repository.readOne(id)
            // Si existe el personaje, actualizamos el estado UI
            character?.let {
                _uiState.value = it.toDetailUiState()
            }
        }
    }
}

// Mapeo del modelo Character al estado UI
fun Character.toDetailUiState(): DetailUiState = DetailUiState(
    name = this.name,
    artwork = this.image,
    ki = this.ki ?: "",
    maxKi = this.maxKi ?: "",
    race = this.race ?: "",
    gender = this.gender ?: "",
    description = this.description ?: "",
    affiliation = this.affiliation ?: ""
)
