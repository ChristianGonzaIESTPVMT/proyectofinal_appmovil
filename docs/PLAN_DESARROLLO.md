# Plan de desarrollo por hitos

La restricción del sílabo 2026-II de AGENTS.md rige todas las etapas. Cada hito requiere
verificación y documentación. H1 es el único autorizado en este trabajo.

| Hito | Alcance | Entrega esperada |
|---|---|---|
| H1 | Infraestructura e identidad visual | Java/XML, navegación, perfil opcional y esquema SQLite inicial |
| H2 | Nuestra carrera y Competencias | Información institucional revisada y catálogo; priorizar ListView/ArrayAdapter |
| H3 | Aprende | Unidades y contenidos locales, separados de la interfaz |
| H4 | Instrumental médico | Fichas e imágenes verificadas; acceso desde ambas rutas |
| H5 | Actividades de aprendizaje | Ejercicios con controles del sílabo y validación de respuestas |
| H6 | Cuestionarios | Preguntas, resultados y retroalimentación educativa real |
| H7 | Mi progreso y SQLite | Persistencia y consulta de avances; migraciones aditivas probadas |
| H8 | Integración multimedia y revisión educativa | Recursos institucionales autorizados, licencias y revisión de especialistas |
| H9 | Calidad, documentación y entrega | Accesibilidad, pruebas, evidencias y preparación de sustentación |

## Siguiente autorización: H2

Solicitar al responsable la información oficial de la carrera, las competencias aprobadas,
sus fuentes y permisos de imágenes. Definir identificadores estables del catálogo y
un formato local sencillo antes de cargar datos. Implementar las listas con ListView y
ArrayAdapter cuando resulten suficientes. Mantener destinos y perfil actuales, sin añadir
login o mecanismos avanzados. H2 no se inicia automáticamente al cerrar H1.

## Puerta de calidad de cada hito

Compilar, probar la lógica relevante, ejecutar lint y, cuando haya dispositivo, verificar
SQLite y los recorridos afectados. Registrar resultados reales, errores resueltos y límites.
Ninguna migración puede borrar los datos previos. No publicar, hacer commit o push sin
la autorización correspondiente.
