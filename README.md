# MindLift App V3

Aplicación Android desarrollada para la plataforma MindLift, orientada a pacientes en rehabilitación, movilidad reducida y adultos mayores.

## Descripción

MindLift permite registrar pacientes y profesionales, iniciar sesión mediante autenticación real conectada al backend Spring Boot y almacenar información clínica en MySQL.

## Uso de retrofit 
* Retrofit se utilizó para conectar la aplicación Android con la API REST desarrollada en Spring Boot. Permitió realizar solicitudes HTTP de forma estructurada, enviar y recibir datos JSON y mantener separada la lógica móvil de la lógica del servidor. Aunque el proyecto se ejecutó localmente, la misma implementación puede utilizarse posteriormente con servidores en la nube sin cambios significativos en el código de la aplicación.

## Tecnologías utilizadas

* Kotlin
* Android Studio
* Jetpack Compose
* Retrofit
* Room Database
* Navigation Compose
* Material Design

## Arquitectura

Android
↓
Retrofit
↓
API REST Spring Boot
↓
MySQL

## Funcionalidades implementadas

### Autenticación

* Inicio de sesión conectado al backend
* Validación de credenciales reales
* Manejo de roles
* Persistencia de sesión

### Pacientes

* Registro de pacientes
* Envío de datos al backend
* Persistencia en MySQL

### Profesionales

* Registro de profesionales
* Envío de datos al backend
* Persistencia en MySQL

### Persistencia local

* Room Database
* SharedPreferences para sesión

## Pantallas principales

* Login
* Registro de Pacientes
* Registro de Profesionales
* Panel Profesional
* Perfil de Usuario

## Integración con API

Endpoints consumidos:

POST /api/auth/login

POST /api/pacientes
GET /api/pacientes

POST /api/profesionales
GET /api/profesionales

## Evidencias de funcionamiento

### Android

* Login exitoso
* Registro de pacientes
* Registro de profesionales
* Persistencia de sesión
* Integración con backend

### Backend

* Comunicación exitosa con API REST
* Almacenamiento en MySQL
* Creación automática de usuarios

## Instalación

1. Clonar repositorio.
2. Abrir en Android Studio.
3. Ejecutar Gradle Sync.
4. Configurar backend en ejecución.
5. Ejecutar aplicación en emulador o dispositivo físico.

## Requisitos

* Android Studio
* JDK 21
* Backend MindLift en ejecución
* MySQL 8


## EVIDENCIAS Y DOCUMENTACIÓN
[PRUEBAS POSTMAN BACKEND ANDROID APP MINDLIFT.docx](https://github.com/user-attachments/files/29209980/PRUEBAS.POSTMAN.BACKEND.ANDROID.APP.MINDLIFT.docx)
[EVIDENCIAS PRINCIPAL FUNCIONAMIENTO DE APP.docx](https://github.com/user-attachments/files/29209978/EVIDENCIAS.PRINCIPAL.FUNCIONAMIENTO.DE.APP.docx)
[PRUEBAS POSTMAN MINDLIFT.docx](https://github.com/user-attachments/files/29209973/PRUEBAS.POSTMAN.MINDLIFT.docx)
[Carta_Gantt_MindLift.xlsx](https://github.com/user-attachments/files/29209969/Carta_Gantt_MindLift.xlsx)



