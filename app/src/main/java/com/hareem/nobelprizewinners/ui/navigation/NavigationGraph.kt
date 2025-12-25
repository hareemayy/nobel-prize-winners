package com.hareem.nobelprizewinners.ui.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.hareem.nobelprizewinners.ui.screens.LaureateDetailScreen
import com.hareem.nobelprizewinners.ui.screens.LaureatesListScreen
import com.hareem.nobelprizewinners.ui.screens.LoginScreen
import com.hareem.nobelprizewinners.ui.viewmodel.NobelViewModel
import kotlinx.coroutines.launch

@Composable
fun NavigationGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: NobelViewModel = viewModel()
) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val startDestination = if (isLoggedIn) Screen.LaureatesList.route else Screen.Login.route
    
    // Navigate to appropriate screen based on login state
    LaunchedEffect(isLoggedIn) {
        if (!isLoggedIn && navController.currentDestination?.route != Screen.Login.route) {
            navController.navigate(Screen.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { username ->
                    viewModel.login(username)
                    navController.navigate(Screen.LaureatesList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.LaureatesList.route) {
            val uiState by viewModel.uiState.collectAsState()
            val laureates by viewModel.laureates.collectAsState()
            val searchQuery by viewModel.searchQuery.collectAsState()
            val currentTheme by viewModel.currentTheme.collectAsState()
            
            LaureatesListScreen(
                uiState = uiState,
                laureates = laureates,
                searchQuery = searchQuery,
                currentTheme = currentTheme,
                onSearchQueryChange = { viewModel.searchLaureates(it) },
                onThemeChange = { viewModel.changeTheme(it) },
                onRefresh = { viewModel.fetchLaureates() },
                onLogout = {
                    viewModel.logout()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onLaureateClick = { laureate ->
                    navController.navigate(Screen.LaureateDetail.createRoute(laureate.id))
                },
                onLaureateDelete = { laureate ->
                    viewModel.deleteLaureate(laureate)
                }
            )
        }
        
        composable(
            route = Screen.LaureateDetail.route,
            arguments = listOf(
                navArgument("laureateId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val laureateId = backStackEntry.arguments?.getString("laureateId") ?: return@composable
            val laureates by viewModel.laureates.collectAsState()
            val laureate = laureates.find { it.id == laureateId }
            
            if (laureate != null) {
                LaureateDetailScreen(
                    laureate = laureate,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
