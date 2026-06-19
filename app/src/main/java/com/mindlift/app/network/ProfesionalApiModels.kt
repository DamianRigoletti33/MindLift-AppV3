package com.mindlift.app.network

import com.google.gson.annotations.SerializedName

data class ProfesionalRequest(
    @SerializedName("nombreCompleto") val nombreCompleto: String,
    val especialidad: String? = null,
    @SerializedName("numeroRegistro") val numeroRegistro: String? = null,
    val correo: String? = null,
    val telefono: String? = null,
    @SerializedName("areaExperiencia") val areaExperiencia: String? = null,
    val disponibilidad: String? = null,
    val observaciones: String? = null
)

data class ProfesionalResponse(
    val id: Long? = null,
    @SerializedName("nombreCompleto") val nombreCompleto: String? = null,
    val especialidad: String? = null,
    @SerializedName("numeroRegistro") val numeroRegistro: String? = null,
    val correo: String? = null,
    val telefono: String? = null,
    @SerializedName("areaExperiencia") val areaExperiencia: String? = null,
    val disponibilidad: String? = null,
    val observaciones: String? = null
)
