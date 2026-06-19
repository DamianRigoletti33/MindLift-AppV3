package com.mindlift.app.repository

import com.mindlift.app.model.Exercise

object ExerciseRepository {
    private val exercises = listOf(
        Exercise(
            id = "ex_movilidad_hombro",
            name = "Movilidad de hombros",
            muscleGroup = "Tren superior",
            description = "Ejercicio suave para mejorar movilidad de hombros con movimientos lentos y controlados."
        ),
        Exercise(
            id = "ex_marcha_sentado",
            name = "Marcha sentado",
            muscleGroup = "Movilidad general",
            description = "Ejercicio seguro para adultos mayores o personas con movilidad reducida, realizado desde una silla."
        ),
        Exercise(
            id = "ex_extension_rodilla",
            name = "Extensión de rodilla",
            muscleGroup = "Tren inferior",
            description = "Ejercicio de baja intensidad para fortalecer piernas y apoyar la rehabilitación funcional."
        ),
        Exercise(
            id = "ex_respiracion_controlada",
            name = "Respiración controlada",
            muscleGroup = "Control corporal",
            description = "Ejercicio de respiración y relajación para acompañar rutinas terapéuticas."
        ),
        Exercise(
            id = "ex_equilibrio_apoyo",
            name = "Equilibrio con apoyo",
            muscleGroup = "Equilibrio",
            description = "Ejercicio supervisado para trabajar estabilidad usando apoyo seguro."
        )
    )

    fun getAll(): List<Exercise> = exercises
}
