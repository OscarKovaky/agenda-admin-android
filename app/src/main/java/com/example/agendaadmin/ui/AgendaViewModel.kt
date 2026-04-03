package com.example.agendaadmin.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.agendaadmin.core.config.AppConfig
import com.example.agendaadmin.core.config.ConfigRepository
import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.domain.model.DisponibilidadSlot
import com.example.agendaadmin.domain.model.EstadoSlot
import com.example.agendaadmin.domain.model.Reserva
import com.example.agendaadmin.domain.repository.AgendaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AgendaUiState(
    val selectedBranch: String = "Casa Central",
    val reservas: List<Reserva> = emptyList(),
    val disponibilidad: List<DisponibilidadSlot> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null,
    val config: AppConfig = AppConfig()
)

class AgendaViewModel(
    private val repository: AgendaRepository,
    private val configRepository: ConfigRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AgendaUiState(config = configRepository.currentConfig()))
    val uiState: StateFlow<AgendaUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun selectBranch(branch: String) {
        _uiState.value = _uiState.value.copy(selectedBranch = branch)
    }

    fun refresh(desde: String = "2026-04-06", hasta: String = "2026-04-12") {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(loading = true, error = null)
            runCatching {
                val reservas = repository.consultarReservas(desde, hasta)
                val disponibilidad = repository.consultarDisponibilidad(desde, hasta)
                _uiState.value = _uiState.value.copy(
                    reservas = reservas,
                    disponibilidad = disponibilidad,
                    loading = false
                )
            }.getOrElse {
                _uiState.value = _uiState.value.copy(
                    loading = false,
                    error = it.message ?: "Error inesperado"
                )
            }
        }
    }

    fun crearReservaManual() {
        viewModelScope.launch {
            repository.crearReserva(
                ReservaDto(
                    id = System.currentTimeMillis().toString(),
                    clienteNombre = "Reserva Manual",
                    servicioId = "srv1",
                    recursoId = "rec1",
                    inicio = "2026-04-07T10:00",
                    fin = "2026-04-07T10:30",
                    estado = "pendiente"
                )
            )
            refresh()
        }
    }

    fun cancelarPrimeraReserva() {
        viewModelScope.launch {
            _uiState.value.reservas.firstOrNull()?.let { repository.cancelarReserva(it.id) }
            refresh()
        }
    }

    fun registrarNoLaborable(fecha: String, motivo: String) {
        viewModelScope.launch {
            repository.registrarDiaNoLaborable(DiaNoLaborableDto(fecha, motivo))
            val updated = _uiState.value.disponibilidad + DisponibilidadSlot(fecha, "00:00", EstadoSlot.NO_LABORABLE)
            _uiState.value = _uiState.value.copy(disponibilidad = updated)
        }
    }

    fun updateConfig(baseUrl: String, token: String, mock: Boolean) {
        val config = AppConfig(baseUrl = baseUrl, jwtToken = token, useMockData = mock)
        configRepository.updateConfig(config)
        _uiState.value = _uiState.value.copy(config = config)
        refresh()
    }
}

class AgendaViewModelFactory(
    private val repository: AgendaRepository,
    private val configRepository: ConfigRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AgendaViewModel(repository, configRepository) as T
    }
}
