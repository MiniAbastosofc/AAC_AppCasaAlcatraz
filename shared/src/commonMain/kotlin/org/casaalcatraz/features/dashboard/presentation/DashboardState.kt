package org.casaalcatraz.features.dashboard.presentation

import org.casaalcatraz.features.dashboard.data.remote.DashboardModel


sealed interface DashboardState {
    object Loading : DashboardState
    data class Success(val data: DashboardModel) : DashboardState
    data class Error(val message: String) : DashboardState
}