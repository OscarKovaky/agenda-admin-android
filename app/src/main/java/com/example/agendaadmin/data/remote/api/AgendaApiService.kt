package com.example.agendaadmin.data.remote.api

import com.example.agendaadmin.data.remote.dto.DiaNoLaborableDto
import com.example.agendaadmin.data.remote.dto.DisponibilidadDto
import com.example.agendaadmin.data.remote.dto.RecursoDto
import com.example.agendaadmin.data.remote.dto.ReservaDto
import com.example.agendaadmin.data.remote.dto.ServicioDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface AgendaApiService {
    @GET("reservas")
    suspend fun getReservas(
        @Query("desde") desde: String,
        @Query("hasta") hasta: String
    ): List<ReservaDto>

    @GET("disponibilidad")
    suspend fun getDisponibilidad(
        @Query("desde") desde: String,
        @Query("hasta") hasta: String
    ): List<DisponibilidadDto>

    @POST("reservas")
    suspend fun crearReserva(@Body reservaDto: ReservaDto): ReservaDto

    @PUT("reservas/{id}")
    suspend fun editarReserva(@Path("id") reservaId: String, @Body reservaDto: ReservaDto): ReservaDto

    @POST("reservas/{id}/cancelar")
    suspend fun cancelarReserva(@Path("id") reservaId: String)

    @POST("dias-no-laborables")
    suspend fun registrarDiaNoLaborable(@Body diaNoLaborableDto: DiaNoLaborableDto)

    @GET("servicios")
    suspend fun getServicios(): List<ServicioDto>

    @GET("recursos")
    suspend fun getRecursos(): List<RecursoDto>
}
