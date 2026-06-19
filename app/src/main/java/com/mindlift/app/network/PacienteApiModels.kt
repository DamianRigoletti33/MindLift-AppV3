package com.mindlift.app.network

import com.google.gson.annotations.SerializedName

data class PacienteRequest(
    @SerializedName("nombreCompleto") val nombreCompleto: String,
    val rut: String? = null,
    val edad: Int? = null,
    @SerializedName("fechaNacimiento") val fechaNacimiento: String? = null,
    val peso: Double? = null,
    val estatura: Double? = null,
    val telefono: String? = null,
    val correo: String? = null,
    val direccion: String? = null,
    @SerializedName("contactoEmergencia") val contactoEmergencia: String? = null,
    @SerializedName("telefonoEmergencia") val telefonoEmergencia: String? = null,
    @SerializedName("enfermedadesCronicas") val enfermedadesCronicas: String? = null,
    @SerializedName("problemasFisicos") val problemasFisicos: String? = null,
    val discapacidad: String? = null,
    @SerializedName("nivelMovilidad") val nivelMovilidad: String? = null,
    @SerializedName("nivelDolor") val nivelDolor: Int? = null,
    @SerializedName("zonaAfectada") val zonaAfectada: String? = null,
    val medicamentos: String? = null,
    @SerializedName("cirugiasPrevias") val cirugiasPrevias: String? = null,
    val alergias: String? = null,
    @SerializedName("objetivoTratamiento") val objetivoTratamiento: String? = null,
    @SerializedName("frecuenciaDisponible") val frecuenciaDisponible: String? = null,
    @SerializedName("observacionesMedicas") val observacionesMedicas: String? = null,
    val restricciones: String? = null,
    @SerializedName("nivelRiesgo") val nivelRiesgo: String? = null
)

data class PacienteResponse(
    val id: Long? = null,
    @SerializedName("nombreCompleto") val nombreCompleto: String? = null,
    val rut: String? = null,
    val edad: Int? = null,
    val telefono: String? = null,
    val correo: String? = null,
    @SerializedName("nivelMovilidad") val nivelMovilidad: String? = null,
    @SerializedName("nivelDolor") val nivelDolor: Int? = null,
    @SerializedName("objetivoTratamiento") val objetivoTratamiento: String? = null,
    @SerializedName("nivelRiesgo") val nivelRiesgo: String? = null
)
