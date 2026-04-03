package com.example.agendaadmin.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.agendaadmin.ui.AgendaViewModel
import com.example.agendaadmin.ui.screens.ApiSettingsScreen
import com.example.agendaadmin.ui.screens.BranchSelectionScreen
import com.example.agendaadmin.ui.screens.CreateReservationScreen
import com.example.agendaadmin.ui.screens.DailyViewScreen
import com.example.agendaadmin.ui.screens.DashboardScreen
import com.example.agendaadmin.ui.screens.LoginScreen
import com.example.agendaadmin.ui.screens.NonWorkingDaysScreen
import com.example.agendaadmin.ui.screens.ReservationDetailScreen
import com.example.agendaadmin.ui.screens.ReservationListScreen
import com.example.agendaadmin.ui.screens.WeeklyCalendarScreen
import com.example.agendaadmin.ui.screens.WorkScheduleScreen

@Composable
fun AppNavHost(viewModel: AgendaViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = NavRoutes.Login.route) {
        composable(NavRoutes.Login.route) {
            LoginScreen { navController.navigate(NavRoutes.Branch.route) }
        }
        composable(NavRoutes.Branch.route) {
            BranchSelectionScreen(
                current = uiState.selectedBranch,
                onSelect = viewModel::selectBranch,
                onContinue = { navController.navigate(NavRoutes.Dashboard.route) }
            )
        }
        composable(NavRoutes.Dashboard.route) {
            DashboardScreen(
                uiState = uiState,
                onGoWeek = { navController.navigate(NavRoutes.Week.route) },
                onGoDay = { navController.navigate(NavRoutes.Day.route) },
                onGoList = { navController.navigate(NavRoutes.ReservationList.route) },
                onGoNonWorking = { navController.navigate(NavRoutes.NonWorkingDays.route) },
                onGoApiSettings = { navController.navigate(NavRoutes.ApiSettings.route) },
                onGoSchedule = { navController.navigate(NavRoutes.WorkSchedule.route) }
            )
        }
        composable(NavRoutes.Week.route) {
            WeeklyCalendarScreen(uiState = uiState, onToggleView = { navController.navigate(NavRoutes.Day.route) })
        }
        composable(NavRoutes.Day.route) {
            DailyViewScreen(uiState = uiState)
        }
        composable(NavRoutes.ReservationList.route) {
            ReservationListScreen(
                uiState = uiState,
                onSelect = { navController.navigate("reservation/$it") },
                onCreate = { navController.navigate(NavRoutes.ReservationCreate.route) }
            )
        }
        composable(
            route = NavRoutes.ReservationDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStack ->
            ReservationDetailScreen(
                uiState = uiState,
                id = backStack.arguments?.getString("id").orEmpty(),
                onCancel = viewModel::cancelarPrimeraReserva
            )
        }
        composable(NavRoutes.ReservationCreate.route) {
            CreateReservationScreen(onCreate = viewModel::crearReservaManual)
        }
        composable(NavRoutes.WorkSchedule.route) {
            WorkScheduleScreen()
        }
        composable(NavRoutes.NonWorkingDays.route) {
            NonWorkingDaysScreen(onSave = viewModel::registrarNoLaborable)
        }
        composable(NavRoutes.ApiSettings.route) {
            ApiSettingsScreen(
                currentBaseUrl = uiState.config.baseUrl,
                currentToken = uiState.config.jwtToken,
                currentMock = uiState.config.useMockData,
                onSave = viewModel::updateConfig
            )
        }
    }
}
