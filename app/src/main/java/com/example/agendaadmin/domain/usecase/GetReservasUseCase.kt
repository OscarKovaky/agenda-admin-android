package com.example.agendaadmin.domain.usecase

import com.example.agendaadmin.domain.model.Reserva
import com.example.agendaadmin.domain.repository.AgendaRepository

class GetReservasUseCase(private val repository: AgendaRepository) {
    suspend operator fun invoke(desde: String, hasta: String): List<Reserva> =
        repository.consultarReservas(desde, hasta)
}
