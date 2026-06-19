package com.mindlift.app.ui.navigation

object NavRoutes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val LANDING = "landing"
    const val PATIENT_HOME = "patient_home"
    const val PROFESSIONAL_HOME = "professional_home"
    const val PATIENT_FORM = "patient_form"
    const val PATIENT_ROUTINE = "patient_routine"
    const val PATIENT_PROGRESS = "patient_progress"
    const val PATIENT_AI = "patient_ai"
    const val PROFESSIONAL_PATIENTS = "professional_patients"
    const val PROFESSIONAL_ROUTINES = "professional_routines"
    const val PROFESSIONAL_AI_REVIEW = "professional_ai_review"
    const val PROFESSIONAL_PROFILE = "professional_profile"
    const val PATIENT_DETAIL = "patient_detail"
    const val ROUTINE_EDITOR = "routine_editor"

    // Alias internos para compatibilidad de navegación local.
    const val HOME = PATIENT_HOME
    const val EXERCISES = PATIENT_ROUTINE
    const val ROUTINE = ROUTINE_EDITOR
}
