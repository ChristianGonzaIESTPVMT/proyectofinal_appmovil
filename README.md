# VillaSalud

**Descubre, aprende y cuida.** Proyecto académico de Aplicaciones Móviles, semestre
2026-II, IESTP Villa María. Tema 10: catálogo de competencias y cuestionario educativo
sobre cuidados básicos. Orientado a conocer Enfermería Técnica y aprender de forma local.

## Estado

Hito 1: infraestructura, identidad visual provisional, dos rutas libres, navegación,
perfil opcional y SQLite. Los contenidos de H2 a H7 tienen destinos identificados
como pendientes. No hay evaluaciones, lecciones terminadas ni estadísticas simuladas.
El informe y los resultados reales están en [docs/HITO_01.md](docs/HITO_01.md).

## Objetivos y módulos

Descubrir → Explorar → Aprender → Consultar → Practicar → Evaluar → Progresar.
Ocho módulos: Inicio, Nuestra carrera, Catálogo de competencias, Aprende,
Instrumental médico, Actividades de aprendizaje, Cuestionarios y Mi progreso.
Explora, carga y perfil son pantallas auxiliares, no módulos adicionales.

## Tecnologías y requisitos

- Android Studio compatible con el proyecto; SDK instalado y `local.properties` local.
- Java para la aplicación; XML para vistas; Kotlin DSL únicamente para Gradle.
- AGP **9.5.3**, Gradle **9.6.0**, minSdk **24**, compileSdk/targetSdk **37**.
  Se conservan las versiones presentes al comenzar este trabajo.
- El daemon Gradle solicita **JDK 25** en `gradle/gradle-daemon-jvm.properties`;
  puede obtenerlo mediante la configuración existente de toolchains. El código Java
  usa compatibilidad de lenguaje 11. El JDK del lanzador no sustituye el del daemon.
- AndroidX AppCompat/Activity, ConstraintLayout y Material básico ya disponibles.
- SQLiteOpenHelper; sin backend ni permisos Android. El APK funciona offline.
- Internet para la primera descarga de SDK/herramientas y dependencias de compilación.

## Ejecutar y verificar (PowerShell)

1. Abrir la raíz en Android Studio y sincronizar Gradle.
2. Configurar el SDK local sin subir `local.properties` a Git.
3. Iniciar un emulador API 24 o superior o conectar un dispositivo de desarrollo.
4. Ejecutar la app desde Android Studio, o:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat testDebugUnitTest
.\gradlew.bat lintDebug
.\gradlew.bat connectedDebugAndroidTest
.\gradlew.bat installDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`.
Las pruebas instrumentadas reinician la base de datos del APK debug: utilizar un
emulador de pruebas sin información personal. No ejecutarlas sobre datos que se deseen conservar.

Si el JDK de este entorno no reconoce el certificado TLS del repositorio Maven,
el almacén de confianza de Windows permite verificar HTTPS sin desactivar certificados:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug '-Djavax.net.ssl.trustStoreType=Windows-ROOT' '-Djavax.net.ssl.trustStore=NONE'
```

Para recuperar las siete capturas de la prueba de pantallas antes de que Gradle
retire el APK de prueba, ejecutar también:

```powershell
.\gradlew.bat connectedDebugAndroidTest '-Pandroid.testInstrumentationRunnerArguments.additionalTestOutputDir=/sdcard/Android/media/pe.edu.iestpvillamaria.villasalud/hito-01'
```

Se generan en `app/build/outputs/connected_android_test_additional_output/`.
El argumento de directorio está contemplado en el [código de AGP](https://android.googlesource.com/platform/tools/base/+/a5224ac8641e57c4c241a965038215f03f0e19fd/build-system/gradle-core/src/main/java/com/android/build/gradle/internal/testing/AndroidTestEngineConfigurer.kt).
Las evidencias de esta entrega se conservan en `docs/evidencias/hito-01`.

La selección del almacén de confianza es una opción local de ejecución; no cambia certificados, dependencias ni versiones.
No introducir opciones que ignoren la validación TLS.

## Organización y documentación

- `ui`: Activities por módulo y estructura común XML; navegación con Intents.
- `database`: esquema SQL versión 1 y SQLiteOpenHelper.
- `data`: consultas y guardado del perfil; `models`: datos; `utils`: validación Java.
- `res`: textos, colores, dimensiones, estilos, temas, layouts y vectores locales.
- `assets/content`: espacio reservado para contenido educativo revisado.
- [Requerimientos](docs/REQUERIMIENTOS.md), [identidad visual](docs/IDENTIDAD_VISUAL.md),
  [plan de desarrollo](docs/PLAN_DESARROLLO.md) e [instrucciones para agentes](AGENTS.md).

El perfil admite hasta 30 puntos de código después de normalizar espacios y es opcional.
No se solicita correo, DNI o contraseña. Los datos quedan en SQLite privado; no se
incluyen en copias de seguridad o transferencia de bases de datos. Desinstalar la app
o borrar sus datos elimina el perfil. No se añade telemetría ni se registran nombres en logs.
