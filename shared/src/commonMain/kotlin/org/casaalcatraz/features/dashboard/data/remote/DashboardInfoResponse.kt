package org.casaalcatraz.features.dashboard.data.remote

import kotlinx.serialization.Serializable


@Serializable
data class DashboardInfoResponse(
    val success: Boolean,
    val data: DashboardModel
)

@Serializable
data class DashboardModel(
    val finanzas: FinanzasModel,
    val plataformas: List<PlataformaModel>,
    val historico: HistoricoModel,
    val estados: List<EstadoModel>
    // Ignoramos topClientes automáticamente aquí al no declararlo
)

@Serializable
data class FinanzasModel(
    val totalBruto: Double,
    val totalComisiones: Double,
    val totalNetoGanado: Double
)

@Serializable
data class PlataformaModel(
    val plataforma: String,
    val cantidadReservaciones: Int,
    val totalDineroGenerado: Double
)

@Serializable
data class HistoricoModel(
    val totalReservasHistoricas: Int,
    val totalDiasReservados: Int,
    val totalHuespedesRecibidos: Int,
    val promedioDiasPorReserva: Int
)

@Serializable
data class EstadoModel(
    val estado: String,
    val cantidad: Int
)