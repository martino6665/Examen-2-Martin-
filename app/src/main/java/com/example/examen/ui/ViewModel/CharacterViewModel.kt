package com.example.examen.ui.ViewModel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen.data.Character
import com.example.examen.data.RetrofitClient
import kotlinx.coroutines.launch

sealed interface CharacterUiState {
    object Loading : CharacterUiState
    data class Success(val characters: List<Character>) : CharacterUiState
    data class Error(val message: String) : CharacterUiState
}

class CharacterViewModel : ViewModel() {

    private val _uiState = mutableStateOf<CharacterUiState>(CharacterUiState.Loading)
    val uiState: State<CharacterUiState> = _uiState

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        viewModelScope.launch {
            _uiState.value = CharacterUiState.Loading
            try {
                val response = RetrofitClient.apiService.getCharacters()
                _uiState.value = CharacterUiState.Success(response)
            } catch (e: Exception) {
                _uiState.value = CharacterUiState.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }
}