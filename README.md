# MindLift Android - Login real local

Proyecto Android para abrir directamente en Android Studio.

## Requisitos para probar login real

1. Backend local Spring Boot corriendo:

```bash
cd C:\Users\damia\Desktop\mindlift-api
mvn spring-boot:run
```

2. MySQL local con la base `mindlift_app_db`.

3. Usuarios demo en MySQL:

- profesional@test.cl / 1234
- paciente@test.cl / 1234

## URL backend para emulador

La app usa:

```txt
http://10.0.2.2:8080/
```

Eso conecta el emulador Android con el localhost del computador.

## Funciones conectadas al backend

- Login real: `POST /api/auth/login`
- Registro paciente: `POST /api/pacientes`
- Registro profesional: `POST /api/profesionales`

El registro intenta crear también un usuario demo con contraseña `1234` usando `/api/usuarios`. Si ese endpoint no está disponible, el registro principal no se bloquea.
