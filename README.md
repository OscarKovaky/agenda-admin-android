# Agenda Admin Android

Aplicación Android administrativa para operar agenda, disponibilidad y reservas del motor de reservas.

## Stack
- Kotlin
- Jetpack Compose + Material 3 (dark mode incluido)
- Arquitectura MVVM
- Retrofit + OkHttp
- Navigation Compose
- Room para caché local
- GitHub Actions CI

## Arquitectura
```text
app/src/main/java/com/example/agendaadmin
├── ui/
├── data/
├── domain/
├── di/
├── navigation/
└── core/
```

## Funcionalidades incluidas
- Login
- Selección de sucursal
- Dashboard
- Calendario semanal con estados por color
- Vista diaria
- Lista y detalle de reservas
- Crear reserva manual
- Configurar horarios laborales
- Configurar días no laborables
- Configuración de conexión API

## Configurar Base URL y JWT
1. Abre **Configuración API** en la app.
2. Carga `Base URL` del backend `motor-reservas-api` (ejemplo: `https://tu-backend/`).
3. Pega el token JWT.
4. Activa/desactiva modo **Mock** según entorno.

## Mock vs API real
- **Mock ON**: usa datos de desarrollo locales para permitir operación sin backend.
- **Mock OFF**: consume Retrofit contra la Base URL configurada y envía `Authorization: Bearer <token>`.

## Ejecutar en Android Studio
1. Abrir el repo `agenda-admin-android`.
2. Sync de Gradle.
3. Ejecutar la app en emulador/dispositivo (`app` / debug).

## Ejecutar tests
- Unit tests: `./gradlew test`
- UI test (instrumentado): `./gradlew connectedAndroidTest`
- Lint: `./gradlew lint`

## CI
Workflow: `.github/workflows/android-ci.yml`
- lint
- test
- assembleDebug
