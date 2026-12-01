# Plan de desarrollo por hitos

La restricción del sílabo 2026-II de AGENTS.md rige todas las etapas. Cada hito requiere
verificación y documentación. H1 y H2 están completados. H3 está autorizado e implementa solo Aprende y la persistencia necesaria para sus lecturas.

| Hito | Alcance | Estado / entrega |
|---|---|---|
| H1 | Infraestructura e identidad visual | H1 completado: Java/XML, navegación, perfil opcional y esquema SQLite inicial |
| H2 | Nuestra carrera y Competencias | Completado y probado: Carrera, 3 módulos, 24 fichas y ruta; 24 pruebas unitarias y 27 instrumentadas |
| H3 | Aprende | H3.1 revisado: 8 unidades/24 lecciones comprobadas estáticamente; 33 pruebas JVM directas aprobadas. Aceptación técnica pendiente por entorno; 41 instrumentadas sin ejecutar en H3.1 |
| H4 | Instrumental médico | Pendiente, no iniciado: fichas e imágenes verificadas y acceso desde ambas rutas |
| H5 | Actividades de aprendizaje | Ejercicios con controles del sílabo y validación de respuestas |
| H6 | Cuestionarios | Preguntas, resultados y retroalimentación educativa real |
| H7 | Mi progreso y SQLite | Persistencia y consulta de avances; migraciones aditivas probadas |
| H8 | Integración multimedia y revisión educativa | Recursos institucionales autorizados, licencias y revisión de especialistas |
| H9 | Calidad, documentación y entrega | Accesibilidad, pruebas, evidencias y preparación de sustentación |

## Siguiente trabajo: desbloquear y cerrar la verificación de H3

Revisión H3.1 del 1 de diciembre de 2026: se intentaron las tareas de Gradle sin cambiar
versiones ni dependencias. Los problemas de caché/red y permisos de ADB impiden certificar
la corrección final y la estabilidad del emulador. Se conservan los resultados históricos;
la inspección estática y JUnit directo no sustituyen la aceptación Android.

Antes de declarar H3 completo se deben obtener resultados reales de `assembleDebug`,
`testDebugUnitTest`, `lintDebug` y los 41 casos instrumentados en un emulador estable,
además de comprobar cierre forzado/reapertura, texto al 200 %, horizontal y Atrás y guardar
capturas funcionales de H3. Las pruebas SQLite deben confirmar perfil, migración y
finalización idempotente. Ver [HITO_03.md](HITO_03.md) y
[evidencias H3.1](evidencias/hito-03/h3-1/README.md). No iniciar H4.

H2 utiliza los datos aportados y el itinerario local; las síntesis de unidades y el campo
laboral requieren revisión docente y la vigencia curricular debe confirmarse con la
institución. Las fotografías, clips y permisos se gestionan según RECURSOS_MULTIMEDIA.md.

H3 distingue el itinerario de H2 del contenido educativo referencial, pendiente de revisión
docente y sanitaria. Las fuentes y los criterios técnicos figuran en HITO_03.md. Guardar una
lectura no acredita competencia clínica. Antes de H4, reunir fichas y recursos autorizados
de instrumental. No iniciar H4 sin autorización, ni H5/H6 o el sistema completo de H7.

## Puerta de calidad de cada hito

Compilar, probar la lógica relevante, ejecutar lint y, cuando haya dispositivo, verificar
SQLite y los recorridos afectados. Registrar resultados reales, errores resueltos y límites.
Ninguna migración puede borrar los datos previos. No publicar, hacer commit o push sin
la autorización correspondiente.
