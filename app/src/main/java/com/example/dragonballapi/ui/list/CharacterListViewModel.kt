package com.example.dragonballapi.ui.list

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

@HiltViewModel
class DragonBallListViewModel @Inject constructor(
    private val repository: DragonBallRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<ListUiState>(ListUiState.Initial)
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = ListUiState.Loading
            val characters = repository.readAll()
            _uiState.value = ListUiState.Success(characters.asListItemUiState())
        }
    }
}

sealed class ListUiState {
    object Initial : ListUiState()
    object Loading : ListUiState()
    data class Success(val characters: List<ListItemUiState>) : ListUiState()
}

data class ListItemUiState(
    val id: Long,
    val name: String,
    val artwork: String
)

fun Character.asListItemUiState(): ListItemUiState =
    ListItemUiState(id = id, name = name, artwork = image)

fun List<Character>.asListItemUiState(): List<ListItemUiState> =
    this.map(Character::asListItemUiState)