package com.example.agendaadmin.navigation

sealed class NavRoutes(val route: String) {
    data object Login : NavRoutes("login")
    data object Branch : NavRoutes("branch")
    data object Dashboard : NavRoutes("dashboard")
    data object Week : NavRoutes("week")
    data object Day : NavRoutes("day")
    data object ReservationList : NavRoutes("reservations")
    data object ReservationDetail : NavRoutes("reservation/{id}")
    data object ReservationCreate : NavRoutes("reservation-create")
    data object WorkSchedule : NavRoutes("work-schedule")
    data object NonWorkingDays : NavRoutes("non-working-days")
    data object ApiSettings : NavRoutes("api-settings")
}
