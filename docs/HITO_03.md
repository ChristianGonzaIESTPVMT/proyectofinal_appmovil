# Hito 03 — Aprende

## Estado de cierre

**H3 no está técnicamente aceptado.** La revisión H3.1 del 1 de diciembre de 2026
(America/Lima) confirmó el inventario local y ejecutó las reglas JVM por separado,
pero las tareas Android y la aceptación en dispositivo siguen pendientes por problemas
del entorno. El histórico de H3 se conserva más abajo; sus resultados no acreditan
la última corrección de cabecera. No se inició ningún hito posterior.

## H3.1 — revisión de aceptación técnica

Punto de partida: árbol Git limpio en `03fa172` (`Implementa Aprende con progreso local
en SQLite`). Se revisaron AGENTS.md, Gradle, identidad visual, código, pruebas y evidencias.
No se modificaron la aplicación, los 41 casos instrumentados, el esquema, las dependencias
ni las versiones. No se hicieron commits ni push.

| Comprobación H3.1 | Resultado real |
|---|---|
| Compilar la corrección final de cabecera | Pendiente: los intentos de Gradle no han producido una compilación verificable |
| `assembleDebug`, `testDebugUnitTest`, `lintDebug` | Invocados; no se dispone de resultados de estas tareas para el árbol actual |
| Reglas JVM existentes, ejecución auxiliar | JUnit 4.13.2: 33/33 aprobadas, sin modificar casos; no equivale a `testDebugUnitTest` |
| Estabilidad del emulador | No certificada: ADB aborta antes de enumerar dispositivos; se observaron procesos de emulador en la segunda comprobación |
| 41 casos instrumentados existentes | Inventariados y conservados; 0 ejecutados en H3.1. `connectedDebugAndroidTest` bloqueado antes de ejecutar casos |
| Ocho unidades / 24 lecciones | Inspección estática correcta: tres por unidad, IDs únicos, campos completos y relaciones curriculares válidas |
| Finalización y actualización de progreso | Cálculos puros aprobados en JVM; finalización y refresco de UI en Android pendientes |
| Repetir una lección sin duplicar avance | Revisión SQL: PK por lección y UPDATE condicionado; prueba SQLite Android pendiente de repetición |
| Detener y reabrir la aplicación | Pendiente; reabrir un repositorio o recrear Activity no equivale a detener el proceso |
| Perfil y migración SQLite v1→v2 | Revisión de código aditiva, sin DROP/REPLACE; prueba Android previa conservada, no repetida en H3.1 |
| Texto al 200 %, horizontal y Atrás | Pendientes en H3; casos de navegación conservados, sin ejecución nueva |
| Capturas funcionales reales de H3 | Ninguna obtenida en H3.1; no se reutilizan capturas H1/H2 como si fueran H3 |
| Estado educativo | Las 24 lecciones conservan `sources_consulted_pending_review` |

La inspección con Python estándar revisó los JSON locales, las 27 referencias y la buena
formación de 69 archivos XML. No ejecuta `org.json`, no compila recursos Android y no
constituye revisión docente o sanitaria. Inventario y resultados reproducibles:
[`h3-1/contenido-estatico.json`](evidencias/hito-03/h3-1/contenido-estatico.json) y
[`h3-1/verificar_contenido.py`](evidencias/hito-03/h3-1/verificar_contenido.py).

### Diagnóstico del entorno y alcance de los resultados

