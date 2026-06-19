package com.mindlift.app.network

import com.google.gson.annotations.SerializedName

data class UsuarioRequest(
    val username: String,
    val password: String = "1234",
    val rol: String,
    @SerializedName("pacienteId") val pacienteId: Long? = null,
    @SerializedName("profesionalId") val profesionalId: Long? = null,
    val activo: Boolean = true
)

data class UsuarioResponse(
    val id: Long? = null,
    val username: String? = null,
    val rol: String? = null,
    val activo: Boolean? = null
)
