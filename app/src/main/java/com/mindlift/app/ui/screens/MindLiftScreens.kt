package com.mindlift.app.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.Chip
import androidx.compose.material.ChipDefaults
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.Divider
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mindlift.app.ui.navigation.NavRoutes
import com.mindlift.app.ui.theme.MindLiftBackground
import com.mindlift.app.ui.theme.MindLiftMuted
import com.mindlift.app.ui.theme.MindLiftBorder
import com.mindlift.app.ui.theme.MindLiftHeroEnd
import com.mindlift.app.ui.theme.MindLiftHeroStart
import com.mindlift.app.ui.theme.MindLiftSoftBlue
import com.mindlift.app.ui.theme.MindLiftSoftCream
import com.mindlift.app.ui.theme.MindLiftSoftMint
import com.mindlift.app.ui.theme.RiskHigh
import com.mindlift.app.ui.theme.RiskLow
import com.mindlift.app.ui.theme.RiskMedium
import com.mindlift.app.network.MindLiftApiRepository
import com.mindlift.app.network.PacienteResponse
import com.mindlift.app.network.ProfesionalResponse
import com.mindlift.app.network.LoginResponse
import kotlinx.coroutines.launch

private data class Patient(
    val name: String,
    val rut: String,
    val age: Int,
    val birthDate: String,
    val weight: String,
    val height: String,
    val phone: String,
    val email: String,
    val address: String,
    val emergencyContact: String,
    val emergencyPhone: String,
    val chronicDiseases: String,
    val physicalProblems: String,
    val disability: String,
    val mobility: String,
    val pain: Int,
    val risk: String,
    val affectedZone: String,
    val medications: String,
    val previousSurgeries: String,
    val allergies: String,
    val treatmentGoal: String,
    val availableFrequency: String,
    val medicalNotes: String,
    val restrictions: String
)

private data class Professional(
    val name: String,
    val specialty: String,
    val registrationNumber: String,
    val email: String,
    val phone: String,
    val experienceArea: String,
    val availability: String,
    val internalNotes: String
)

private data class ExerciseItem(
    val name: String,
    val description: String,
    val difficulty: String,
    val type: String,
    val zone: String,
    val duration: String,
    val frequency: String,
    val material: String,
    val initialPosition: String,
    val steps: String,
    val alerts: String
)

private data class RoutineItem(
    val title: String,
    val patient: String,
    val frequency: String,
    val observations: String,
    val exercises: List<ExerciseItem>
)

private data class ProgressEntry(
    val patient: String,
    val completedRoutine: Boolean,
    val pain: String,
    val comment: String,
    val date: String
)

private data class AiReview(
    val patient: String,
    val patientQuestion: String,
    val suggestedAnswer: String,
    val patientData: String,
    val status: String,
    val finalObservation: String = ""
)

private data class RegisterSection(
    val title: String,
    val description: String,
    val fields: List<String>
)

private object MindLiftLocalStore {
    val patients = mutableStateListOf(
        Patient("María González", "12.345.678-9", 68, "12/04/1958", "72 kg", "1.58 m", "+56 9 1111 2222", "maria@correo.cl", "Santiago", "Ana González", "+56 9 3333 4444", "Artrosis, hipertensión", "Dolor de rodilla", "No", "Media", 4, "Medio", "Rodilla derecha", "Losartán", "Sin cirugías recientes", "No refiere", "Mejorar marcha y reducir dolor", "3 veces por semana", "Camina con apoyo ocasional", "Evitar impacto y flexión profunda"),
        Patient("Juan Pérez", "18.222.111-3", 74, "03/09/1952", "80 kg", "1.70 m", "+56 9 2222 3333", "juan@correo.cl", "La Florida", "Pedro Pérez", "+56 9 5555 6666", "Diabetes tipo 2", "Post cirugía de cadera", "Movilidad reducida", "Baja", 6, "Alto", "Cadera izquierda", "Metformina", "Cirugía de cadera", "Penicilina", "Recuperar independencia básica", "5 veces por semana", "Requiere supervisión familiar", "Supervisión permanente"),
        Patient("Camila Rojas", "20.111.333-5", 45, "24/01/1981", "65 kg", "1.64 m", "+56 9 7777 8888", "camila@correo.cl", "Ñuñoa", "Luis Rojas", "+56 9 9999 0000", "No refiere", "Dolor lumbar crónico", "No", "Alta", 3, "Bajo", "Zona lumbar", "Analgésicos ocasionales", "Cesárea", "No refiere", "Fortalecer zona media", "4 veces por semana", "Trabajo sedentario", "Evitar cargas altas")
    )

    val professional = mutableStateOf(
        Professional("Klgo. Sebastián Morales", "Rehabilitación musculoesquelética", "SIM-2026-001", "profesional@mindlift.cl", "+56 9 1234 5678", "Adultos mayores, movilidad reducida y dolor crónico", "Lunes a viernes, 09:00 a 17:00", "Profesional demo local")
    )

    val exercises = listOf(
        ExerciseItem("Movilidad de tobillo sentado", "Movimiento suave para activar circulación y articulación.", "Baja", "Movilidad", "Tobillo", "8 minutos", "4 veces por semana", "Silla firme", "Sentado con espalda apoyada", "Mover el tobillo hacia arriba, abajo y círculos lentos.", "Detener si aparece dolor intenso o mareo."),
        ExerciseItem("Elevación de pierna asistida", "Fortalece cuádriceps con control y baja carga.", "Media", "Fortalecimiento", "Rodilla", "3 series de 8", "3 veces por semana", "Colchoneta", "Acostado o sentado con apoyo", "Elevar la pierna lentamente, mantener 2 segundos y bajar controlado.", "No realizar con dolor agudo o inflamación."),
        ExerciseItem("Respiración y elongación cervical", "Ejercicio relajante para postura y tensión superior.", "Baja", "Flexibilidad", "Cuello y hombros", "5 minutos", "Diario", "Sin material", "Sentado, cuello relajado", "Respirar profundo y realizar inclinaciones suaves de cuello.", "Detener si aumenta el hormigueo."),
        ExerciseItem("Marcha supervisada en casa", "Caminata corta con pausas, ideal para adultos mayores.", "Baja", "Funcional", "Piernas", "10 minutos", "5 veces por semana", "Bastón si aplica", "De pie con calzado seguro", "Caminar tramos cortos, descansar y mantener apoyo cerca.", "Detener ante falta de aire o pérdida de equilibrio.")
    )

