package com.example.ceprpido

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CepUiState(
    val isLoading: Boolean = false,
    val cepInfo: CepInfo? = null,
    val error: String? = null
)

class CepViewModel : ViewModel() {
    private val repository = CepRepository()
    
    private val _uiState = MutableStateFlow(CepUiState())
    val uiState: StateFlow<CepUiState> = _uiState.asStateFlow()

    fun searchCep(cep: String) {
        if (cep.length != 8) {
            _uiState.value = CepUiState(error = "CEP deve ter 8 dígitos")
            return
        }

        viewModelScope.launch {
            _uiState.value = CepUiState(isLoading = true, error = null)
            
            repository.getCepInfo(cep)
                .onSuccess { cepInfo ->
                    _uiState.value = CepUiState(cepInfo = cepInfo)
                }
                .onFailure { exception ->
                    _uiState.value = CepUiState(error = "Erro ao buscar CEP: ${exception.message}")
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
} 