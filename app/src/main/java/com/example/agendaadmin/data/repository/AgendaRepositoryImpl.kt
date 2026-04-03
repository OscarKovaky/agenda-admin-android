package com.example.agendaadmin.data.repository

import com.example.agendaadmin.core.config.ConfigRepository
import com.example.agendaadmin.core.mock.MockAgendaDataSource
import com.example.agendaadmin.data.local.ReservaDao
import com.example.agendaadmin.data.local.ReservaEntity
import com.example.agendaadmin.data.remote.api.AgendaApiService
import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.RecursoDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.data.remote.dto.ServicioDto
import com.example.agendaadmin.domain.model.DisponibilidadSlot
import com.example.agendaadmin.domain.model.EstadoSlot
import com.example.agendaadmin.domain.model.Reserva
import com.example.agendaadmin.domain.repository.AgendaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AgendaRepositoryImpl(
    private val api: AgendaApiService,
    private val reservaDao: ReservaDao,
    private val configRepository: ConfigRepository,
    private val mockSource: MockAgendaDataSource
) : AgendaRepository {

    override fun observeReservasCache(): Flow<List<Reserva>> = reservaDao.observeReservas().map { list ->
        list.map { it.toDomain() }
    }

    override suspend fun consultarReservas(desde: String, hasta: String): List<Reserva> {
        val remote = if (configRepository.currentConfig().useMockData) {
            mockSource.getReservas()
        } else {
            runCatching { api.getReservas(desde, hasta) }
                .getOrElse { throw RuntimeException("No se pudieron cargar reservas. Revisa red/API.") }
        }
        reservaDao.clearAll()
        reservaDao.insertAll(remote.map { it.toEntity() })
        return remote.map { it.toDomain() }
    }

    override suspend fun consultarDisponibilidad(desde: String, hasta: String): List<DisponibilidadSlot> {
        val remote = if (configRepository.currentConfig().useMockData) {
            mockSource.getDisponibilidad()
        } else {
            runCatching { api.getDisponibilidad(desde, hasta) }
                .getOrElse { throw RuntimeException("No se pudo cargar disponibilidad.") }
        }
        return remote.map {
            DisponibilidadSlot(it.fecha, it.hora, parseEstado(it.estado))
        }
    }

    override suspend fun crearReserva(reservaDto: ReservaDto): Reserva {
        val created = if (configRepository.currentConfig().useMockData) mockSource.createReserva(reservaDto)
        else api.crearReserva(reservaDto)
        return created.toDomain()
    }

    override suspend fun editarReserva(reservaId: String, reservaDto: ReservaDto): Reserva {
        val updated = if (configRepository.currentConfig().useMockData) mockSource.editReserva(reservaId, reservaDto)
        else api.editarReserva(reservaId, reservaDto)
        return updated.toDomain()
    }

    override suspend fun cancelarReserva(reservaId: String) {
        if (configRepository.currentConfig().useMockData) mockSource.cancelReserva(reservaId)
        else api.cancelarReserva(reservaId)
    }

    override suspend fun registrarDiaNoLaborable(diaNoLaborableDto: DiaNoLaborableDto) {
        if (configRepository.currentConfig().useMockData) mockSource.addDiaNoLaborable(diaNoLaborableDto)
        else api.registrarDiaNoLaborable(diaNoLaborableDto)
    }

    override suspend fun listarServicios(): List<ServicioDto> =
        if (configRepository.currentConfig().useMockData) mockSource.getServicios() else api.getServicios()

    override suspend fun listarRecursos(): List<RecursoDto> =
        if (configRepository.currentConfig().useMockData) mockSource.getRecursos() else api.getRecursos()

    private fun ReservaDto.toDomain() = Reserva(id, clienteNombre, servicioId, recursoId, inicio, fin, estado, notas)

    private fun ReservaDto.toEntity() = ReservaEntity(id, clienteNombre, servicioId, recursoId, inicio, fin, estado, notas)

    private fun ReservaEntity.toDomain() = Reserva(id, clienteNombre, servicioId, recursoId, inicio, fin, estado, notas)

    private fun parseEstado(raw: String): EstadoSlot = when (raw.lowercase()) {
        "disponible" -> EstadoSlot.DISPONIBLE
        "ocupado" -> EstadoSlot.OCUPADO
        "no laborable" -> EstadoSlot.NO_LABORABLE
        "bloqueado" -> EstadoSlot.BLOQUEADO
        else -> EstadoSlot.PENDIENTE
    }
}