    val routines = mutableStateListOf(
        RoutineItem("Rutina segura de rodilla", "María González", "3 veces por semana", "Ejercicios controlados, sin impacto.", exercises.take(2)),
        RoutineItem("Movilidad inicial post cirugía", "Juan Pérez", "5 veces por semana", "Baja intensidad y supervisión familiar.", listOf(exercises[0], exercises[3]))
    )

    val progress = mutableStateListOf(
        ProgressEntry("María González", true, "3", "Completó rutina con molestia leve.", "08/06/2026"),
        ProgressEntry("Juan Pérez", false, "6", "Pendiente por dolor en cadera.", "08/06/2026")
    )

    val aiReviews = mutableStateListOf(
        AiReview("María González", "¿Puedo aumentar las repeticiones si no siento dolor?", "Mantener la carga actual una semana más y consultar evolución.", "Riesgo medio, artrosis de rodilla, dolor 4/10.", "Pendiente"),
        AiReview("Juan Pérez", "Me dolió la cadera después de caminar", "Detener la rutina y esperar evaluación profesional.", "Riesgo alto, post cirugía de cadera, dolor 6/10.", "Pendiente")
    )

    fun addPatient(values: Map<String, String>) {
        val painValue = values["Nivel de dolor actual"]?.toIntOrNull() ?: 0
        val risk = when {
            painValue >= 7 || values["Nivel de movilidad"].orEmpty().contains("baja", true) -> "Alto"
            painValue >= 4 || values["Nivel de movilidad"].orEmpty().contains("media", true) -> "Medio"
            else -> "Bajo"
        }
        patients.add(
            Patient(
                name = values["Nombre completo"].orEmpty().ifBlank { "Paciente nuevo" },
                rut = values["RUT"].orEmpty().ifBlank { "Sin RUT ${patients.size + 1}" },
                age = values["Edad"]?.toIntOrNull() ?: 0,
                birthDate = values["Fecha de nacimiento"].orEmpty(),
                weight = values["Peso"].orEmpty(),
                height = values["Estatura"].orEmpty(),
                phone = values["Teléfono"].orEmpty(),
                email = values["Correo"].orEmpty(),
                address = values["Dirección"].orEmpty(),
                emergencyContact = values["Contacto de emergencia"].orEmpty(),
                emergencyPhone = values["Teléfono emergencia"].orEmpty(),
                chronicDiseases = values["Enfermedades crónicas"].orEmpty(),
                physicalProblems = values["Problemas físicos"].orEmpty(),
                disability = values["Discapacidad o movilidad reducida"].orEmpty(),
                mobility = values["Nivel de movilidad"].orEmpty(),
                pain = painValue,
                risk = risk,
                affectedZone = values["Zona afectada"].orEmpty(),
                medications = values["Medicamentos"].orEmpty(),
                previousSurgeries = values["Cirugías previas"].orEmpty(),
                allergies = values["Alergias"].orEmpty(),
                treatmentGoal = values["Objetivo del tratamiento"].orEmpty(),
                availableFrequency = values["Frecuencia disponible"].orEmpty(),
                medicalNotes = values["Observaciones médicas"].orEmpty(),
                restrictions = values["Restricciones médicas"].orEmpty()
            )
        )
    }

    fun updateProfessional(values: Map<String, String>) {
        professional.value = Professional(
            values["Nombre completo"].orEmpty().ifBlank { professional.value.name },
            values["Especialidad"].orEmpty().ifBlank { professional.value.specialty },
            values["N° registro profesional"].orEmpty().ifBlank { professional.value.registrationNumber },
            values["Correo"].orEmpty().ifBlank { professional.value.email },
            values["Teléfono"].orEmpty().ifBlank { professional.value.phone },
            values["Área de experiencia"].orEmpty().ifBlank { professional.value.experienceArea },
            values["Disponibilidad horaria"].orEmpty().ifBlank { professional.value.availability },
            values["Observaciones internas"].orEmpty().ifBlank { professional.value.internalNotes }
        )
    }

    fun setProfessionalFromApi(profesional: ProfesionalResponse) {
        professional.value = Professional(
            profesional.nombreCompleto.orEmpty().ifBlank { professional.value.name },
            profesional.especialidad.orEmpty().ifBlank { professional.value.specialty },
            profesional.numeroRegistro.orEmpty().ifBlank { professional.value.registrationNumber },
            profesional.correo.orEmpty().ifBlank { professional.value.email },
            profesional.telefono.orEmpty().ifBlank { professional.value.phone },
            profesional.areaExperiencia.orEmpty().ifBlank { professional.value.experienceArea },
            profesional.disponibilidad.orEmpty().ifBlank { professional.value.availability },
            profesional.observaciones.orEmpty().ifBlank { professional.value.internalNotes }
        )
    }

    fun setPatientFromApi(paciente: PacienteResponse) {
        val existing = patients.indexOfFirst { it.rut == paciente.rut || it.email == paciente.correo }
        val item = Patient(
            name = paciente.nombreCompleto.orEmpty().ifBlank { "Paciente MindLift" },
            rut = paciente.rut.orEmpty().ifBlank { "Sin RUT" },
            age = paciente.edad ?: 0,
            birthDate = "",
            weight = "",
            height = "",
            phone = paciente.telefono.orEmpty(),
            email = paciente.correo.orEmpty(),
            address = "",
            emergencyContact = "",
            emergencyPhone = "",
            chronicDiseases = "",
            physicalProblems = "",
            disability = "",
            mobility = paciente.nivelMovilidad.orEmpty(),
            pain = paciente.nivelDolor ?: 0,
            risk = paciente.nivelRiesgo.orEmpty().lowercase().replaceFirstChar { it.uppercase() }.ifBlank { "Bajo" },
            affectedZone = "",
            medications = "",
            previousSurgeries = "",
            allergies = "",
            treatmentGoal = paciente.objetivoTratamiento.orEmpty(),
            availableFrequency = "",
            medicalNotes = "",
            restrictions = ""
        )
        if (existing >= 0) patients[existing] = item else patients.add(item)
    }
}

