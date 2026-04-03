package com.example.agendaadmin.core.config

data class AppConfig(
    val baseUrl: String = "https://demo.api/",
    val jwtToken: String = "",
    val useMockData: Boolean = true
)
