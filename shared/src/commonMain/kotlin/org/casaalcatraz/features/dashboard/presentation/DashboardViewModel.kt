package org.casaalcatraz.features.dashboard.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.casaalcatraz.features.dashboard.domain.model.GetDashboardUseCase
import kotlin.onSuccess

class DashboardViewModel(private val getDashboardUseCase: GetDashboardUseCase) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Loading)
    val state: StateFlow<DashboardState> = _state

    init {
        fetchDashboard()
    }

    fun fetchDashboard() {
        viewModelScope.launch {
            _state.value = DashboardState.Loading
            getDashboardUseCase()
                .onSuccess { data -> _state.value = DashboardState.Success(data) }
                .onFailure { error ->
                    _state.value = DashboardState.Error(error.message ?: "Error de conexión")
                }
        }
    }
}