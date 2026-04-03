package com.example.agendaadmin.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reservas")
data class ReservaEntity(
    @PrimaryKey val id: String,
    val clienteNombre: String,
    val servicioId: String,
    val recursoId: String,
    val inicio: String,
    val fin: String,
    val estado: String,
    val notas: String?
)
