package org.casaalcatraz.features.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.casaalcatraz.features.login.domain.model.IniciarSesionUseCase

class LoginViewModel(
    private val iniciarSesionUseCase: IniciarSesionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onLoginClick(username: String, password: String) { // Recibe ambos parámetros
        viewModelScope.launch {
            _uiState.value = LoginUiState.Loading

            val resultado = iniciarSesionUseCase(username, password)

            resultado.onSuccess { loginModel ->
                _uiState.value = LoginUiState.Success(loginModel)
            }.onFailure { error ->
                _uiState.value = LoginUiState.Error(error.message ?: "Error desconocido")
            }
        }
    }
}
