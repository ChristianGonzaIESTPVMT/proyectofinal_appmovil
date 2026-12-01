# Requerimientos de VillaSalud

## Contexto y alcance

Proyecto académico del VI semestre de Computación e Informática, unidad didáctica
Aplicaciones Móviles, IESTP Villa María, sílabo 2026-II. La aplicación presenta
Enfermería Técnica y prepara un recorrido educativo offline de cuidados básicos.
El catálogo de competencias y el cuestionario son los dos pilares del proyecto.

| Módulo | Función prevista | Estado tras H2 |
|---|---|---|
| M01 Inicio | Bienvenida y acceso a las rutas | Implementado; Explora es auxiliar |
| M02 Nuestra carrera | Presentación institucional y campo ocupacional | Funcional, campo laboral referencial |
| M03 Catálogo de competencias | Módulos y unidades de formación específica | 3 módulos, 24 fichas, ruta de 6 semestres |
| M04 Aprende | Unidades educativas | Panel implementado; unidades pendientes H3 |
| M05 Instrumental médico | Fichas y recursos educativos | Destino pendiente H4, compartido entre rutas |
| M06 Actividades de aprendizaje | Práctica educativa | Destino pendiente H5 |
| M07 Cuestionarios | Preguntas y retroalimentación | Destino pendiente H6 |
| M08 Mi progreso | Consulta de avances reales | Estado vacío; persistencia de avances pendiente H7 |

No incluye simulador clínico, chatbot, diagnóstico, historias clínicas o gestión hospitalaria.

## Dos rutas de usuario

**A: Quiero conocer la carrera.** Inicio → Explora → Nuestra carrera / Competencias /
Instrumental. No pide datos personales. Puede pasar a Aprende desde una tarjeta o la barra.

**B: Quiero aprender.** Inicio → Aprende → Unidades / Instrumental / Actividades /
Cuestionarios / Mi progreso. No hay formulario obligatorio. El usuario puede abrir
el perfil opcional desde Aprende o continuar como invitado sin registro.

Ambas rutas comparten contenido y los cuatro destinos inferiores: Inicio, Explora,
Aprende y Progreso. Carga y perfil son pantallas de soporte.

## Reglas de negocio

1. Sin login, autenticación externa, correo, DNI ni contraseña.
2. Sin permisos Android ni conexión de red para el contenido principal de H1 y H2.
3. El nombre o apodo es opcional: vacío significa invitado; máximo 30 puntos de código.
   Se recortan y agrupan espacios Unicode; se rechazan controles e invisibles de formato.
4. Consultar la app o cambiar de ruta no crea perfiles. Omitir el formulario no modifica
   datos guardados. Guardar el nombre vacío conserva el id y vuelve a la bienvenida de invitado.
5. SQLite permite como máximo un perfil con id 1. Cambiar el nombre usa UPDATE,
   conserva fecha de creación y nunca sustituye ni elimina la identidad o el futuro progreso.
6. Cada pestaña parte de Inicio. Cambiarla limpia el recorrido anterior; Atrás desde un
   detalle vuelve a su origen y desde un destino principal vuelve a Inicio.
7. Los destinos pendientes muestran su estado y el hito previsto. No se presentan
   como módulos con contenido terminado.
8. No fabricar avances, notas, intentos, insignias o cifras. H1 no crea tablas ni registros
   de progreso. La acción de continuar aprendiendo se incorporará cuando exista progreso real.
9. Mantener textos en recursos, controles accesibles, tipografías escalables y márgenes seguros.
10. Migraciones futuras aditivas y probadas; no eliminar información del usuario.

## Persistencia de H1 y evolución

`villasalud.db`, versión 1, tabla `local_profile`:

| Columna | Tipo y restricción | Uso |
|---|---|---|
| `_id` | INTEGER PRIMARY KEY, CHECK = 1 | Identidad única y estable |
| `display_name` | TEXT NOT NULL, vacío permitido, longitud SQL ≤ 30 | Nombre normalizado opcional |
| `created_at` | INTEGER NOT NULL | Instante de creación en milisegundos |
| `updated_at` | INTEGER NOT NULL | Última modificación en milisegundos |

El helper se cierra al terminar cada operación; los Cursor usan try-with-resources.
El guardado usa transacción y parámetros SQL. No hay copias de bases de datos en la nube
ni transferencias autorizadas por las reglas del APK.

Tablas **previstas, aún no creadas**: `unit_progress` (unidad, estado y fecha),
`activity_attempt` (actividad, resultado y fecha), `quiz_attempt` y `quiz_answer`
(intentos/respuestas reales). La necesidad de insignias se evaluará con el alcance de H7.
Los identificadores de contenido y sus fuentes se definirán antes de persistir avances.
Al registrar el primer avance de un invitado podrá asegurarse el perfil id 1 con nombre
vacío; eso no debe convertirse en un formulario obligatorio. Cada incremento de versión
requerirá migración específica y prueba de conservación de datos.

## Requisitos académicos

Java y XML, Activities/Intents, SQLiteOpenHelper, SQL, OnClick, validaciones, condicionales,
bucles, métodos y recursos Android. ListView/ArrayAdapter cuando se incorporen listas.
Los complementos usados se justifican en IDENTIDAD_VISUAL.md y HITO_01.md.
Prohibidas las tecnologías y arquitecturas avanzadas enumeradas en AGENTS.md.

## Catálogo e información institucional de H2

Se incorporan Nuestra carrera, catálogo, detalle de módulo profesional, ficha reutilizable
por id y ruta formativa con Spinner. Continúan siendo ocho módulos funcionales; las
pantallas curriculares de detalle son vistas internas de M03.

Datos curriculares del itinerario: 6 semestres, 3 años, 24 unidades específicas,
134 créditos y 3240 horas totales; formación específica de 101 créditos y 2430 horas,
y 810 horas transversales. Módulos: MP 01 (31 créditos, 756 horas, 7 unidades), MP 02
(35, 828, 9) y MP 03 (35, 846, 8). Distribución de unidades I–VI: 4, 3, 4, 5, 4, 4.
La vigencia actual del documento debe ser confirmada por la institución.

Las descripciones generales de módulos y actividades son síntesis referenciales del
encargo, no competencias oficiales. Cada ficha diferencia datos curriculares de su
introducción, temas e importancia, todos referenciales y pendientes de revisión docente.
El campo laboral es orientativo. No se inventan cursos transversales ni admisión.

Contenido local actualizable en tres JSON, fuera de Activities y SQLite. El cargador
rechaza relaciones o sumas inconsistentes, ids duplicados y versiones de contenido
no soportadas. Los ids inválidos recibidos por Intent muestran un estado recuperable.
No se crean perfiles o avances por explorar el catálogo, la carrera o la ruta.
