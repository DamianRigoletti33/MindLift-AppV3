package com.mindlift.app.network

object MindLiftApiRepository {
    private val api = ApiClient.retrofit.create(ApiService::class.java)

    suspend fun login(username: String, password: String): Result<LoginResponse> {
        return try {
            val response = api.login(LoginRequest(username = username.trim(), password = password))
            val body = response.body()
            if (response.isSuccessful && body != null) {
                if (body.success) {
                    Result.success(body)
                } else {
                    Result.failure(Exception("Credenciales incorrectas"))
                }
            } else {
                Result.failure(Exception("Error backend ${response.code()}: ${response.errorBody()?.string().orEmpty()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun obtenerPaciente(id: Long): Result<PacienteResponse> {
        return try {
            val response = api.obtenerPaciente(id)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Result.success(body)
            } else {
                Result.failure(Exception("Error backend ${response.code()}: ${response.errorBody()?.string().orEmpty()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun obtenerProfesional(id: Long): Result<ProfesionalResponse> {
        return try {
            val response = api.obtenerProfesional(id)
            val body = response.body()
            if (response.isSuccessful && body != null) {
                Result.success(body)
            } else {
                Result.failure(Exception("Error backend ${response.code()}: ${response.errorBody()?.string().orEmpty()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    suspend fun crearPacienteDesdeFormulario(values: Map<String, String>): Result<PacienteResponse> {
        val painValue = values["Nivel de dolor actual"].toIntOrNullSafe()
        val risk = calcularRiesgo(values["Nivel de movilidad"], painValue)

        val request = PacienteRequest(
            nombreCompleto = values["Nombre completo"].orEmpty().ifBlank { "Paciente nuevo" },
            rut = values["RUT"].blankToNull(),
            edad = values["Edad"].toIntOrNullSafe(),
            fechaNacimiento = normalizarFecha(values["Fecha de nacimiento"]),
            peso = values["Peso"].toDoubleOrNullSafe(),
            estatura = values["Estatura"].toDoubleOrNullSafe(),
            telefono = values["Teléfono"].blankToNull(),
            correo = values["Correo"].blankToNull(),
            direccion = values["Dirección"].blankToNull(),
            contactoEmergencia = values["Contacto de emergencia"].blankToNull(),
            telefonoEmergencia = values["Teléfono emergencia"].blankToNull(),
            enfermedadesCronicas = values["Enfermedades crónicas"].blankToNull(),
            problemasFisicos = values["Problemas físicos"].blankToNull(),
            discapacidad = values["Discapacidad o movilidad reducida"].blankToNull(),
            nivelMovilidad = values["Nivel de movilidad"].blankToNull(),
            nivelDolor = painValue,
            zonaAfectada = values["Zona afectada"].blankToNull(),
            medicamentos = values["Medicamentos"].blankToNull(),
            cirugiasPrevias = values["Cirugías previas"].blankToNull(),
            alergias = values["Alergias"].blankToNull(),
            objetivoTratamiento = values["Objetivo del tratamiento"].blankToNull(),
            frecuenciaDisponible = values["Frecuencia disponible"].blankToNull(),
            observacionesMedicas = values["Observaciones médicas"].blankToNull(),
            restricciones = values["Restricciones médicas"].blankToNull(),
            nivelRiesgo = risk
        )

        return try {
            val response = api.crearPaciente(request)
            if (response.isSuccessful && response.body() != null) {
                val paciente = response.body()!!
                Result.success(paciente)
            } else {
                Result.failure(Exception("Error backend ${response.code()}: ${response.errorBody()?.string().orEmpty()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun crearProfesionalDesdeFormulario(values: Map<String, String>): Result<ProfesionalResponse> {
        val request = ProfesionalRequest(
            nombreCompleto = values["Nombre completo"].orEmpty().ifBlank { "Profesional MindLift" },
            especialidad = values["Especialidad"].blankToNull(),
            numeroRegistro = values["N° registro profesional"].blankToNull(),
            correo = values["Correo"].blankToNull(),
            telefono = values["Teléfono"].blankToNull(),
            areaExperiencia = values["Área de experiencia"].blankToNull(),
            disponibilidad = values["Disponibilidad horaria"].blankToNull(),
            observaciones = values["Observaciones internas"].blankToNull()
        )

        return try {
            val response = api.crearProfesional(request)
            if (response.isSuccessful && response.body() != null) {
                val profesional = response.body()!!
                Result.success(profesional)
            } else {
                Result.failure(Exception("Error backend ${response.code()}: ${response.errorBody()?.string().orEmpty()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun calcularRiesgo(movilidad: String?, dolor: Int?): String {
        return when {
            (dolor ?: 0) >= 7 || movilidad.orEmpty().contains("baja", ignoreCase = true) -> "ALTO"
            (dolor ?: 0) >= 4 || movilidad.orEmpty().contains("media", ignoreCase = true) -> "MEDIO"
            else -> "BAJO"
        }
    }

    private fun String?.blankToNull(): String? = this?.trim()?.takeIf { it.isNotBlank() }

    private fun String?.toIntOrNullSafe(): Int? = this?.filter { it.isDigit() }?.toIntOrNull()

    private fun String?.toDoubleOrNullSafe(): Double? {
        return this
            ?.replace(",", ".")
            ?.filter { it.isDigit() || it == '.' }
            ?.toDoubleOrNull()
    }

    private fun normalizarFecha(value: String?): String? {
        val text = value?.trim().orEmpty()
        if (text.isBlank()) return null
        if (Regex("\\d{4}-\\d{2}-\\d{2}").matches(text)) return text

        val parts = text.split("/", "-")
        return if (parts.size == 3) {
            val day = parts[0].padStart(2, '0')
            val month = parts[1].padStart(2, '0')
            val year = parts[2]
            if (year.length == 4) "$year-$month-$day" else null
        } else null
    }
}
