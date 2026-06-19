package org.casaalcatraz.core.ui.navigation

sealed class Routes(val route: String) {
    data object Home : Routes("home")
    data object Login : Routes(route = "login")
}