private fun saveBackendSession(
    context: Context,
    role: String,
    username: String?,
    displayName: String?,
    pacienteId: Long?,
    profesionalId: Long?
) {
    context.getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)
        .edit()
        .putBoolean("esta_logueado", true)
        .putString("rol", role)
        .putString("session_username", username.orEmpty())
        .putString("session_name", displayName.orEmpty())
        .putLong("paciente_id", pacienteId ?: -1L)
        .putLong("profesional_id", profesionalId ?: -1L)
        .apply()
}

private fun readableNameFromEmail(email: String?): String {
    return email
        ?.substringBefore("@")
        ?.replace(".", " ")
        ?.replace("_", " ")
        ?.split(" ")
        ?.joinToString(" ") { part -> part.replaceFirstChar { it.uppercase() } }
        ?.ifBlank { "Usuario MindLift" }
        ?: "Usuario MindLift"
}

@Composable
private fun MindLiftScaffold(title: String, navController: NavController? = null, content: @Composable () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, fontWeight = FontWeight.Bold) },
                backgroundColor = MaterialTheme.colors.primary,
                contentColor = Color.White,
                elevation = 0.dp,
                navigationIcon = if (navController != null) {
                    { TextButton(onClick = { navController.popBackStack() }) { Text("Volver", color = Color.White, fontWeight = FontWeight.SemiBold) } }
                } else null
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(MindLiftBackground, Color.White)))
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) { content() }
    }
}

@Composable
private fun SectionCard(title: String, text: String? = null, content: @Composable (() -> Unit)? = null) {
    Card(
        elevation = 6.dp,
        shape = MaterialTheme.shapes.large,
        backgroundColor = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp)
            .border(BorderStroke(1.dp, MindLiftBorder), MaterialTheme.shapes.large)
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = MaterialTheme.typography.h6, color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold)
            if (text != null) Text(text, style = MaterialTheme.typography.body2, lineHeight = 21.sp, color = Color(0xFF42505A))
            if (content != null) content()
        }
    }
}

@Composable
private fun MiniSection(title: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MindLiftSoftMint.copy(alpha = 0.45f))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(title, style = MaterialTheme.typography.subtitle1, color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold)
        content()
    }
}

@Composable
private fun InfoRow(label: String, value: String, important: Boolean = false) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(label, style = MaterialTheme.typography.caption, color = MindLiftMuted, fontWeight = FontWeight.SemiBold)
        Text(
            value.ifBlank { "No informado" },
            style = MaterialTheme.typography.body1,
            lineHeight = 21.sp,
            color = if (important) MaterialTheme.colors.primary else Color(0xFF263238),
            fontWeight = if (important) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun InfoGrid(vararg items: Pair<String, String>) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.toList().chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { item ->
                    Box(modifier = Modifier.weight(1f)) { InfoRow(item.first, item.second) }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun HighlightNote(title: String, text: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(MindLiftSoftBlue.copy(alpha = 0.55f))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(title, color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold)
        Text(text, style = MaterialTheme.typography.body2, lineHeight = 20.sp, color = Color(0xFF42505A))
    }
}

@Composable
private fun HeroCard(title: String, subtitle: String, label: String? = null) {
    Card(elevation = 7.dp, shape = MaterialTheme.shapes.large, modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(MindLiftHeroStart, MindLiftHeroEnd)))
                .padding(22.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (label != null) {
                    Text(label, color = Color.White.copy(alpha = 0.88f), fontWeight = FontWeight.SemiBold)
                }
                Text(title, style = MaterialTheme.typography.h4, color = Color.White, lineHeight = 34.sp)
                Text(subtitle, style = MaterialTheme.typography.body1, color = Color.White.copy(alpha = 0.92f), lineHeight = 22.sp)
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(elevation = 3.dp, shape = MaterialTheme.shapes.medium, backgroundColor = MindLiftSoftMint, modifier = modifier) {
        Column(Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.h5, color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold)
            Text(title, style = MaterialTheme.typography.caption, textAlign = TextAlign.Center)
        }
    }
}

@Composable
private fun PrimaryButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(54.dp),
        colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.primary, contentColor = Color.White),
        elevation = ButtonDefaults.elevation(defaultElevation = 4.dp, pressedElevation = 1.dp),
        shape = MaterialTheme.shapes.medium
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@Composable
private fun SecondaryButton(text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(54.dp),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.5.dp, MaterialTheme.colors.primary)
    ) { Text(text, fontWeight = FontWeight.SemiBold) }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun RiskChip(risk: String) {
    val color = when (risk) { "Alto" -> RiskHigh; "Medio" -> RiskMedium; else -> RiskLow }
    Chip(onClick = {}, colors = ChipDefaults.chipColors(backgroundColor = color.copy(alpha = 0.12f))) {
        Text("Riesgo $risk", color = color, fontWeight = FontWeight.Bold)
    }
}


