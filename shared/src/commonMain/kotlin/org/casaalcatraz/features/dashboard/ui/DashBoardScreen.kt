package org.casaalcatraz.features.dashboard.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import casaalcatraz.shared.generated.resources.Res
import casaalcatraz.shared.generated.resources.logo
import org.casaalcatraz.core.ui.components.NoInternetView
import org.casaalcatraz.core.utils.toCurrencyFormat
import org.casaalcatraz.features.dashboard.data.remote.DashboardModel
import org.casaalcatraz.features.dashboard.data.remote.EstadoModel
import org.casaalcatraz.features.dashboard.data.remote.FinanzasModel
import org.casaalcatraz.features.dashboard.data.remote.HistoricoModel
import org.casaalcatraz.features.dashboard.data.remote.PlataformaModel
import org.casaalcatraz.features.dashboard.domain.model.DashboardData
import org.casaalcatraz.features.dashboard.domain.model.EstadoItem
import org.casaalcatraz.features.dashboard.domain.model.Finanzas
import org.casaalcatraz.features.dashboard.domain.model.Historico
import org.casaalcatraz.features.dashboard.domain.model.PlataformaItem
import org.casaalcatraz.features.dashboard.presentation.DashboardState
import org.casaalcatraz.features.dashboard.presentation.DashboardViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    dashboardData: DashboardModel,
    isRefreshing: Boolean,
    modifier: Modifier = Modifier,
    onRefresh: () -> Unit,
) {

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Panel de Control",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            FinanzasSection(finanzas = dashboardData.finanzas)
            HistoricoSection(historico = dashboardData.historico)
            PlataformasSection(plataformas = dashboardData.plataformas)
            EstadosSection(estados = dashboardData.estados)
        }
    }
}

@Composable
fun FinanzasSection(finanzas: FinanzasModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Resumen Financiero",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            DashboardRow(label = "Total Bruto", value = "${finanzas.totalBruto.toCurrencyFormat()}")
            DashboardRow(
                label = "Comisiones",
                value = "-${finanzas.totalComisiones.toCurrencyFormat()}",
                color = MaterialTheme.colorScheme.error
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            DashboardRow(
                label = "Neto Ganado",
                value = "${finanzas.totalNetoGanado.toCurrencyFormat()}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun HistoricoSection(historico: HistoricoModel) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Estadísticas Históricas",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            DashboardRow(label = "Total Reservas", value = "${historico.totalReservasHistoricas}")
            DashboardRow(label = "Días Reservados", value = "${historico.totalDiasReservados}")
            DashboardRow(
                label = "Huéspedes Recibidos",
                value = "${historico.totalHuespedesRecibidos}"
            )
            DashboardRow(
                label = "Promedio Días / Reserva",
                value = "${historico.promedioDiasPorReserva} días"
            )
        }
    }
}

@Composable
fun PlataformasSection(plataformas: List<PlataformaModel>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Rendimiento por Plataforma",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        plataformas.forEach { item ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(item.plataforma.trim(), fontWeight = FontWeight.SemiBold)
                        Text(
                            "${item.cantidadReservaciones} reservaciones",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Text(
                        "${item.totalDineroGenerado.toCurrencyFormat()}",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }
    }
}

@Composable
fun EstadosSection(estados: List<EstadoModel>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "Estado de Reservas",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            estados.forEach { item ->
                DashboardRow(label = item.estado, value = "${item.cantidad}")
            }
        }
    }
}

@Composable
fun DashboardRow(
    label: String,
    value: String,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyMedium,
    fontWeight: FontWeight? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = style)
        Text(value, color = color, style = style, fontWeight = fontWeight)
    }
}
