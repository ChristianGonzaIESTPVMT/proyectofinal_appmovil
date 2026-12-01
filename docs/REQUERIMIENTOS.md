# Requerimientos de VillaSalud

## Contexto y alcance

Proyecto académico del VI semestre de Computación e Informática, unidad didáctica
Aplicaciones Móviles, IESTP Villa María, sílabo 2026-II. La aplicación presenta
Enfermería Técnica y prepara un recorrido educativo offline de cuidados básicos.
El catálogo de competencias y el cuestionario son los dos pilares del proyecto.

| Módulo | Función prevista | Alcance de H1 |
|---|---|---|
| M01 Inicio | Bienvenida y acceso a las rutas | Implementado; Explora es auxiliar |
| M02 Nuestra carrera | Presentación institucional y campo ocupacional | Destino pendiente H2 |
| M03 Catálogo de competencias | Capacidades profesionales y descripciones | Destino pendiente H2 |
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
2. Sin permisos Android ni conexión de red para el uso de H1.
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
