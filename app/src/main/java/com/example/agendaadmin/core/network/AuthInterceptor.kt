package com.example.agendaadmin.core.network

import com.example.agendaadmin.core.config.ConfigRepository
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val configRepository: ConfigRepository
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = configRepository.currentConfig().jwtToken
        val request = chain.request().newBuilder().apply {
            if (token.isNotBlank()) {
                addHeader("Authorization", "Bearer $token")
            }
        }.build()
        return chain.proceed(request)
    }
}
