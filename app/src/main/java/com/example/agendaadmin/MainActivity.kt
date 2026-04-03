package com.example.agendaadmin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.agendaadmin.navigation.AppNavHost
import com.example.agendaadmin.ui.AgendaViewModel
import com.example.agendaadmin.ui.AgendaViewModelFactory
import com.example.agendaadmin.ui.theme.AgendaAdminTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<AgendaViewModel> {
        val app = application as AgendaAdminApp
        AgendaViewModelFactory(app.container.repository, app.container.configRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AgendaAdminTheme {
                AppNavHost(viewModel = viewModel)
            }
        }
    }
}
