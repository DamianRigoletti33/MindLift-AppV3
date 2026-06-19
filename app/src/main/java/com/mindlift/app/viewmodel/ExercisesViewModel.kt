package com.mindlift.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.mindlift.app.model.Exercise
import com.mindlift.app.model.RoutineEntity
import com.mindlift.app.repository.ExerciseRepository
import com.mindlift.app.repository.RoutineRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ExercisesViewModel(private val routineRepo: RoutineRepository? = null): ViewModel() {

    val exercises = ExerciseRepository.getAll()
    private val _currentRoutine = mutableStateListOf<String>() // exercise IDs
    val currentRoutine: List<String> get() = _currentRoutine

    // Variable para la fecha de la rutina (Inicia con la fecha de hoy)
    var routineDate by mutableStateOf(obtenerFechaHoy())
        private set

    var savedRoutines by mutableStateOf<List<RoutineEntity>>(emptyList())
        private set

    // Función para que la vista actualice la fecha
    fun updateDate(newDate: String) {
        routineDate = newDate
    }

    fun addToRoutine(exercise: Exercise){
        if(!_currentRoutine.contains(exercise.id)) _currentRoutine.add(exercise.id)
    }

    fun removeFromRoutine(exId: String){
        _currentRoutine.remove(exId)
    }

    fun clearRoutine(){ _currentRoutine.clear() }

    fun saveRoutine(name: String){
        CoroutineScope(Dispatchers.IO).launch {
            // fecha elegida (routineDate)

            val r = RoutineEntity(
                id = java.util.UUID.randomUUID().toString(),
                name = name,
                exercises = _currentRoutine.toList(),
                date = routineDate
            )
            routineRepo?.save(r)
            loadRoutines()
        }
    }

    fun loadRoutines(){
        CoroutineScope(Dispatchers.IO).launch {
            savedRoutines = routineRepo?.all() ?: emptyList()
        }
    }

    fun deleteRoutine(id: String){
        CoroutineScope(Dispatchers.IO).launch {
            routineRepo?.delete(id)
            loadRoutines()
        }
    }
}

// Función auxiliar
fun obtenerFechaHoy(): String {
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return sdf.format(Date())
}