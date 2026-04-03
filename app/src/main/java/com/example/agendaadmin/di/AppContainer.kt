package com.example.agendaadmin.di

import android.content.Context
import androidx.room.Room
import com.example.agendaadmin.core.config.ConfigRepository
import com.example.agendaadmin.core.mock.MockAgendaDataSource
import com.example.agendaadmin.core.network.AuthInterceptor
import com.example.agendaadmin.data.local.AppDatabase
import com.example.agendaadmin.data.remote.api.AgendaApiService
import com.example.agendaadmin.data.repository.AgendaRepositoryImpl
import com.example.agendaadmin.domain.repository.AgendaRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class AppContainer(context: Context) {
    private val configRepository = ConfigRepository()

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(configRepository))
        .addInterceptor(HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY))
        .build()

    private val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "agenda_admin.db"
    ).build()

    private fun retrofit(baseUrl: String): Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    private fun apiService(baseUrl: String): AgendaApiService = retrofit(baseUrl).create(AgendaApiService::class.java)

    val repository: AgendaRepository
        get() = AgendaRepositoryImpl(
            api = apiService(configRepository.currentConfig().baseUrl),
            reservaDao = db.reservaDao(),
            configRepository = configRepository,
            mockSource = MockAgendaDataSource()
        )

    fun configRepository(): ConfigRepository = configRepository
}