- El primer lanzador resolvió `user.home` como `C:\` y no pudo crear el lock de Gradle
  en `C:\.gradle`. Al usar una caché temporal escribible, faltó inicialmente Gradle 9.6.0
  y su descarga falló con `SocketException: Permission denied: getsockopt`.
- Posteriormente apareció una distribución local de **la misma versión 9.6.0**. Se intentó
  ejecutar con una copia temporal de la caché, en modo offline. Una primera copia encontró
  un lock ocupado; la repetición excluyó los locks. El intento terminó en configuración con
  `GeneratedClassCompilationException: Unable to compile generated classes`, antes de
  ejecutar tareas Android (`gradle-cache-local.log`). Se repitió con `--stacktrace --info`
  para diagnóstico (`gradle-diagnostico.log`): la causa anidada es
  `AccessDeniedException` al cerrar `gradle-classloaders-9.6.0.jar`. Esto confirma un
  problema de permisos en las herramientas, previo a compilar el código Android.
  No es una compilación de la aplicación
  aprobada; no hay evidencia de un fallo de su lógica que justifique modificarla.
- `adb devices -l` termina con `Cannot mkdir '\.android': Permission denied`, antes de
  comunicarse con el emulador. Su estabilidad, versión efectiva, foco, arranque y ausencia
  de ANR no se pueden certificar. No se borraron datos ni se alteraron AVD del usuario.
- JUnit directo sí ejecutó los 33 casos existentes (14 catálogo curricular, 9 aprendizaje,
  10 validación del perfil). `javac --release 11` devolvió 0 pero emitió un diagnóstico
  `AccessDeniedException` al cerrar archivos JAR; se conserva junto al resultado JUnit.
  Los ensayos auxiliares con bibliotecas extraídas no resolvieron el classpath y no se
  cuentan como compilaciones aprobadas. Ninguno de estos ensayos sustituye al APK.

La incidencia histórica de «System UI isn't responding» pertenece al intento anterior de
H3. H3.1 no vuelve a atribuir fallos de Espresso a System UI sin haberlos observado:
no se ejecutó ningún caso instrumentado nuevo. Tampoco se ha demostrado un defecto nuevo
de la aplicación que justifique cambiar su lógica o relajar pruebas.

Las evidencias nuevas se separan en [`docs/evidencias/hito-03/h3-1`](evidencias/hito-03/h3-1/README.md).
Para aceptar H3 faltan una compilación y lint del árbol actual, `testDebugUnitTest`, los 41
casos completos en un emulador estable y el recorrido visual con capturas, persistencia tras
cierre forzado, texto al 200 %, horizontal y Atrás. H4 permanece sin iniciar.

## Objetivo y alcance

Implementar M04 para aprender conocimientos introductorios de Enfermería Técnica sin
Internet ni cuenta. H1 y H2 se conservan. No se desarrollan Instrumental (H4), Actividades
(H5), Cuestionarios (H6), notas, insignias ni el sistema completo de estadísticas de H7.
La pantalla Progreso solo resume las lecturas reales de H3 para no mostrar un estado vacío
incorrecto después de completar lecciones.

Fecha de consulta de fuentes y trabajo: 1 de diciembre de 2026 (America/Lima).
El punto de partida fue Git limpio en `3120ba8`. No se hicieron commits ni push.

## Funcionalidades

- Lista de ocho unidades libres de prerrequisitos, con símbolo, introducción, conteo y barra real.
- Detalle reutilizable: objetivos, relaciones curriculares existentes, tres lecciones y primer pendiente.
  Si las tres están terminadas, ofrece repasar desde la primera.
- Una sola Activity de lección por identificador: objetivo, introducción, conceptos, secciones,
  ejemplo, claves, resumen, fuentes, validación y finalización.
- Anterior/siguiente dentro de la unidad reutilizan la instancia mediante Intent y SINGLE_TOP.
  No hay anterior en la primera ni siguiente en la tercera. La tercera ofrece volver a la unidad.
- AlertDialog reutilizable confirma la lectura, porcentaje actualizado y siguiente/volver.
  Volver desde cualquier lección retorna al origen; la recreación conserva el ID mostrado.
- Inicio y Aprende retoman la última lección realmente visitada, aunque no se haya completado.
- Invitados guardan el mismo avance local sin solicitar nombre ni crear cuentas adicionales.
- Las fichas H2 enlazan únicamente temas relacionados. Las demás mantienen oculto ese bloque.
- Identificadores inválidos muestran error recuperable; los JSON incoherentes no se cargan parcialmente.

## Ocho unidades y 24 microlecciones

### 01 — Anatomía y fisiología básica

ID: `learn_anatomia`. Relación curricular: `ud_anatomia_funcional`.

- `learn_anatomia_01`: Organización del cuerpo humano.
- `learn_anatomia_02`: Principales sistemas corporales.
- `learn_anatomia_03`: Órganos y funciones básicas.

### 02 — Primeros auxilios

ID: `learn_auxilios`. Relación curricular: `ud_primeros_auxilios`.

- `learn_auxilios_01`: Fundamentos de primeros auxilios.
- `learn_auxilios_02`: Reconocimiento de emergencias y solicitud de ayuda.
- `learn_auxilios_03`: Introducción a las lesiones frecuentes.

### 03 — Educación para la salud

ID: `learn_educacion`. Relación curricular: `ud_educacion_salud`.

- `learn_educacion_01`: Salud, enfermedad y prevención.
- `learn_educacion_02`: Hábitos de vida saludables.
- `learn_educacion_03`: Comunicación y promoción de la salud.

### 04 — Salud pública y comunitaria

ID: `learn_comunidad`. Relación curricular: `ud_actividades_salud_publica`, `ud_actividades_salud_comunitaria`, `ud_actividades_epidemiologia`, `ud_asistencia_inmunizaciones`.

- `learn_comunidad_01`: Atención primaria en salud.
- `learn_comunidad_02`: Prevención y vigilancia epidemiológica.
- `learn_comunidad_03`: Inmunizaciones y actividades comunitarias.

### 05 — Bioseguridad

ID: `learn_bioseguridad`. Relación curricular: `ud_bioseguridad`.

- `learn_bioseguridad_01`: Principios de bioseguridad e higiene de manos.
- `learn_bioseguridad_02`: Equipos de protección personal.
- `learn_bioseguridad_03`: Residuos sanitarios, limpieza y desinfección.

### 06 — Cuidados básicos del paciente

ID: `learn_cuidados`. Relación curricular: `ud_asistencia_basica_hospitalaria`.

- `learn_cuidados_01`: Comunicación, dignidad y bienestar.
- `learn_cuidados_02`: Higiene y confort del paciente.
- `learn_cuidados_03`: Movilidad y seguridad del paciente.

### 07 — Signos vitales

ID: `learn_signos`. Relación curricular: `ud_asistencia_basica_hospitalaria`.

- `learn_signos_01`: Temperatura y frecuencia cardíaca.
- `learn_signos_02`: Frecuencia respiratoria y presión arterial.
- `learn_signos_03`: Saturación de oxígeno y registro de resultados.

### 08 — Nutrición y dietas

ID: `learn_nutricion`. Relación curricular: `ud_nutricion_dietas`.

- `learn_nutricion_01`: Nutrientes y grupos alimenticios.
- `learn_nutricion_02`: Alimentación equilibrada e hidratación.
- `learn_nutricion_03`: Introducción a las dietas hospitalarias.

La relación de Signos vitales con Asistencia Básica Hospitalaria es temática e introductoria;
no afirma equivalencia de competencias. Las relaciones de comunidad incluyen las cuatro
unidades del itinerario que abordan salud pública, comunidad, epidemiología e inmunizaciones.
No se añade ninguna asignatura ni cifra curricular a H2.

## Arquitectura y archivos

Java y XML sobre las dependencias existentes. Se conservan namespace/applicationId,
minSdk 24, compile/target 37, AGP 9.5.3, Gradle 9.6.0, daemon JDK 25 y lenguaje Java 11.

| Ubicación | Responsabilidad |
|---|---|
| `assets/content/learning_units.json` | Unidades, objetivos, iconos y relaciones `ud_...` |
| `assets/content/learning_lessons.json` | Lecciones, fuentes compartidas y estado de revisión |
| `models/LearningUnit`, `LearningLesson`, `LearningReference` | Datos Java sencillos |
| `models/LearningCatalog` | IDs, cantidades, campos, orden, relaciones, referencias y estado |
| `models/LearningProgress` | Conteos, primer pendiente y porcentajes sobre IDs vigentes |
| `data/LearningRepository` | Lectura UTF-8 y análisis con org.json del SDK |
| `data/LearningProgressRepository` | Lectura, visita y finalización mediante SQL |
| `database/DatabaseSchema`, `VillaSaludDbHelper` | Esquema 2 y migración aditiva desde 1 |
| `ui/aprende/UnidadesActivity` | Lista de unidades |
| `ui/aprende/UnidadAprendizajeActivity` | Detalle y lista de tres lecciones |
| `ui/aprende/LeccionActivity` | Las 24 lecturas y confirmación |
| `ui/aprende/LearningActivity`, `LearningUi` | Carga/errores y asignación simple de recursos |
| `ui/aprende/LearningUnitAdapter`, `LearningLessonAdapter` | ArrayAdapter con reutilización de filas |
| `InicioActivity`, `AprendeActivity` | Continuación real; no crean perfiles por consultar |
| `FichaUnidadActivity` | Enlaces desde relaciones curriculares verificadas |
| `ProgresoActivity` | Conteo de lecturas real, sin ampliar a H7 |
| `res/layout/*learning*`, `strings_learning.xml`, `drawable/ic_learning_*` | Vistas y recursos reutilizables |
| `AndroidManifest.xml` | Dos Activities internas nuevas; sin permisos nuevos |

También se actualizan README, AGENTS, requerimientos, plan, identidad visual y recursos
multimedia. El inventario exacto de archivos se conserva junto a las evidencias.

`content_version = 1` es el formato educativo, distinto de la versión SQL. Los IDs
`learn_<tema>_0<orden>` son estables para futuras relaciones. Actualizar texto no altera
progreso; cambiar IDs requiere planificar una migración. Las filas desconocidas se ignoran
al calcular avance, sin borrar información. Los catálogos se cargan de forma local y fallan
con mensaje recuperable ante campos ausentes, referencias inexistentes, IDs duplicados,
relaciones inválidas u orden repetido. Solo se acepta el estado de revisión documentado.

## Componentes del sílabo y complementos

Activities, Intents y extras; XML, LinearLayout, TextView, ImageView, Button, ScrollView,
ListView y ArrayAdapter; variables, métodos, condicionales, switch, bucles y eventos OnClick;
SQLiteOpenHelper, SQL, transacciones y validación. Toast informa errores; AlertDialog confirma.

Complementos de baja complejidad:

- JSON local: separa contenido de interfaz, como en H2; org.json ya pertenece al SDK.
- ProgressBar horizontal: expresa avance real junto a texto con conteo y porcentaje.
  El lector de pantalla utiliza el texto; la barra decorativa evita anuncio redundante.
- VectorDrawable: siete símbolos originales consistentes y el libro existente, sin fotos
  ni representaciones clínicas. Shape Drawable y estilos reutilizan superficies de H1.
- BottomNavigationView y AppCompat/Material: existentes en H1; no se añadieron dependencias.

No se incorporan Fragments, RecyclerView, Compose, Kotlin funcional, Room, servicios remotos,
autenticación, IA integrada ni arquitecturas adicionales.

## SQLite y conservación de datos

H1/H2 tenían una sola tabla `local_profile`, sin avances. La versión 2 mantiene exactamente
sus columnas y añade:

```sql
CREATE TABLE lesson_progress (
    lesson_id TEXT PRIMARY KEY NOT NULL,
    profile_id INTEGER NOT NULL CHECK (profile_id = 1),
    completed INTEGER NOT NULL DEFAULT 0 CHECK (completed IN (0,1)),
    completed_at INTEGER,
    last_visited_at INTEGER NOT NULL,
    CHECK ((completed = 0 AND completed_at IS NULL)
        OR (completed = 1 AND completed_at IS NOT NULL)),
    FOREIGN KEY (profile_id) REFERENCES local_profile(_id)
);
```

`onUpgrade(1,2)` ejecuta solo CREATE TABLE. No hay DROP, recreación ni REPLACE. Las claves
foráneas están habilitadas. Explorar listas y fichas no inserta un perfil; visitar una lección
lo asegura con nombre vacío mediante INSERT OR IGNORE dentro de una transacción. Así se
mantienen nombre, ID y creación de cualquier perfil existente.

La clave de lección impide duplicados. Finalizar usa UPDATE con `completed = 0`, conserva
la primera fecha de finalización y actualiza la visita. Fechas en milisegundos del dispositivo;
la marca de visita usa el mayor entre el reloj y la visita anterior + 1 ms para conservar
orden incluso entre dos acciones del mismo milisegundo. No es una fuente de fecha clínica.
Cada operación cierra helper y Cursor con try-with-resources y termina la transacción.

El porcentaje es `completadas * 100 / total`, truncado: 1/3 = 33 %, 2/3 = 66 %, 3/3 = 100 %;
1/24 = 4 %. Se calcula en lectura desde filas reales y los IDs del catálogo. No se guardan
porcentajes derivados ni avances de unidades duplicados. Cambiar o borrar el nombre no
elimina lecturas. Desinstalar o borrar datos de la aplicación sí elimina el contenido local
propio del usuario; no se incluye copia externa ni sincronización.

## Fuentes consultadas y validación

Las lecciones son síntesis educativas originales y ejemplos hipotéticos, sin citas textuales.
No se derivan sílabos oficiales del itinerario. Los materiales institucionales aportados
siguen respaldando exclusivamente la información curricular de H2. La consulta de fuentes
no equivale a revisión clínica ni aprobación académica. Cada lección referencia uno o más
IDs de la siguiente tabla, con URL, organización y fecha en el JSON y en la pantalla.

| ID | Organización | Fuente |
|---|---|---|
| `nci_body` | NCI / NIH | [Introduction to the Human Body](https://training.seer.cancer.gov/anatomy/body/) |
| `nci_functions` | NCI / NIH | [Body Functions & Life Process](https://training.seer.cancer.gov/anatomy/body/functions.html) |
| `nci_cardio` | NCI / NIH | [Introduction to the Cardiovascular System](https://training.seer.cancer.gov/anatomy/cardiovascular/) |
| `minsa_first` | MINSA | [Antes de auxiliar a una persona herida se debe contactar al personal de salud especializado](https://www.gob.pe/institucion/minsa/noticias/14064-minsa-antes-de-auxiliar-a-una-persona-herida-se-debe-contactar-al-personal-de-salud-especializado) |
| `samu` | MINSA | [Solicitar atención médica en caso de emergencia - SAMU](https://www.gob.pe/1013-solicitar-atencion-medida-en-caso-de-emergencia.samu) |
| `injuries` | MedlinePlus / NLM | [Wounds and Injuries](https://medlineplus.gov/woundsandinjuries.html) |
| `promotion` | OMS | [Health promotion](https://www.who.int/health-topics/health-promotion) |
| `activity` | OMS | [Physical activity](https://www.who.int/news-room/fact-sheets/detail/physical-activity) |
| `diet` | OMS | [Healthy diet](https://www.who.int/news-room/fact-sheets/detail/healthy-diet) |
| `phc` | OMS | [Primary health care](https://www.who.int/news-room/fact-sheets/detail/primary-health-care) |
| `surveillance` | OPS | [Vigilancia de las enfermedades prevenibles mediante vacunación](https://www.paho.org/es/temas/inmunizacion/caja-herramientas-inmunizacion/caja-herramientas-inmunizacion-vigilancia) |
| `vaccines` | OMS | [Vaccines and immunization: What is vaccination?](https://www.who.int/news-room/questions-and-answers/item/vaccines-and-immunization-what-is-vaccination) |
| `precautions` | OMS | [Standard precautions in health care](https://www.who.int/publications/m/item/standard-precautions-in-health-care) |
| `hands` | OMS | [Gloves do not replace hand hygiene](https://www.who.int/news/item/05-05-2025-gloves-do-not-replace-hand-hygiene---reminder-from-who) |
| `ppe` | OMS Europa | [Aide-memoire: personal protective equipment](https://www.who.int/europe/publications/i/item/9789289055468) |
| `waste` | OMS | [Health-care waste](https://www.who.int/news-room/fact-sheets/detail/health-care-waste) |
| `rights` | OMS | [WHO launches first ever Patient Safety Rights Charter](https://www.who.int/news/item/18-04-2024-who-launches-first-ever-patient-safety-rights-charter) |
| `safety` | OMS | [Patient safety](https://www.who.int/news-room/fact-sheets/detail/patient-safety) |
| `falls` | OMS | [Falls](https://www.who.int/news-room/fact-sheets/detail/falls) |
| `vitals` | MedlinePlus / NLM | [Vital signs](https://medlineplus.gov/ency/article/002341.htm) |
| `oximetry` | MedlinePlus / NLM | [Pulse Oximetry](https://medlineplus.gov/lab-tests/pulse-oximetry/) |
| `nutrition` | MedlinePlus / NLM | [Nutrition](https://medlineplus.gov/nutrition.html) |
| `ins_food` | INS | [Guías alimentarias para la población peruana](https://www.gob.pe/institucion/ins/campa%C3%B1as/27708-guias-alimentarias-para-la-poblacion-peruana) |
| `support` | MedlinePlus / NLM | [Nutritional Support](https://medlineplus.gov/nutritionalsupport.html) |
| `nci_respiratory` | NCI / NIH | [Introduction to the Respiratory System](https://training.seer.cancer.gov/anatomy/respiratory/) |
| `nci_urinary` | NCI / NIH | [Introduction to the Urinary System](https://training.seer.cancer.gov/anatomy/urinary/) |
| `cdc_clean` | CDC | [Cleaning and Disinfecting](https://www.cdc.gov/hygiene/cleaning-disinfecting/index.html) |

Las 27 fuentes se consultaron en sus sitios oficiales el 2026-12-01. Las referencias están
incluidas en el APK y pueden leerse sin conexión; abrir sus páginas requiere un navegador
con conexión. VillaSalud no realiza solicitudes de red. No se copiaron artículos ni imágenes.

Las 24 lecciones mantienen `sources_consulted_pending_review`: fuentes consultadas,
pendiente de revisión docente y sanitaria. Ese texto es visible en cada lección y unidad.
Se omiten dosis, rangos usados para autodiagnóstico, tratamientos personalizados y
procedimientos invasivos. Se enseña propósito y límites de cuidado, no competencia práctica.
El número general de emergencias médicas SAMU 106 se contrastó en la página de MINSA;
no hay botón que realice llamadas ni permisos de teléfono.

## Pruebas y resultados — histórico anterior a H3.1

| Comprobación ejecutada | Resultado real |
|---|---|
| assembleDebug | Correcto en el último corte compilado |
| testDebugUnitTest | 33/33: 24 anteriores y 9 nuevas |
| lintDebug | 0 errores y 0 advertencias en el último corte compilado |
| Instrumentación, primer intento completo | 40 casos: 26 aprobados y 14 fallidos por pérdida de foco |
| Diagnóstico del primer intento | Captura real con «System UI isn’t responding» sobre la app; se cerró el aviso |
| Segundo intento | Interrumpido al solicitar el usuario cerrar la entrega; log parcial conservado |
| Nueva prueba de cabecera desplazada | Añadida, pendiente de ejecutar |
| Cierre forzado/reapertura, texto al 200 % y horizontal de H3 | Pendientes |

La corrección final conserva una referencia directa a la cabecera de ListView para que
el resumen se actualice aunque esté fuera de pantalla. Se añadió una prueba específica;
este último ajuste no se recompiló ni se ejecutó después de la solicitud de cierre.
El árbol final contiene 41 casos instrumentados (27 previos y 14 nuevos). Debe repetirse
la suite completa sobre un emulador estable antes de aprobar H3. No se alteraron tiempos
de espera para ocultar los errores del entorno.

El primer XML completo y la captura de la incidencia se conservan. El segundo intento no
se presenta como aprobado. El emulador utilizado fue VillaSalud_H3_Test, API 37, con
Wi-Fi y datos desactivados. El AVD Medium_Phone del usuario no se modificó.

Comando utilizado (PowerShell; Xmx limitado por memoria disponible):

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug connectedDebugAndroidTest `
  '-Djavax.net.ssl.trustStoreType=Windows-ROOT' '-Djavax.net.ssl.trustStore=NONE' `
  '-Dorg.gradle.jvmargs=-Xmx1024m -Dfile.encoding=UTF-8' --max-workers=1 --console=plain
```

El almacén de Windows mantiene la validación TLS. Hubo un error inicial de compilación
en las nuevas pruebas por dos importaciones de pressBack; se corrigió. También se
corrigieron tres advertencias de lint (formato del conteo y dos recursos pendientes de H3
que ya no se usaban). Las herramientas de Gradle emitieron una advertencia de protobuf
sobre Unsafe; no procede de la lógica de la aplicación ni equivale a una incidencia de lint.

La carga JSON real se prueba en Android porque org.json es parte del SDK y las pruebas JVM
locales no disponen de su implementación. Las nueve pruebas JVM nuevas comprueban las
reglas puras del catálogo y el cálculo; no se añadieron bibliotecas para simular el parser.
Se conservan las 24 pruebas unitarias previas. Las 27 instrumentadas previas se conservan,
ajustando solo dos expectativas que H3 sustituye: Unidades deja de estar pendiente y SQLite
contiene dos tablas funcionales. Los casos anteriores y sus aserciones restantes se mantienen.

## Evidencias, accesibilidad y límites

Los resultados actuales se encuentran en `docs/evidencias/hito-03/h3-1`; su README
separa los intentos bloqueados, JUnit directo e inspección estática. No hay capturas
funcionales nuevas ni verificación visual de H3. Los informes de la carpeta raíz son
históricos anteriores a H3.1. Allí se guardan informes JVM, lint, el XML instrumentado del
primer intento, la incidencia de System UI y el log parcial de la repetición. El manifiesto
incluye las 27 referencias consultadas. No se entregan capturas funcionales de H3 ni se
presenta el aviso del sistema como evidencia de aceptación visual. Esas capturas quedan
pendientes, al igual que la prueba manual de cierre forzado y reapertura.

Los controles usan dimensiones del diseño existente, textos escalables y botones de al
menos 52 dp. Las lecturas usan ScrollView; las listas tienen cabecera desplazable, sin
ScrollView envolvente. Los botones anterior/siguiente se apilan. Los insets de sistema y
teclado siguen resueltos por BaseActivity. Los símbolos decorativos no repiten los títulos.
No se ha ejecutado una auditoría con usuarios o lector de pantalla; requiere una sesión
específica. La compatibilidad física y API 24 debe verificarse en un dispositivo adicional.

## Criterios de aceptación

| Criterio | Estado al cierre de H3.1 |
|---|---|
| Ocho unidades y 24 lecciones con contenido local | Inventario y campos verificados estáticamente; recorrido Android pendiente de repetición |
| Tres lecciones por unidad, IDs, fuentes y relaciones | Inspección estática correcta; reglas JVM aprobadas por JUnit directo |
| Pantallas reutilizables y enlaces H2 válidos | Código y casos conservados; recorrido instrumentado actual pendiente |
| Avance invitado, repetición sin duplicados y porcentajes | Reglas puras aprobadas; SQL revisado; comprobación Android actual pendiente |
| Migración v1→v2 y conservación de perfil | Código aditivo revisado; prueba histórica conservada, sin repetición H3.1 |
| Continuación y actualización de listas al volver | Referencia de cabecera revisada; compilación y prueba de regresión pendientes |
| Persistencia después de detener el proceso | Pendiente; no se confunde recreación de Activity con cierre forzado |
| Texto al 200 %, horizontal, Atrás y capturas de H3 | Pendientes por bloqueo de ADB |
| Ausencia de regresiones H1/H2 | 41 casos conservados; suite completa sin ejecutar en H3.1 |
| Sílabo y tecnologías existentes | Conservados; sin cambios de lógica, dependencias ni versiones |
| Validación académica y sanitaria | Pendiente; las 24 lecciones mantienen su estado referencial |

No se marca H3 como técnicamente completo hasta cerrar las verificaciones pendientes.

## Recursos pendientes y recomendaciones

- Revisión docente y sanitaria de las 24 lecciones, ejemplos, relaciones y vocabulario antes
  de presentarlos como contenido aprobado. Registrar responsable, fecha y evidencia.
- Confirmar la vigencia del itinerario institucional de H2 con la institución.
- Ocho ilustraciones principales y gráficos opcionales revisados, con licencia y texto alternativo.
  `visual_asset: null` reserva los campos y evita integrar recursos sin revisión.
- Validación en teléfono físico, API mínima, lector de pantalla y con público objetivo.
- No comenzar H4/H5/H6 ni H7 completo sin autorización. No hay compromiso de publicación.

La finalización técnica del hito no representa validación clínica ni curricular.
