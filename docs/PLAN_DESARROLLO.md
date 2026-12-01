# Plan de desarrollo por hitos

La restricción del sílabo 2026-II de AGENTS.md rige todas las etapas. Cada hito requiere
verificación y documentación. H1 está completado y H2 está autorizado. H3 no está autorizado.

| Hito | Alcance | Estado / entrega |
|---|---|---|
| H1 | Infraestructura e identidad visual | H1 completado: Java/XML, navegación, perfil opcional y esquema SQLite inicial |
| H2 | Nuestra carrera y Competencias | Completado y probado: Carrera, 3 módulos, 24 fichas y ruta; 24 pruebas unitarias y 27 instrumentadas |
| H3 | Aprende | Unidades y contenidos locales, separados de la interfaz |
| H4 | Instrumental médico | Fichas e imágenes verificadas; acceso desde ambas rutas |
| H5 | Actividades de aprendizaje | Ejercicios con controles del sílabo y validación de respuestas |
| H6 | Cuestionarios | Preguntas, resultados y retroalimentación educativa real |
| H7 | Mi progreso y SQLite | Persistencia y consulta de avances; migraciones aditivas probadas |
| H8 | Integración multimedia y revisión educativa | Recursos institucionales autorizados, licencias y revisión de especialistas |
| H9 | Calidad, documentación y entrega | Accesibilidad, pruebas, evidencias y preparación de sustentación |

## Siguiente autorización: H3

H2 utiliza los datos aportados y el itinerario local; las síntesis de unidades y el campo
laboral requieren revisión docente y la vigencia curricular debe confirmarse con la
institución. Las fotografías, clips y permisos se gestionan según RECURSOS_MULTIMEDIA.md.

Antes de H3, revisar y aprobar las introducciones, definir las primeras lecciones locales
con fuentes educativas y relacionarlas con los ids `ud_...`. No convertir las fichas
referenciales de H2 en lecciones oficiales automáticamente. Conservar Activities,
Intents, ListView/ArrayAdapter y el esquema del perfil. No iniciar H3 sin autorización.

## Puerta de calidad de cada hito

Compilar, probar la lógica relevante, ejecutar lint y, cuando haya dispositivo, verificar
SQLite y los recorridos afectados. Registrar resultados reales, errores resueltos y límites.
Ninguna migración puede borrar los datos previos. No publicar, hacer commit o push sin
la autorización correspondiente.
