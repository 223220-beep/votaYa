package com.votaya.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.votaya.app.features.auth.presentation.screens.LoginScreen
import com.votaya.app.features.auth.presentation.screens.RegisterScreen
import com.votaya.app.features.auth.presentation.viewmodels.AuthViewModel
// Import temporal para evitar errores si HomeScreen aún lo pide
// import com.votaya.app.features.poll.presentation.screens.HomeScreen 

@Composable
fun VotaYaNavGraph() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.uiState.collectAsState()

    val startDestination = if (authState.token != null) "home" else Routes.Login.route

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Routes.Login.route) {
            LoginScreen(
                onNavigateToRegister = { navController.navigate(Routes.Register.route) },
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.Register.route) {
            RegisterScreen(
                onNavigateToLogin = { navController.popBackStack() },
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo(Routes.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // Definimos la ruta home de forma básica para la rama de Auth
        composable("home") {
            // Aquí iría la HomeScreen normal, pero sin las funciones de poll por ahora
            androidx.compose.material3.Text("Bienvenido (Módulo de Auth Completado)")
        }
    }
}
