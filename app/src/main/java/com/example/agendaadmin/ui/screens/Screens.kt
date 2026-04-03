package com.example.agendaadmin.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.agendaadmin.domain.model.EstadoSlot
import com.example.agendaadmin.ui.AgendaUiState
import com.example.agendaadmin.ui.components.AvailabilityBadge
import com.example.agendaadmin.ui.components.AvailabilityLegend

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Agenda Admin", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onLogin, modifier = Modifier.fillMaxWidth()) { Text("Ingresar") }
    }
}

@Composable
fun BranchSelectionScreen(current: String, onSelect: (String) -> Unit, onContinue: () -> Unit) {
    val branches = listOf("Casa Central", "Sucursal Norte", "Sucursal Centro")
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Seleccionar sucursal", style = MaterialTheme.typography.titleLarge)
        branches.forEach {
            Card(Modifier.fillMaxWidth().clickable { onSelect(it) }) {
                Text(
                    "$it ${if (it == current) "✓" else ""}",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) { Text("Continuar") }
    }
}

@Composable
fun DashboardScreen(uiState: AgendaUiState, onGoWeek: () -> Unit, onGoDay: () -> Unit, onGoList: () -> Unit, onGoNonWorking: () -> Unit, onGoApiSettings: () -> Unit, onGoSchedule: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Dashboard ${uiState.selectedBranch}") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Reservas activas: ${uiState.reservas.size}")
            Text("Slots visibles: ${uiState.disponibilidad.size}")
            Button(onClick = onGoWeek) { Text("Calendario semanal") }
            Button(onClick = onGoDay) { Text("Vista diaria") }
            Button(onClick = onGoList) { Text("Lista de reservas") }
            Button(onClick = onGoSchedule) { Text("Horarios laborales") }
            Button(onClick = onGoNonWorking) { Text("Días no laborables") }
            Button(onClick = onGoApiSettings) { Text("Configuración API") }
        }
    }
}

@Composable
fun WeeklyCalendarScreen(uiState: AgendaUiState, onToggleView: () -> Unit) {
    val hours = listOf("09:00", "10:00", "11:00", "12:00", "13:00")
    val days = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")
    Scaffold(topBar = { TopAppBar(title = { Text("Calendario semanal") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            AvailabilityLegend()
            Button(onClick = onToggleView) { Text("Cambiar a vista diaria") }
            days.forEachIndexed { index, day ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp)) {
                        Text(day, fontWeight = FontWeight.SemiBold)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            hours.forEach { hour ->
                                val slot = uiState.disponibilidad.getOrNull((index + hour.hashCode()).mod(uiState.disponibilidad.size.coerceAtLeast(1)))
                                val state = slot?.estado ?: EstadoSlot.DISPONIBLE
                                Text(
                                    hour,
                                    color = Color.White,
                                    modifier = Modifier
                                        .background(colorForState(state), MaterialTheme.shapes.small)
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DailyViewScreen(uiState: AgendaUiState) {
    Scaffold(topBar = { TopAppBar(title = { Text("Vista diaria") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(uiState.disponibilidad) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("${it.fecha} ${it.hora}")
                    AvailabilityBadge(it.estado)
                }
            }
        }
    }
}

@Composable
fun ReservationListScreen(uiState: AgendaUiState, onSelect: (String) -> Unit, onCreate: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Reservas") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Button(onClick = onCreate) { Text("Crear reserva manual") }
            Spacer(Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.reservas) { reserva ->
                    Card(Modifier.fillMaxWidth().clickable { onSelect(reserva.id) }) {
                        Column(Modifier.padding(12.dp)) {
                            Text(reserva.clienteNombre, fontWeight = FontWeight.Bold)
                            Text("${reserva.inicio} - ${reserva.estado}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReservationDetailScreen(uiState: AgendaUiState, id: String, onCancel: () -> Unit) {
    val reserva = uiState.reservas.firstOrNull { it.id == id }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Detalle de reserva", style = MaterialTheme.typography.titleLarge)
        Text("Cliente: ${reserva?.clienteNombre ?: "N/A"}")
        Text("Inicio: ${reserva?.inicio ?: "N/A"}")
        Text("Estado: ${reserva?.estado ?: "N/A"}")
        Button(onClick = onCancel) { Text("Cancelar reserva") }
    }
}

@Composable
fun CreateReservationScreen(onCreate: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Crear reserva manual", style = MaterialTheme.typography.titleLarge)
        Text("Se usa payload base para operación rápida de recepción.")
        Button(onClick = onCreate) { Text("Crear") }
    }
}

@Composable
fun WorkScheduleScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp)) {
        Text("Configurar horarios laborales", style = MaterialTheme.typography.titleLarge)
        Text("Lun-Vie 09:00 - 18:00")
    }
}

@Composable
fun NonWorkingDaysScreen(onSave: (String, String) -> Unit) {
    var fecha by remember { mutableStateOf("2026-12-25") }
    var motivo by remember { mutableStateOf("Feriado") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Configurar días no laborables", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha") })
        OutlinedTextField(value = motivo, onValueChange = { motivo = it }, label = { Text("Motivo") })
        Button(onClick = { onSave(fecha, motivo) }) { Text("Registrar") }
    }
}

@Composable
fun ApiSettingsScreen(
    currentBaseUrl: String,
    currentToken: String,
    currentMock: Boolean,
    onSave: (String, String, Boolean) -> Unit
) {
    var baseUrl by remember { mutableStateOf(currentBaseUrl) }
    var token by remember { mutableStateOf(currentToken) }
    var useMock by remember { mutableStateOf(currentMock) }

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Configuración API", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = baseUrl, onValueChange = { baseUrl = it }, label = { Text("Base URL") })
        OutlinedTextField(value = token, onValueChange = { token = it }, label = { Text("JWT") })
        Button(onClick = { useMock = !useMock }) { Text(if (useMock) "Mock: ON" else "Mock: OFF") }
        Button(onClick = { onSave(baseUrl, token, useMock) }) { Text("Guardar") }
    }
}

private fun colorForState(state: EstadoSlot): Color = when (state) {
    EstadoSlot.DISPONIBLE -> Color(0xFF43A047)
    EstadoSlot.OCUPADO -> Color(0xFFE53935)
    EstadoSlot.NO_LABORABLE -> Color(0xFF757575)
    EstadoSlot.BLOQUEADO -> Color(0xFF8E24AA)
    EstadoSlot.PENDIENTE -> Color(0xFFFB8C00)
}
