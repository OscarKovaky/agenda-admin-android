package com.example.agendaadmin.core.config

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ConfigRepository {
    private val configState = MutableStateFlow(AppConfig())

    fun observeConfig(): StateFlow<AppConfig> = configState.asStateFlow()

    fun updateConfig(newConfig: AppConfig) {
        configState.value = newConfig
    }

    fun currentConfig(): AppConfig = configState.value
}
