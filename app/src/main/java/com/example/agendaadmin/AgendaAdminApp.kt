package com.example.agendaadmin

import android.app.Application
import com.example.agendaadmin.di.AppContainer

class AgendaAdminApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
