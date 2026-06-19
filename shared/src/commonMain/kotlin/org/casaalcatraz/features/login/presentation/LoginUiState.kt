package org.casaalcatraz.features.login.presentation

import org.casaalcatraz.features.login.domain.model.LoginModel

sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    data class Success(val user: LoginModel) : LoginUiState
    data class Error(val message: String) : LoginUiState
}
