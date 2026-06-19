package org.casaalcatraz.features.dashboard.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class DashboardApiService(private val client: HttpClient) {
    suspend fun getDashboard(): DashboardInfoResponse {
        // CORREGIDO: Se añade de forma explícita <DashboardInfoResponse> a .body()
        return client.get("resumen/dashboard").body<DashboardInfoResponse>()
    }
}