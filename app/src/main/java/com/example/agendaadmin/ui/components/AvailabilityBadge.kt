package com.example.agendaadmin.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.agendaadmin.domain.model.EstadoSlot

@Composable
fun AvailabilityBadge(estado: EstadoSlot) {
    val color = when (estado) {
        EstadoSlot.DISPONIBLE -> Color(0xFF2E7D32)
        EstadoSlot.OCUPADO -> Color(0xFFC62828)
        EstadoSlot.NO_LABORABLE -> Color(0xFF616161)
        EstadoSlot.BLOQUEADO -> Color(0xFF6A1B9A)
        EstadoSlot.PENDIENTE -> Color(0xFFEF6C00)
    }
    Text(
        text = estado.name.lowercase().replace('_', ' '),
        color = Color.White,
        style = MaterialTheme.typography.labelSmall,
        modifier = Modifier
            .background(color, RoundedCornerShape(16.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}

@Composable
fun AvailabilityLegend() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        EstadoSlot.entries.forEach { AvailabilityBadge(it) }
    }
}
