# VillaSalud

**Descubre, aprende y cuida.** Proyecto académico de Aplicaciones Móviles, semestre
2026-II, IESTP Villa María. Tema 10: catálogo de competencias y cuestionario educativo
sobre cuidados básicos. Orientado a conocer Enfermería Técnica y aprender de forma local.

## Estado

H1 y H2 completados; H3 implementado, con aceptación técnica pendiente tras H3.1 por bloqueos del entorno. Nuestra carrera reúne la presentación,
perfil formativo, itinerario, galería vacía y contacto. El catálogo permite explorar
3 módulos profesionales, 24 fichas y una ruta de 6 semestres con ListView, ArrayAdapter
y Spinner. Los contenidos principales están en JSON local y no requieren perfil ni red.
Aprende ofrece 8 unidades y 24 microlecciones referenciales con fuentes, navegación reutilizable y avance SQLite para invitados. H4, H5, H6 y el sistema completo de H7 siguen pendientes. No hay notas ni insignias simuladas.

Informes: [Hito 1](docs/HITO_01.md), [Hito 2](docs/HITO_02.md) y [Hito 3](docs/HITO_03.md).
El itinerario proporcionado tiene vigencia curricular pendiente de confirmación;
las introducciones y temas son referenciales y requieren revisión docente.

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
Las evidencias se conservan por hito en `docs/evidencias/hito-01`, `hito-02` y `hito-03`.

La selección del almacén de confianza es una opción local de ejecución; no cambia certificados, dependencias ni versiones.
No introducir opciones que ignoren la validación TLS.

## Organización y documentación

- `ui`: Activities por módulo y estructura común XML; navegación con Intents.
- `database`: esquema SQL versión 2 (migración aditiva desde v1) y SQLiteOpenHelper.
- `data`: perfil y progreso de lecturas SQLite; lectura de cinco JSON locales; `models`: perfil, catálogos y progreso Java.
- `adapters`: ArrayAdapter para módulos profesionales y unidades; `utils`: validación del perfil.
- `res`: textos, colores, dimensiones, estilos, temas, layouts y vectores locales.
- `assets/content`: institutional_info.json, professional_modules.json y curriculum_units.json.
  Más `learning_units.json` y `learning_lessons.json` con referencias y estado de revisión explícito.
- [Requerimientos](docs/REQUERIMIENTOS.md), [identidad visual](docs/IDENTIDAD_VISUAL.md),
  [plan de desarrollo](docs/PLAN_DESARROLLO.md), [plan multimedia](docs/RECURSOS_MULTIMEDIA.md)
  e [instrucciones para agentes](AGENTS.md).

El perfil admite hasta 30 puntos de código después de normalizar espacios y es opcional.
No se solicita correo, DNI o contraseña. Los datos quedan en SQLite privado; no se
incluyen en copias de seguridad o transferencia de bases de datos. Desinstalar la app
o borrar sus datos elimina el perfil. No se añade telemetría ni se registran nombres en logs.

## Contenido de H2 y mantenimiento

Los nombres, semestres, créditos y horas provienen del itinerario aportado en
`docs/fuentes/IntinerarioEnfermeria.pdf`; los datos institucionales y de contacto se
transcribieron del encargo H2. La página oficial es una SPA y su extracción web directa
no permitió reconfirmar todo el contacto. No se añadieron datos de Admisión 2027.

Actualizar JSON conserva los ids `mp_01` a `mp_03` y `ud_...`; las futuras lecciones
podrán referenciarlos por `curriculum_unit_id`. El cargador valida duplicados, relaciones,
semestres y sumas antes de mostrar datos. JSON no requiere una librería adicional:
se utiliza org.json del SDK. No se han cambiado el esquema SQLite ni sus operaciones.

El enlace oficial abre un navegador externo por decisión del usuario y sí necesita
conexión en ese navegador; el contenido principal de la app no requiere Internet.
Las fotos y videos todavía no están disponibles ni autorizados. Ver el plan multimedia.
Para recuperar capturas H2, sustituir la ruta del argumento additionalTestOutputDir por
`/sdcard/Android/media/pe.edu.iestpvillamaria.villasalud/hito-02-output`. Las pruebas H2
escriben sus imágenes en un subdirectorio `hito-02` recuperado por Gradle.

Verificación H2: assembleDebug correcto, 24 pruebas unitarias y 27 instrumentadas
aprobadas (incluyen las de H1); lintDebug sin errores ni advertencias. La repetición
específica de capturas también pasó. Ver [evidencias H2](docs/evidencias/hito-02/README.md).

## Validación H3.1 — 1 de diciembre de 2026

**H3 todavía no cumple todos los criterios de aceptación técnica.** Los intentos de
`assembleDebug`, `testDebugUnitTest`, `lintDebug` y `connectedDebugAndroidTest` no aportaron
un resultado Android aprobable en este entorno. Se conservaron los 41 casos instrumentados;
ninguno se ejecutó en esta revisión. ADB falla antes de listar dispositivos por permisos
sobre `\.android`; los primeros intentos de Gradle encontraron problemas de caché/red.
El intento offline con la distribución local 9.6.0 falló durante la configuración del
catálogo de versiones (`Unable to compile generated classes`), antes de ejecutar tareas
Android. El diagnóstico señala `AccessDeniedException` sobre un JAR de Gradle.
Los logs se conservan íntegros en las evidencias.

La comprobación auxiliar de las reglas JVM produjo 33/33 casos aprobados con JUnit directo
(no mediante Gradle; incluye diagnóstico del compilador al cerrar JAR). La inspección
estática confirmó ocho unidades, 24 lecciones, 27 referencias, relaciones válidas y 69 XML
bien formados. Las 24 lecciones siguen siendo contenido educativo referencial pendiente
de revisión docente y sanitaria.

Siguen pendientes la compilación de la corrección de cabecera, la suite completa, la
persistencia tras detener/reabrir y la revisión visual al 200 %, horizontal y Atrás con
capturas reales. No se cambiaron versiones, dependencias, lógica ni pruebas; no se inició
H4 ni se hicieron commits/push. Ver [informe H3](docs/HITO_03.md) y
[evidencias H3.1](docs/evidencias/hito-03/h3-1/README.md).
