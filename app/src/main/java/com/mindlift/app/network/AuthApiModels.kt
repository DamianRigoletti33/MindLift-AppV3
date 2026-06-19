package com.mindlift.app.network

data class LoginRequest(
    val username: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean = false,
    val rol: String? = null,
    val username: String? = null,
    val pacienteId: Long? = null,
    val profesionalId: Long? = null,
    val message: String? = null
)
