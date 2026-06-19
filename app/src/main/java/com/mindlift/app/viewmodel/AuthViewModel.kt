package com.mindlift.app.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mindlift.app.model.UserEntity
import com.mindlift.app.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: UserRepository? = null) : ViewModel() {

    var currentUser by mutableStateOf<UserEntity?>(null)
        private set

    // Estado para saber si hay sesión activa
    var isLoggedIn by mutableStateOf(false)
        private set

    // --- TUS FUNCIONES ORIGINALES (INTACTAS) ---

    fun register(name: String, email: String) {
        viewModelScope.launch {
            val user = UserEntity(
                id = java.util.UUID.randomUUID().toString(),
                name = name,
                email = email
            )
            repo?.register(user)
            currentUser = user
            isLoggedIn = true   // ✅ Esto sigue funcionando igual
        }
    }

    fun login(email: String) {
        viewModelScope.launch {
            val found = repo?.findByEmail(email)
            currentUser = found
            isLoggedIn = found != null
        }
    }

    fun logout() {
        currentUser = null
        isLoggedIn = false
    }

    // --- PERSISTENCIA ---
    // Esta función permite al MainActivity avisar que ya había sesión guardada en disco
    fun setLoginState(state: Boolean) {
        isLoggedIn = state
    }
}