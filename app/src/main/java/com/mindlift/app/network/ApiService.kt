package com.mindlift.app.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.POST

interface ApiService {
    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/pacientes")
    suspend fun listarPacientes(): Response<List<PacienteResponse>>

    @GET("api/pacientes/{id}")
    suspend fun obtenerPaciente(@Path("id") id: Long): Response<PacienteResponse>

    @POST("api/pacientes")
    suspend fun crearPaciente(@Body paciente: PacienteRequest): Response<PacienteResponse>

    @GET("api/profesionales")
    suspend fun listarProfesionales(): Response<List<ProfesionalResponse>>

    @GET("api/profesionales/{id}")
    suspend fun obtenerProfesional(@Path("id") id: Long): Response<ProfesionalResponse>

    @POST("api/profesionales")
    suspend fun crearProfesional(@Body profesional: ProfesionalRequest): Response<ProfesionalResponse>

    @POST("api/usuarios")
    suspend fun crearUsuario(@Body usuario: UsuarioRequest): Response<UsuarioResponse>
}
