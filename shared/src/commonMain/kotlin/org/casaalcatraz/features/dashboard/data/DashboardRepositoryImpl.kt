package org.casaalcatraz.features.dashboard.data.remote


import org.casaalcatraz.features.dashboard.domain.model.DashboardRepository

class DashboardRepositoryImpl(
    private val api: DashboardApiService
) : DashboardRepository {

    override suspend fun getInfoDashboard(): DashboardModel {
        // En lugar de usar .toDomain(), extraemos directamente la propiedad 'data'
        // que contiene el DashboardModel dentro de tu DashboardInfoResponse
        val response = api.getDashboard()
        return response.data
    }
}