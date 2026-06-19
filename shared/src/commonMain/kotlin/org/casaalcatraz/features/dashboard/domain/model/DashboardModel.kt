package org.casaalcatraz.features.dashboard.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class DashboardRootResponse(
    val success: Boolean,
    val data: DashboardData
)

@Serializable
data class DashboardData(
    val finanzas: Finanzas,
    val plataformas: List<PlataformaItem>,
    val historico: Historico,
    val estados: List<EstadoItem>
    // Se omite 'topClientes' para no procesar datos innecesarios
)

@Serializable
data class Finanzas(
    val totalBruto: Double,
    val totalComisiones: Double,
    val totalNetoGanado: Double
)

@Serializable
data class PlataformaItem(
    val plataforma: String,
    val cantidadReservaciones: Int,
    val totalDineroGenerado: Double
)

@Serializable
data class Historico(
    val totalReservasHistoricas: Int,
    val totalDiasReservados: Int,
    val totalHuespedesRecibidos: Int,
    val promedioDiasPorReserva: Int
)

@Serializable
data class EstadoItem(
    val estado: String,
    val cantidad: Int
)
