package com.mindlift.app.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    // Para emulador Android: 10.0.2.2 apunta al localhost de tu PC.
    // Tu backend local Spring Boot corre en http://localhost:8080
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}
