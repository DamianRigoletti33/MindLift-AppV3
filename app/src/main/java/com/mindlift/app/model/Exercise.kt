package com.mindlift.app.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Exercise(
    val id: String,
    val name: String,
    val muscleGroup: String,
    val description: String,
    // (Fecha de hoy)
    val date: String = getCurrentDate()
)

//  Función auxiliar para obtener la fecha actual automáticamente
fun getCurrentDate(): String {
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return sdf.format(Date())
}