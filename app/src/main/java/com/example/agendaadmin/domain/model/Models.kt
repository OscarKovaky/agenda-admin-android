package com.example.agendaadmin.domain.model

data class Reserva(
    val id: String,
    val clienteNombre: String,
    val servicioId: String,
    val recursoId: String,
    val inicio: String,
    val fin: String,
    val estado: String,
    val notas: String?
)

data class DisponibilidadSlot(
    val fecha: String,
    val hora: String,
    val estado: EstadoSlot
)

enum class EstadoSlot {
    DISPONIBLE,
    OCUPADO,
    NO_LABORABLE,
    BLOQUEADO,
    PENDIENTE
}