@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun StatusChip(status: String) {
    val color = when (status) {
        "Aprobada" -> RiskLow
        "Modificada" -> RiskMedium
        "Rechazada" -> RiskHigh
        else -> MaterialTheme.colors.primary
    }
    Chip(onClick = {}, colors = ChipDefaults.chipColors(backgroundColor = color.copy(alpha = 0.12f))) {
        Text(status, color = color, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ExpandableFormSection(
    section: RegisterSection,
    values: Map<String, String>,
    onValueChange: (String, String) -> Unit,
    initiallyExpanded: Boolean = false
) {
    var expanded by rememberSaveable(section.title) { mutableStateOf(initiallyExpanded) }
    val completed = section.fields.count { !values[it].isNullOrBlank() }

    Card(
        elevation = if (expanded) 7.dp else 3.dp,
        shape = MaterialTheme.shapes.large,
        backgroundColor = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .border(BorderStroke(1.dp, MindLiftBorder), MaterialTheme.shapes.large)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(section.title, style = MaterialTheme.typography.h6, color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold)
                    Text(section.description, style = MaterialTheme.typography.body2, color = MindLiftMuted, lineHeight = 19.sp)
                    Text("Campos completados: $completed/${section.fields.size}", style = MaterialTheme.typography.caption, color = MaterialTheme.colors.primary, fontWeight = FontWeight.SemiBold)
                }
                Text(if (expanded) "▲" else "▼", color = MaterialTheme.colors.primary, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }

            if (expanded) {
                Divider(color = MindLiftBorder)
                section.fields.forEach { label ->
                    OutlinedTextField(
                        value = values[label] ?: "",
                        onValueChange = { onValueChange(label, it) },
                        label = { Text(label) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = if (label.contains("Observaciones", true) || label.contains("Restricciones", true) || label.contains("Objetivo", true)) 2 else 1
                    )
                }
            }
        }
    }
}

@Composable
fun MindLiftLandingScreen(navController: NavController) {
    MindLiftScaffold("MindLift") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                HeroCard(
                    title = "Ejercicio terapéutico seguro",
                    subtitle = "Rehabilitación, movilidad reducida y acompañamiento profesional para pacientes y adultos mayores.",
                    label = "MindLift"
                )
                Spacer(Modifier.height(14.dp))
                PrimaryButton("Iniciar sesión", { navController.navigate(NavRoutes.LOGIN) })
                Spacer(Modifier.height(8.dp))
                SecondaryButton("Crear cuenta", { navController.navigate(NavRoutes.REGISTER) })
            }
            item { SectionCard("Servicio profesional", "Rutinas seguras según condición, movilidad, dolor y nivel de riesgo.") }
            item { SectionCard("Datos locales", "Esta versión usa backend local para registro y login. Rutinas, progreso e IA siguen disponibles como demo local.") }
        }
    }
}

@Composable
fun MindLiftLoginScreen(navController: NavController, onRoleSelected: (String) -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var role by rememberSaveable { mutableStateOf("patient") }
    var loading by rememberSaveable { mutableStateOf(false) }
    var message by rememberSaveable { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    fun openHome(selectedRole: String) {
        onRoleSelected(selectedRole)
        navController.navigate(if (selectedRole == "patient") NavRoutes.PATIENT_HOME else NavRoutes.PROFESSIONAL_HOME) {
            popUpTo(0) { inclusive = true }
        }
    }

    MindLiftScaffold("Iniciar sesión") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                HeroCard(
                    "Acceso MindLift",
                    "Ingresa con usuario real desde MySQL. Para pruebas: paciente@test.cl / 1234 o profesional@test.cl / 1234.",
                    "Login local con backend"
                )
            }
            item { OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Correo") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Contraseña") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth()) }
            item {
                PrimaryButton(if (loading) "Validando..." else "Entrar con backend", {
                    if (!loading) {
                        if (email.isBlank() || password.isBlank()) {
                            message = "Ingresa correo y contraseña."
                        } else {
                            loading = true
                            message = "Validando credenciales en backend local..."
                            scope.launch {
                                val result = MindLiftApiRepository.login(email, password)
                                loading = false
                                result.fold(
                                    onSuccess = { response ->
                                        val selectedRole = when (response.rol?.uppercase()) {
                                            "PROFESIONAL", "PROFESSIONAL" -> "professional"
                                            else -> "patient"
                                        }

                                        if (selectedRole == "professional" && response.profesionalId != null) {
                                            MindLiftApiRepository.obtenerProfesional(response.profesionalId).onSuccess { profesional ->
                                                MindLiftLocalStore.setProfessionalFromApi(profesional)
                                                saveBackendSession(
                                                    context = context,
                                                    role = selectedRole,
                                                    username = response.username,
                                                    displayName = profesional.nombreCompleto ?: readableNameFromEmail(response.username),
                                                    pacienteId = response.pacienteId,
                                                    profesionalId = response.profesionalId
                                                )
                                            }.onFailure {
                                                saveBackendSession(context, selectedRole, response.username, readableNameFromEmail(response.username), response.pacienteId, response.profesionalId)
                                            }
                                        } else if (selectedRole == "patient" && response.pacienteId != null) {
                                            MindLiftApiRepository.obtenerPaciente(response.pacienteId).onSuccess { paciente ->
                                                MindLiftLocalStore.setPatientFromApi(paciente)
                                                saveBackendSession(
                                                    context = context,
                                                    role = selectedRole,
                                                    username = response.username,
                                                    displayName = paciente.nombreCompleto ?: readableNameFromEmail(response.username),
                                                    pacienteId = response.pacienteId,
                                                    profesionalId = response.profesionalId
                                                )
                                            }.onFailure {
                                                saveBackendSession(context, selectedRole, response.username, readableNameFromEmail(response.username), response.pacienteId, response.profesionalId)
                                            }
                                        } else {
                                            saveBackendSession(context, selectedRole, response.username, readableNameFromEmail(response.username), response.pacienteId, response.profesionalId)
                                        }

                                        message = "Login correcto como ${response.rol ?: selectedRole}."
                                        openHome(selectedRole)
                                    },
                                    onFailure = { error ->
                                        message = "No se pudo iniciar sesión: ${error.message}"
                                    }
                                )
                            }
                        }
                    }
                })
            }
            if (message.isNotBlank()) {
                item { SectionCard("Estado del login", message) }
            }
            item {
                SectionCard("Acceso demo de respaldo", "Úsalo solo si el backend local está apagado o quieres mostrar la navegación sin validar credenciales.") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(onClick = { role = "patient" }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(backgroundColor = if (role == "patient") MaterialTheme.colors.primary else Color.White)) { Text("Paciente", color = if (role == "patient") Color.White else MaterialTheme.colors.primary) }
                        Button(onClick = { role = "professional" }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(backgroundColor = if (role == "professional") MaterialTheme.colors.primary else Color.White)) { Text("Profesional", color = if (role == "professional") Color.White else MaterialTheme.colors.primary) }
                    }
                    Spacer(Modifier.height(8.dp))
                    SecondaryButton("Entrar demo", { openHome(role) })
                }
            }
            item { TextButton(onClick = { navController.navigate(NavRoutes.REGISTER) }) { Text("Crear una cuenta nueva") } }
        }
    }
}

