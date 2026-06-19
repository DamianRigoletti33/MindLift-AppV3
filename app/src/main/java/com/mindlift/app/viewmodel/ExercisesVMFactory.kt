package com.mindlift.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.mindlift.app.repository.RoutineRepository

class ExercisesVMFactory(
    private val repo: RoutineRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ExercisesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ExercisesViewModel(routineRepo = repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}