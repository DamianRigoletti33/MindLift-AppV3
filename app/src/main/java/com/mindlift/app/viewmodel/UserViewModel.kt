package com.mindlift.app.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindlift.app.network.UserRepository
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repo = UserRepository() // ← AHORA SÍ EXISTE

    fun createUser(name: String, email: String) {
        Log.d("TEST_VIEWMODEL", "Registrando usuario: $name - $email")

        viewModelScope.launch {
            try {
                val result = repo.addRecord(name, email)
                Log.d("MINDLIFT_API_RESPONSE", "Respuesta: $result")
            } catch (e: Exception) {
                Log.e("MINDLIFT_API_ERROR", "Error al crear usuario", e)
            }
        }
    }


}



