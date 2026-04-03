package com.example.agendaadmin.data.remote.dto

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ReservaDto(
    val id: String,
    val clienteNombre: String,
    val servicioId: String,
    val recursoId: String,
    val inicio: String,
    val fin: String,
    val estado: String,
    val notas: String? = null
)

@JsonClass(generateAdapter = true)
data class ServicioDto(
    val id: String,
    val nombre: String,
    val duracionMinutos: Int
)

@JsonClass(generateAdapter = true)
data class RecursoDto(
    val id: String,
    val nombre: String,
    val activo: Boolean
)

@JsonClass(generateAdapter = true)
data class DisponibilidadDto(
    val fecha: String,
    val hora: String,
    val estado: String
)

@JsonClass(generateAdapter = true)
data class HorarioLaboralDto(
    val diaSemana: Int,
    val horaInicio: String,
    val horaFin: String,
    val activo: Boolean
)

@JsonClass(generateAdapter = true)
data class DiaNoLaborableDto(
    val fecha: String,
    val motivo: String
)
