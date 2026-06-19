package com.mindlift.app

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.navigation.compose.rememberNavController
import com.mindlift.app.data.AppDatabase
import com.mindlift.app.repository.UserRepository
import com.mindlift.app.repository.RoutineRepository
import com.mindlift.app.ui.navigation.NavRoutes // <--- IMPORTANTE: Usamos tus rutas reales
import com.mindlift.app.ui.navigation.SetupNavGraph
import com.mindlift.app.ui.theme.MindLiftTheme
import com.mindlift.app.viewmodel.AuthVMFactory
import com.mindlift.app.viewmodel.AuthViewModel
import com.mindlift.app.viewmodel.ExercisesVMFactory
import com.mindlift.app.viewmodel.ExercisesViewModel


class MainActivity : ComponentActivity() {

    // --- Base de Datos ---
    private val db by lazy { AppDatabase.getInstance(this) }

    // --- Repositorios ---
    private val userRepo by lazy { UserRepository(db.userDao()) }
    private val routineRepo by lazy { RoutineRepository(db.routineDao()) }

    // --- ViewModels ---
    private val authVm by viewModels<AuthViewModel> { AuthVMFactory(userRepo) }
    private val exVm by viewModels<ExercisesViewModel> { ExercisesVMFactory(routineRepo) }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // 1. PERSISTENCIA: Leemos si el usuario ya estaba logueado
        val preferences = getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)
        val estaLogueado = preferences.getBoolean("esta_logueado", false)
        val rolGuardado = preferences.getString("rol", "patient") ?: "patient"

        // 2. RAM: Si estaba logueado, actualizamos el ViewModel para que no nos expulse
        if (estaLogueado) {
            authVm.setLoginState(true)
        }

        setContent {
            MindLiftTheme {
                Surface(color = MaterialTheme.colors.background) {
                    val navController = rememberNavController()

                    // 3. NAVEGACIÓN: Decidimos dónde arrancar usando NavRoutes
                    val destinoInicial = if (estaLogueado) {
                        if (rolGuardado == "professional") NavRoutes.PROFESSIONAL_HOME else NavRoutes.PATIENT_HOME
                    } else NavRoutes.LANDING

                    SetupNavGraph(
                        navController = navController,
                        startDestination = destinoInicial, // Pasamos el destino correcto
                        authViewModel = authVm,
                        exercisesViewModel = exVm
                    )
                }
            }
        }
    }
}