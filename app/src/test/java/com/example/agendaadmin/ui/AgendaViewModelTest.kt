package com.example.agendaadmin.ui

import com.example.agendaadmin.core.config.ConfigRepository
import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.RecursoDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.data.remote.dto.ServicioDto
import com.example.agendaadmin.domain.model.DisponibilidadSlot
import com.example.agendaadmin.domain.model.EstadoSlot
import com.example.agendaadmin.domain.model.Reserva
import com.example.agendaadmin.domain.repository.AgendaRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AgendaViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun refresh_loadsReservas() = runTest {
        val viewModel = AgendaViewModel(FakeRepository(), ConfigRepository())
        dispatcher.scheduler.advanceUntilIdle()

        assertTrue(viewModel.uiState.value.reservas.isNotEmpty())
    }

    private class FakeRepository : AgendaRepository {
        override fun observeReservasCache(): Flow<List<Reserva>> = flowOf(emptyList())
        override suspend fun consultarReservas(desde: String, hasta: String): List<Reserva> =
            listOf(Reserva("1", "Test", "s", "r", "i", "f", "pendiente", null))

        override suspend fun consultarDisponibilidad(desde: String, hasta: String): List<DisponibilidadSlot> =
            listOf(DisponibilidadSlot("2026-04-01", "09:00", EstadoSlot.DISPONIBLE))

        override suspend fun crearReserva(reservaDto: ReservaDto): Reserva =
            Reserva("2", "Nuevo", "s", "r", "i", "f", "pendiente", null)

        override suspend fun editarReserva(reservaId: String, reservaDto: ReservaDto): Reserva =
            Reserva(reservaId, "Edit", "s", "r", "i", "f", "pendiente", null)

        override suspend fun cancelarReserva(reservaId: String) = Unit
        override suspend fun registrarDiaNoLaborable(diaNoLaborableDto: DiaNoLaborableDto) = Unit
        override suspend fun listarServicios(): List<ServicioDto> = emptyList()
        override suspend fun listarRecursos(): List<RecursoDto> = emptyList()
    }
}