@Composable
fun MindLiftRegisterScreen(navController: NavController, onRoleSelected: (String) -> Unit) {
    val context = LocalContext.current
    var role by rememberSaveable { mutableStateOf("patient") }
    var values by rememberSaveable { mutableStateOf(mapOf<String, String>()) }
    var saving by rememberSaveable { mutableStateOf(false) }
    var saveMessage by rememberSaveable { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    val patientSections = remember {
        listOf(
            RegisterSection(
                title = "👤 Información personal",
                description = "Datos básicos para identificar al paciente.",
                fields = listOf("Nombre completo", "RUT", "Edad", "Fecha de nacimiento", "Peso", "Estatura")
            ),
            RegisterSection(
                title = "📞 Contacto",
                description = "Datos de comunicación y contacto de emergencia.",
                fields = listOf("Teléfono", "Correo", "Dirección", "Contacto de emergencia", "Teléfono emergencia")
            ),
            RegisterSection(
                title = "🏥 Antecedentes de salud",
                description = "Información clínica relevante para una rutina segura.",
                fields = listOf("Enfermedades crónicas", "Medicamentos", "Cirugías previas", "Alergias", "Observaciones médicas")
            ),
            RegisterSection(
                title = "♿ Condición física y movilidad",
                description = "Limitaciones actuales, dolor y zona afectada.",
                fields = listOf("Problemas físicos", "Discapacidad o movilidad reducida", "Nivel de movilidad", "Nivel de dolor actual", "Zona afectada")
            ),
            RegisterSection(
                title = "🎯 Objetivos y disponibilidad",
                description = "Meta terapéutica, frecuencia y restricciones indicadas.",
                fields = listOf("Objetivo del tratamiento", "Frecuencia disponible", "Restricciones médicas")
            )
        )
    }

    val professionalSections = remember {
        listOf(
            RegisterSection(
                title = "👨‍⚕️ Datos profesionales",
                description = "Identificación del kinesiólogo o profesional de salud.",
                fields = listOf("Nombre completo", "Especialidad", "N° registro profesional")
            ),
            RegisterSection(
                title = "📞 Contacto profesional",
                description = "Canales de contacto para la plataforma.",
                fields = listOf("Correo", "Teléfono")
            ),
            RegisterSection(
                title = "🗓️ Experiencia y disponibilidad",
                description = "Información útil para organizar la atención simulada.",
                fields = listOf("Área de experiencia", "Disponibilidad horaria", "Observaciones internas")
            )
        )
    }

    val sections = if (role == "patient") patientSections else professionalSections
    val completedSections = sections.count { section -> section.fields.any { !values[it].isNullOrBlank() } }

    MindLiftScaffold("Registro MindLift", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                SectionCard("Tipo de cuenta") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { role = "patient"; values = emptyMap(); saveMessage = "" },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(backgroundColor = if (role == "patient") MaterialTheme.colors.primary else Color.White)
                        ) { Text("Paciente", color = if (role == "patient") Color.White else MaterialTheme.colors.primary) }
                        Button(
                            onClick = { role = "professional"; values = emptyMap(); saveMessage = "" },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(backgroundColor = if (role == "professional") MaterialTheme.colors.primary else Color.White)
                        ) { Text("Profesional", color = if (role == "professional") Color.White else MaterialTheme.colors.primary) }
                    }
                }
            }
            item {
                HeroCard(
                    if (role == "patient") "Registro del paciente" else "Registro profesional",
                    "Completa la información por categorías. Toca cada sección para desplegar sus campos.",
                    "${completedSections}/${sections.size} secciones iniciadas"
                )
            }
            items(sections) { section ->
                ExpandableFormSection(
                    section = section,
                    values = values,
                    onValueChange = { label, value -> values = values + (label to value) },
                    initiallyExpanded = section == sections.first()
                )
            }
            if (role == "patient") {
                item {
                    SectionCard("⚠️ Evaluación de riesgo físico") {
                        Text("El nivel de riesgo se calcula automáticamente al guardar, usando el nivel de dolor y movilidad.", style = MaterialTheme.typography.body2, color = Color(0xFF42505A), lineHeight = 20.sp)
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            StatCard("Bajo", "🟢", Modifier.weight(1f))
                            StatCard("Medio", "🟠", Modifier.weight(1f))
                            StatCard("Alto", "🔴", Modifier.weight(1f))
                        }
                    }
                }
            }
            if (saveMessage.isNotBlank()) {
                item { SectionCard("Estado del registro", saveMessage) }
            }
            item {
                PrimaryButton(if (saving) "Guardando..." else "Guardar registro", {
                    if (!saving) {
                        saving = true
                        saveMessage = "Conectando con backend local..."
                        scope.launch {
                            val result = if (role == "patient") {
                                MindLiftLocalStore.addPatient(values)
                                MindLiftApiRepository.crearPacienteDesdeFormulario(values)
                            } else {
                                MindLiftLocalStore.updateProfessional(values)
                                MindLiftApiRepository.crearProfesionalDesdeFormulario(values)
                            }

                            saving = false
                            result.fold(
                                onSuccess = {
                                    val username = values["Correo"].orEmpty()
                                    val displayName = values["Nombre completo"].orEmpty().ifBlank { readableNameFromEmail(username) }
                                    saveBackendSession(
                                        context = context,
                                        role = role,
                                        username = username,
                                        displayName = displayName,
                                        pacienteId = null,
                                        profesionalId = null
                                    )
                                    saveMessage = "Registro guardado en MySQL correctamente. También se creó usuario de acceso. Contraseña inicial: 1234."
                                    onRoleSelected(role)
                                    navController.navigate(if (role == "patient") NavRoutes.PATIENT_HOME else NavRoutes.PROFESSIONAL_HOME) { popUpTo(0) { inclusive = true } }
                                },
                                onFailure = { error ->
                                    saveMessage = "No se pudo guardar en backend. Revisa que Spring Boot esté activo. Detalle: ${error.message}"
                                }
                            )
                        }
                    }
                })
            }
        }
    }
}

