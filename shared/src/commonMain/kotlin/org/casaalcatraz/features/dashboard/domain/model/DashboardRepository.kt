package org.casaalcatraz.features.dashboard.domain.model

import org.casaalcatraz.features.dashboard.data.remote.DashboardModel

interface DashboardRepository {
    suspend fun getInfoDashboard(): DashboardModel
}