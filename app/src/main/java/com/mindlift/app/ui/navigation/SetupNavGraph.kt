package com.mindlift.app.ui.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.mindlift.app.ui.screens.*
import com.mindlift.app.viewmodel.AuthViewModel
import com.mindlift.app.viewmodel.ExercisesViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    startDestination: String,
    authViewModel: AuthViewModel,
    exercisesViewModel: ExercisesViewModel
) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)

    fun saveSession(role: String) {
        prefs.edit()
            .putBoolean("esta_logueado", true)
            .putString("rol", role)
            .apply()
        authViewModel.setLoginState(true)
    }

    fun logout() {
        prefs.edit().clear().apply()
        authViewModel.logout()
        navController.navigate(NavRoutes.LANDING) { popUpTo(0) { inclusive = true } }
    }

    NavHost(navController = navController, startDestination = startDestination) {
        composable(NavRoutes.LANDING) { MindLiftLandingScreen(navController) }

        composable(NavRoutes.LOGIN) {
            MindLiftLoginScreen(navController = navController, onRoleSelected = { role -> saveSession(role) })
        }

        composable(NavRoutes.REGISTER) {
            MindLiftRegisterScreen(navController = navController, onRoleSelected = { role -> saveSession(role) })
        }

        composable(NavRoutes.PATIENT_HOME) { PatientHomeScreen(navController, onLogout = { logout() }) }
        composable(NavRoutes.PROFESSIONAL_HOME) { ProfessionalHomeScreen(navController, onLogout = { logout() }) }
        composable(NavRoutes.PATIENT_FORM) { PatientFormScreen(navController) }
        composable(NavRoutes.PATIENT_ROUTINE) { PatientRoutineScreen(navController) }
        composable(NavRoutes.PATIENT_PROGRESS) { PatientProgressScreen(navController) }
        composable(NavRoutes.PATIENT_AI) { PatientAiScreen(navController) }
        composable(NavRoutes.PROFESSIONAL_PATIENTS) { ProfessionalPatientsScreen(navController) }
        composable("${NavRoutes.PATIENT_DETAIL}/{rut}") { entry ->
            PatientDetailScreen(navController, entry.arguments?.getString("rut"))
        }
        composable(NavRoutes.PROFESSIONAL_ROUTINES) { ProfessionalRoutinesScreen(navController) }
        composable(NavRoutes.ROUTINE_EDITOR) { RoutineEditorScreen(navController) }
        composable(NavRoutes.PROFESSIONAL_AI_REVIEW) { ProfessionalAiReviewScreen(navController) }
        composable(NavRoutes.PROFESSIONAL_PROFILE) { ProfessionalProfileScreen(navController) }
    }
}