@Composable
fun PatientHomeScreen(navController: NavController, onLogout: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)
    val currentPatient = MindLiftLocalStore.patients.last()
    val sessionName = prefs.getString("session_name", "").orEmpty().ifBlank { currentPatient.name }
    val sessionUsername = prefs.getString("session_username", "").orEmpty()
    MindLiftScaffold("Panel paciente") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { HeroCard("Hola, $sessionName", "Revisa tu rutina, registra dolor o dificultad, ve progreso y envía dudas para revisión profesional.", "Panel paciente") }
            if (sessionUsername.isNotBlank()) {
                item { SectionCard("Sesión activa", "Correo: $sessionUsername") }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard("Dolor actual", "${currentPatient.pain}/10", Modifier.weight(1f))
                    StatCard("Movilidad", currentPatient.mobility.ifBlank { "Pendiente" }, Modifier.weight(1f))
                }
            }
            item { SectionCard("Estado actual") { RiskChip(currentPatient.risk); Text("Objetivo: ${currentPatient.treatmentGoal.ifBlank { "Pendiente" }}") } }
            item { PrimaryButton("Ver rutina asignada", { navController.navigate(NavRoutes.PATIENT_ROUTINE) }) }
            item { PrimaryButton("Registrar progreso y dolor", { navController.navigate(NavRoutes.PATIENT_PROGRESS) }) }
            item { PrimaryButton("Consultar duda a IA supervisada", { navController.navigate(NavRoutes.PATIENT_AI) }) }
            item { SecondaryButton("Actualizar ficha médica", { navController.navigate(NavRoutes.PATIENT_FORM) }) }
            item { SecondaryButton("Cerrar sesión", onLogout) }
        }
    }
}

@Composable
fun PatientRoutineScreen(navController: NavController) {
    var message by rememberSaveable { mutableStateOf("") }
    val currentPatient = MindLiftLocalStore.patients.last()
    val routine = MindLiftLocalStore.routines.lastOrNull { it.patient == currentPatient.name } ?: MindLiftLocalStore.routines.first()
    MindLiftScaffold("Mi rutina", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { SectionCard(routine.title, "Frecuencia: ${routine.frequency}\n${routine.observations}") }
            items(routine.exercises) { ex ->
                SectionCard(ex.name) {
                    Text(ex.description)
                    Text("Dificultad: ${ex.difficulty} | Zona: ${ex.zone}")
                    Text("Duración: ${ex.duration} | Frecuencia: ${ex.frequency}")
                    Text("Posición inicial: ${ex.initialPosition}")
                    Text("Pasos: ${ex.steps}")
                    Text("Alerta: ${ex.alerts}", color = RiskHigh)
                }
            }
            item { PrimaryButton("Marcar rutina como completada", { MindLiftLocalStore.progress.add(ProgressEntry(currentPatient.name, true, currentPatient.pain.toString(), "Rutina marcada como completada por paciente.", "Hoy")); message = "Rutina completada y guardada localmente." }) }
            if (message.isNotBlank()) item { SectionCard("Guardado", message) }
        }
    }
}

@Composable
fun PatientProgressScreen(navController: NavController) {
    var pain by rememberSaveable { mutableStateOf("") }
    var comment by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    val currentPatient = MindLiftLocalStore.patients.last()
    val entries = MindLiftLocalStore.progress.filter { it.patient == currentPatient.name }
    MindLiftScaffold("Seguimiento", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { SectionCard("Resumen", "Rutinas completadas: ${entries.count { it.completedRoutine }} | Registros: ${entries.size}") }
            item { OutlinedTextField(value = pain, onValueChange = { pain = it }, label = { Text("Dolor después del ejercicio 0 a 10") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(value = comment, onValueChange = { comment = it }, label = { Text("Molestia, dificultad o comentario") }, modifier = Modifier.fillMaxWidth(), minLines = 3) }
            item { PrimaryButton("Guardar avance", { MindLiftLocalStore.progress.add(ProgressEntry(currentPatient.name, false, pain, comment, "Hoy")); message = "Avance registrado localmente."; pain = ""; comment = "" }) }
            if (message.isNotBlank()) item { SectionCard("Guardado", message) }
            items(entries.reversed()) { entry -> SectionCard("Registro ${entry.date}", "Dolor: ${entry.pain}/10\n${entry.comment}") }
        }
    }
}

@Composable
fun PatientAiScreen(navController: NavController) {
    var question by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    val currentPatient = MindLiftLocalStore.patients.last()
    MindLiftScaffold("Duda con IA supervisada", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { SectionCard("Importante", "La IA no entrega indicaciones finales directamente. Tu pregunta queda pendiente para revisión del kinesiólogo.") }
            item { OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Escribe tu duda") }, modifier = Modifier.fillMaxWidth(), minLines = 4) }
            item { PrimaryButton("Enviar a revisión profesional", { if (question.isNotBlank()) { MindLiftLocalStore.aiReviews.add(AiReview(currentPatient.name, question, "Respuesta sugerida pendiente de validación profesional.", "Riesgo ${currentPatient.risk}, dolor ${currentPatient.pain}/10, ${currentPatient.physicalProblems}", "Pendiente")); question = ""; message = "Tu duda quedó pendiente para revisión profesional." } }) }
            if (message.isNotBlank()) item { SectionCard("Enviado", message) }
        }
    }
}

@Composable
fun PatientFormScreen(navController: NavController) {
    MindLiftRegisterScreen(navController = navController, onRoleSelected = {})
}

@Composable
fun ProfessionalHomeScreen(navController: NavController, onLogout: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)
    val pending = MindLiftLocalStore.aiReviews.count { it.status == "Pendiente" }
    val sessionName = prefs.getString("session_name", "").orEmpty().ifBlank { MindLiftLocalStore.professional.value.name }
    val sessionUsername = prefs.getString("session_username", "").orEmpty()
    MindLiftScaffold("Panel profesional") {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                SectionCard("Perfil profesional") {
                    InfoRow("Nombre", sessionName, important = true)
                    InfoRow("Especialidad", MindLiftLocalStore.professional.value.specialty)
                    if (sessionUsername.isNotBlank()) InfoRow("Correo de sesión", sessionUsername)
                    HighlightNote("Trabajo del panel", "Gestiona pacientes, rutinas, progreso y respuestas IA supervisadas.")
                }
            }
            item {
                SectionCard("Resumen local") {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        StatCard("Pacientes", "${MindLiftLocalStore.patients.size}", Modifier.weight(1f))
                        StatCard("Rutinas", "${MindLiftLocalStore.routines.size}", Modifier.weight(1f))
                    }
                    StatCard("Revisión IA pendiente", "$pending", Modifier.fillMaxWidth())
                }
            }
            item { PrimaryButton("Ver pacientes", { navController.navigate(NavRoutes.PROFESSIONAL_PATIENTS) }) }
            item { PrimaryButton("Crear / editar rutinas", { navController.navigate(NavRoutes.PROFESSIONAL_ROUTINES) }) }
            item { PrimaryButton("Revisión IA", { navController.navigate(NavRoutes.PROFESSIONAL_AI_REVIEW) }) }
            item { SecondaryButton("Mi información profesional", { navController.navigate(NavRoutes.PROFESSIONAL_PROFILE) }) }
            item { SecondaryButton("Cerrar sesión", onLogout) }
        }
    }
}

