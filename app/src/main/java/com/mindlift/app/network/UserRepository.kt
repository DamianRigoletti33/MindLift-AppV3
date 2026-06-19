package com.mindlift.app.network

/**
 * Repositorio compatible con pantallas antiguas.
 * Ahora apunta al backend local Spring Boot de MindLift.
 *
 * Se mantiene para que UserViewModel no rompa la compilación, pero el registro
 * principal de MindLift usa MindLiftApiRepository.
 */
class UserRepository {

    private val api = ApiClient.retrofit.create(ApiService::class.java)

    suspend fun addRecord(name: String, email: String): AddRecordResponse? {
        val request = PacienteRequest(
            nombreCompleto = name.ifBlank { "Paciente MindLift" },
            correo = email.ifBlank { null },
            nivelRiesgo = "BAJO"
        )

        val response = api.crearPaciente(request)
        return if (response.isSuccessful) {
            response.body()?.let { paciente ->
                AddRecordResponse(
                    id = paciente.id?.toInt() ?: 0,
                    email = paciente.correo.orEmpty()
                )
            }
        } else null
    }
}
