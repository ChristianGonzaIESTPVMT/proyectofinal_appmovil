# Contenido local de VillaSalud

H2: institutional_info.json, professional_modules.json y curriculum_units.json.
H3: learning_units.json y learning_lessons.json (incluye las referencias compartidas).

content_version 1 describe el formato JSON, independientemente de SQLite versión 2.
Mantener los IDs estables: lesson_progress guarda learn_<tema>_0<orden>. Cambiar un
título no requiere migrar progreso; cambiar IDs sí requiere una migración explícita.
Cada unidad tiene tres lecciones con order 1..3, relaciones a ud_... existentes y un
icono permitido. Cada lección tiene referencias y sources_consulted_pending_review.
No cambiarlo a contenido validado sin evidencia e integración explícita. visual_asset
permanece null hasta disponer de recursos revisados. El parser rechaza relaciones,
campos, referencias y versiones inconsistentes; no hay descarga ni carga remota.