@Composable
fun ProfessionalPatientsScreen(navController: NavController) {
    var query by rememberSaveable { mutableStateOf("") }
    val filtered = MindLiftLocalStore.patients.filter { it.name.contains(query, true) || it.rut.contains(query, true) || it.physicalProblems.contains(query, true) || it.chronicDiseases.contains(query, true) || it.risk.contains(query, true) }
    MindLiftScaffold("Pacientes", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item { OutlinedTextField(value = query, onValueChange = { query = it }, label = { Text("Buscar por nombre, RUT, condición o riesgo") }, modifier = Modifier.fillMaxWidth()) }
            items(filtered) { patient ->
                SectionCard(patient.name) {
                    Text("RUT: ${patient.rut} | Edad: ${patient.age}")
                    Text(patient.physicalProblems.ifBlank { patient.chronicDiseases })
                    RiskChip(patient.risk)
                    PrimaryButton("Ver ficha completa", { navController.navigate("${NavRoutes.PATIENT_DETAIL}/${patient.rut}") })
                }
            }
        }
    }
}

@Composable
fun PatientDetailScreen(navController: NavController, rut: String?) {
    val patient = MindLiftLocalStore.patients.firstOrNull { it.rut == rut } ?: MindLiftLocalStore.patients.first()
    val routines = MindLiftLocalStore.routines.filter { it.patient == patient.name }
    val progress = MindLiftLocalStore.progress.filter { it.patient == patient.name }
    MindLiftScaffold("Ficha paciente", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                SectionCard(patient.name) {
                    RiskChip(patient.risk)
                    InfoGrid(
                        "RUT" to patient.rut,
                        "Edad" to "${patient.age} años",
                        "Nacimiento" to patient.birthDate,
                        "Teléfono" to patient.phone,
                        "Correo" to patient.email,
                        "Dirección" to patient.address
                    )
                    HighlightNote("Contacto de emergencia", "${patient.emergencyContact} · ${patient.emergencyPhone}")
                }
            }
            item {
                SectionCard("Datos físicos") {
                    InfoGrid(
                        "Peso" to patient.weight,
                        "Estatura" to patient.height,
                        "Movilidad" to patient.mobility,
                        "Dolor actual" to "${patient.pain}/10",
                        "Zona afectada" to patient.affectedZone
                    )
                }
            }
            item {
                SectionCard("Condición de salud") {
                    MiniSection("Enfermedades y limitaciones") {
                        InfoRow("Enfermedades crónicas", patient.chronicDiseases)
                        InfoRow("Problemas físicos", patient.physicalProblems)
                        InfoRow("Discapacidad o movilidad reducida", patient.disability)
                    }
                    MiniSection("Antecedentes importantes") {
                        InfoRow("Medicamentos", patient.medications)
                        InfoRow("Cirugías previas", patient.previousSurgeries)
                        InfoRow("Alergias", patient.allergies)
                    }
                }
            }
            item {
                SectionCard("Objetivo y restricciones") {
                    InfoRow("Objetivo del tratamiento", patient.treatmentGoal, important = true)
                    InfoGrid("Frecuencia disponible" to patient.availableFrequency)
                    MiniSection("Indicaciones clínicas") {
                        InfoRow("Observaciones médicas", patient.medicalNotes)
                        InfoRow("Restricciones", patient.restrictions)
                    }
                }
            }
            item {
                SectionCard("Rutinas y seguimiento") {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        StatCard("Rutinas asignadas", "${routines.size}", Modifier.weight(1f))
                        StatCard("Registros", "${progress.size}", Modifier.weight(1f))
                    }
                    HighlightNote("Último dolor reportado", progress.lastOrNull()?.pain?.let { "$it/10" } ?: "Sin registro")
                }
            }
            item { PrimaryButton("Crear rutina personalizada", { navController.navigate(NavRoutes.ROUTINE_EDITOR) }) }
        }
    }
}

