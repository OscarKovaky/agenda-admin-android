package com.example.agendaadmin.domain.repository

import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.RecursoDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.data.remote.dto.ServicioDto
import com.example.agendaadmin.domain.model.DisponibilidadSlot
import com.example.agendaadmin.domain.model.Reserva
import kotlinx.coroutines.flow.Flow

interface AgendaRepository {
    fun observeReservasCache(): Flow<List<Reserva>>
    suspend fun consultarReservas(desde: String, hasta: String): List<Reserva>
    suspend fun consultarDisponibilidad(desde: String, hasta: String): List<DisponibilidadSlot>
    suspend fun crearReserva(reservaDto: ReservaDto): Reserva
    suspend fun editarReserva(reservaId: String, reservaDto: ReservaDto): Reserva
    suspend fun cancelarReserva(reservaId: String)
    suspend fun registrarDiaNoLaborable(diaNoLaborableDto: DiaNoLaborableDto)
    suspend fun listarServicios(): List<ServicioDto>
    suspend fun listarRecursos(): List<RecursoDto>
}
