package org.casaalcatraz.core.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.casaalcatraz.features.dashboard.ui.DashboardScreen
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.casaalcatraz.features.dashboard.presentation.DashboardState
import org.casaalcatraz.features.dashboard.presentation.DashboardViewModel
import org.casaalcatraz.features.login.presentation.LoginViewModel
import org.casaalcatraz.features.login.ui.LoginScreen
import org.koin.compose.viewmodel.koinViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue


@Composable
fun NavigationWrapper() {
    val mainNavController = rememberNavController()

    // Inyectamos el ViewModel de Login usando Koin
    val loginViewModel: LoginViewModel = koinViewModel()
    val uiState by loginViewModel.uiState.collectAsStateWithLifecycle()

    // 💡 Supongamos que guardas si el usuario está logueado en un estado local o de sesión.
    val isLoggedIn = false // TODO: Aquí debes conectar la verificación real de tu Token/Sesión

    NavHost(
        navController = mainNavController,
        startDestination = if (isLoggedIn) Routes.Home.route else Routes.Login.route
    ) {
        // Pantalla de Login
        composable(route = Routes.Login.route) {
            LoginScreen(
                viewModel = loginViewModel,
                onLoginSuccess = { loginModel ->
                    // Al iniciar sesión con éxito, navegamos al Home limpiando el historial
                    mainNavController.navigate(Routes.Home.route) {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Pantalla del Dashboard (Home)
        composable(route = Routes.Home.route) {
            // 1. Inyectamos el ViewModel del Dashboard usando Koin
            val dashboardViewModel: DashboardViewModel = koinViewModel()
            val dashboardState = dashboardViewModel.state.collectAsStateWithLifecycle()

            // 2. Evaluamos el estado actual del flujo de datos
            when (val currentState = dashboardState.value) {
                is DashboardState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is DashboardState.Success -> {
                    // Pasamos el modelo al DashboardScreen
                    DashboardScreen(
                        dashboardData = currentState.data,
                        isRefreshing = false, // Es false porque si estamos en Success ya terminó de cargar
                        onRefresh = { dashboardViewModel.fetchDashboard() })
                }

                is DashboardState.Error -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Error al cargar datos: ${currentState.message}",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
    }
}
