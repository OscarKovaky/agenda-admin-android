package com.example.agendaadmin.core.mock

import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.DisponibilidadDto
import com.example.agendaadmin.data.remote.dto.RecursoDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.data.remote.dto.ServicioDto

class MockAgendaDataSource {
    private val reservas = mutableListOf(
        ReservaDto("1", "Ana Pérez", "srv1", "rec1", "2026-04-06T09:00", "2026-04-06T09:30", "pendiente"),
        ReservaDto("2", "Luis Gómez", "srv2", "rec2", "2026-04-06T10:00", "2026-04-06T10:45", "ocupado")
    )

    suspend fun getReservas(): List<ReservaDto> = reservas.toList()

    suspend fun getDisponibilidad(): List<DisponibilidadDto> = listOf(
        DisponibilidadDto("2026-04-06", "09:00", "pendiente"),
        DisponibilidadDto("2026-04-06", "10:00", "ocupado"),
        DisponibilidadDto("2026-04-06", "11:00", "disponible"),
        DisponibilidadDto("2026-04-06", "12:00", "bloqueado"),
        DisponibilidadDto("2026-04-06", "13:00", "no laborable")
    )

    suspend fun createReserva(dto: ReservaDto): ReservaDto {
        reservas.add(dto)
        return dto
    }

    suspend fun editReserva(id: String, dto: ReservaDto): ReservaDto {
        reservas.replaceAll { if (it.id == id) dto else it }
        return dto
    }

    suspend fun cancelReserva(id: String) {
        reservas.replaceAll { if (it.id == id) it.copy(estado = "cancelado") else it }
    }

    suspend fun addDiaNoLaborable(dto: DiaNoLaborableDto) = Unit

    suspend fun getServicios(): List<ServicioDto> = listOf(
        ServicioDto("srv1", "Corte", 30),
        ServicioDto("srv2", "Color", 45)
    )

    suspend fun getRecursos(): List<RecursoDto> = listOf(
        RecursoDto("rec1", "Silla 1", true),
        RecursoDto("rec2", "Silla 2", true)
    )
}
