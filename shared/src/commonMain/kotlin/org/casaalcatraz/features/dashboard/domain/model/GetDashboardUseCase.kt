package org.casaalcatraz.features.dashboard.domain.model

import org.casaalcatraz.features.dashboard.data.remote.DashboardModel

class GetDashboardUseCase(private val repository: DashboardRepository) {
    suspend operator fun invoke(): Result<DashboardModel> {
        return runCatching { repository.getInfoDashboard() }
    }
}