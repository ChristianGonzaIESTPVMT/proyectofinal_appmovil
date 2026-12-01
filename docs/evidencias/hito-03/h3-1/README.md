# Evidencias H3.1 — aceptación técnica pendiente

Fecha: 1 de diciembre de 2026 (America/Lima). Base: Git limpio en `03fa172`.
Estas evidencias pertenecen a la revisión actual. Los archivos en la carpeta superior
son históricos; no se borraron ni se presentan como resultados nuevos.

## Resultado

H3 no está técnicamente aceptado. Los intentos de Gradle y ADB no permitieron ejecutar
las tareas Android ni los 41 casos instrumentados. No hay capturas funcionales nuevas.
La inspección estática y el JUnit auxiliar no sustituyen esas verificaciones.

| Archivo | Evidencia real |
|---|---|
| `resultados-h3-1.json` | Resumen estructurado, con aceptación técnica `false` |
| `contenido-estatico.json` | 8 unidades, 24 lecciones, 27 referencias, 69 XML e inventario de 41 casos |
| `verificar_contenido.py` | Comprobación estática reproducible, sin dependencias nuevas |
| `gradle-inicial.log` | Wrapper no pudo crear el lock en `C:\.gradle` |
| `gradle-reintento.log` | Caché temporal: descarga bloqueada por `Permission denied: getsockopt` |
| `instrumentacion-bloqueada.log` | Invocación explícita de `connectedDebugAndroidTest`; wrapper bloqueado antes de los casos |
| `copia-cache*.log` | Copia auxiliar de dependencias; primer intento encontró un lock, repetición lo excluyó |
| `gradle-cache-local.log` | Gradle 9.6.0 local, modo offline: fallo de configuración `Unable to compile generated classes` |
| `gradle-diagnostico.log` | Diagnóstico con `--stacktrace --info`: `AccessDeniedException` al cerrar `gradle-classloaders-9.6.0.jar` |
| `adb-dispositivos.log` | ADB aborta antes de listar dispositivos: no puede crear `\.android` |
| `entorno-dispositivo.json` | Procesos observados; estabilidad del emulador no comprobada |
| `emuladores-disponibles.log` | Nombres de AVD disponibles; no certifica su funcionamiento |
| `javac.log`, `javac-reintento.log` | Compilación auxiliar Java 11: diagnóstico al cerrar JARs, incluso con salida 0 |
| `junit-directo.log`, `junit-directo-reintento.log` | Ejecución real de 33 pruebas JUnit existentes, aprobadas |
| `javac-final.log`, `javac-sin-jars.log`, `javac-workspace.log` | Ensayos auxiliares con bibliotecas extraídas: classpath de JUnit no resuelto; no son fallos de lógica de la aplicación |

Se usó el JDK 25 instalado y las versiones existentes de Gradle y dependencias. Para
JUnit directo se compilaron los modelos, utilidades y las tres clases de `app/src/test`
con `javac -encoding UTF-8 --release 11`; se ejecutó `org.junit.runner.JUnitCore` con
JUnit 4.13.2 y Hamcrest 1.3 ya disponibles en la caché. No se editaron los casos.

Las suites directas fueron `CurriculumCatalogTest` (14), `LearningCatalogTest` (9) y
`ProfileValidatorTest` (10). El diagnóstico de cierre de JAR se conserva: este resultado
no acredita una compilación Android limpia ni la tarea `testDebugUnitTest`.

Reproducir la inspección estática desde la raíz:

```powershell
python docs/evidencias/hito-03/h3-1/verificar_contenido.py
```

Para cerrar la aceptación, con Gradle y ADB funcionales y un emulador de pruebas estable:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug
.\gradlew.bat connectedDebugAndroidTest
```

Las pruebas instrumentadas existentes borran la base debug durante su preparación;
utilizar un emulador de pruebas sin datos personales. Falta el recorrido real de H3 con
texto al 200 %, horizontal, Atrás, finalización repetida, persistencia tras cierre forzado,
perfil/migración y capturas reales. Las lecciones siguen pendientes de revisión docente
y sanitaria. No se inició H4 y no se hicieron commits/push.