@Composable
fun ProfessionalRoutinesScreen(navController: NavController) {
    MindLiftScaffold("Rutinas", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(MindLiftLocalStore.routines) { routine ->
                SectionCard(routine.title) {
                    InfoGrid("Paciente" to routine.patient, "Frecuencia" to routine.frequency)
                    HighlightNote("Observaciones", routine.observations)
                    MiniSection("Ejercicios incluidos") {
                        routine.exercises.forEach { exercise ->
                            InfoRow(exercise.name, "${exercise.zone} · ${exercise.difficulty} · ${exercise.duration}")
                            Divider(color = MindLiftBorder)
                        }
                    }
                    SecondaryButton("Modificar rutina", { navController.navigate(NavRoutes.ROUTINE_EDITOR) })
                }
            }
            item { PrimaryButton("Crear nueva rutina", { navController.navigate(NavRoutes.ROUTINE_EDITOR) }) }
        }
    }
}

@Composable
fun RoutineEditorScreen(navController: NavController) {
    var title by rememberSaveable { mutableStateOf("Nueva rutina terapéutica") }
    var patient by rememberSaveable { mutableStateOf(MindLiftLocalStore.patients.first().name) }
    var frequency by rememberSaveable { mutableStateOf("3 veces por semana") }
    var notes by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf("") }
    val selected = remember { mutableStateListOf<ExerciseItem>() }
    MindLiftScaffold("Crear rutina", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item { OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Nombre de la rutina") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(value = patient, onValueChange = { patient = it }, label = { Text("Paciente") }, modifier = Modifier.fillMaxWidth()) }
            item { OutlinedTextField(value = frequency, onValueChange = { frequency = it }, label = { Text("Frecuencia semanal") }, modifier = Modifier.fillMaxWidth()) }
            item { SectionCard("Ejercicios seleccionados", selected.joinToString { it.name }.ifBlank { "Aún no hay ejercicios seleccionados." }) }
            items(MindLiftLocalStore.exercises) { ex ->
                SectionCard(ex.name) {
                    InfoGrid(
                        "Tipo" to ex.type,
                        "Zona" to ex.zone,
                        "Dificultad" to ex.difficulty,
                        "Tiempo" to ex.duration,
                        "Frecuencia" to ex.frequency,
                        "Material" to ex.material
                    )
                    HighlightNote("Alerta", ex.alerts)
                    SecondaryButton(if (selected.contains(ex)) "Quitar de rutina" else "Agregar a rutina", { if (selected.contains(ex)) selected.remove(ex) else selected.add(ex) })
                }
            }
            item { OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Series, repeticiones, duración y observaciones") }, modifier = Modifier.fillMaxWidth(), minLines = 4) }
            item { PrimaryButton("Guardar rutina local", { MindLiftLocalStore.routines.add(RoutineItem(title, patient, frequency, notes.ifBlank { "Sin observaciones" }, selected.toList())); message = "Rutina guardada localmente para $patient." }) }
            if (message.isNotBlank()) item { SectionCard("Guardado", message) }
        }
    }
}

@Composable
fun ProfessionalAiReviewScreen(navController: NavController) {
    MindLiftScaffold("Revisión IA", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(MindLiftLocalStore.aiReviews) { review ->
                var observation by rememberSaveable(review.patientQuestion) { mutableStateOf(review.finalObservation) }
                SectionCard("${review.patient}") {
                    StatusChip(review.status)
                    MiniSection("Pregunta del paciente") { InfoRow("Consulta", review.patientQuestion) }
                    MiniSection("Sugerencia IA") { InfoRow("Respuesta sugerida", review.suggestedAnswer) }
                    HighlightNote("Datos relevantes", review.patientData)
                    OutlinedTextField(value = observation, onValueChange = { observation = it }, label = { Text("Observación final del profesional") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        Button(onClick = { val index = MindLiftLocalStore.aiReviews.indexOf(review); if (index >= 0) MindLiftLocalStore.aiReviews[index] = review.copy(status = "Aprobada", finalObservation = observation) }, modifier = Modifier.weight(1f)) { Text("Aprobar") }
                        OutlinedButton(onClick = { val index = MindLiftLocalStore.aiReviews.indexOf(review); if (index >= 0) MindLiftLocalStore.aiReviews[index] = review.copy(status = "Modificada", finalObservation = observation.ifBlank { review.suggestedAnswer }) }, modifier = Modifier.weight(1f)) { Text("Modificar") }
                    }
                    OutlinedButton(onClick = { val index = MindLiftLocalStore.aiReviews.indexOf(review); if (index >= 0) MindLiftLocalStore.aiReviews[index] = review.copy(status = "Rechazada", finalObservation = observation) }, modifier = Modifier.fillMaxWidth()) { Text("Rechazar") }
                }
            }
        }
    }
}

@Composable
fun ProfessionalProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("MindLiftSession", Context.MODE_PRIVATE)
    val prof = MindLiftLocalStore.professional.value
    val sessionName = prefs.getString("session_name", "").orEmpty().ifBlank { prof.name }
    val sessionUsername = prefs.getString("session_username", "").orEmpty().ifBlank { prof.email }
    MindLiftScaffold("Perfil profesional", navController) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                HeroCard(
                    title = sessionName,
                    subtitle = prof.specialty,
                    label = "Profesional MindLift"
                )
            }
            item {
                SectionCard("Datos de contacto") {
                    InfoGrid(
                        "Registro profesional" to prof.registrationNumber,
                        "Pacientes asignados" to "${MindLiftLocalStore.patients.size}",
                        "Correo" to sessionUsername,
                        "Teléfono" to prof.phone
                    )
                }
            }
            item {
                SectionCard("Experiencia y disponibilidad") {
                    MiniSection("Área de experiencia") { InfoRow("Especialidad práctica", prof.experienceArea) }
                    MiniSection("Horario simulado") { InfoRow("Disponibilidad", prof.availability) }
                    HighlightNote("Observaciones internas", prof.internalNotes)
                }
            }
        }
    }
}
