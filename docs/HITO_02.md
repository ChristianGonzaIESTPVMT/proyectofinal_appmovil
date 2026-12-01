# Hito 2 — Nuestra carrera y catálogo de competencias

Fecha: 1 de diciembre de 2026 (America/Lima). Alcance autorizado: solo H2.
No se inicia H3 ni se realizan commits o push.

## Objetivo y resultado funcional

Implementar M02 y M03 como una ruta informativa libre y offline: Nuestra carrera,
tres módulos profesionales, 24 fichas curriculares y una ruta de seis semestres.
Se conserva la infraestructura H1, su identidad visual, el perfil opcional y SQLite.

## Funcionalidades y pantallas

| Pantalla | Funcionalidad |
|---|---|
| Nuestra carrera | Presentación, descripción institucional, duración, título, perfil formativo, campo laboral referencial, itinerario, galería vacía, contacto y enlaces |
| Catálogo de competencias | Indicadores reales 3/6/24, tarjetas de MP 01–03, enlace a ruta formativa |
| Detalle de módulo profesional | Síntesis general, semestres, horas, créditos, actividades referenciales, fuente y unidades |
| Ficha de unidad | Una Activity reutilizable por id: datos curriculares, introducción, temas, importancia, fuente y validación |
| Ruta formativa | Spinner para seis semestres y ListView de las unidades correspondientes |
| Estado de contenido no disponible | Manejo de id ausente/desconocido y errores de lectura, con regreso al catálogo |

Nuestra carrera accede al catálogo, a la ruta, a la página oficial mediante navegador
externo y al panel Aprende ya existente. Solo el enlace externo requiere Internet.
No hay formulario obligatorio, registros nuevos al explorar, lecciones de H3 ni avances ficticios.

## Arquitectura y archivos principales

```text
assets/content/
  institutional_info.json       Institución, contacto, fuentes y resumen curricular
  professional_modules.json     Tres módulos profesionales
  curriculum_units.json         24 unidades con ids estables y estado referencial
models/
  InstitutionalInfo.java
  ProfessionalModule.java
  CurriculumUnit.java
  CurriculumCatalog.java        Búsquedas, filtros y validación sin Android
data/CurriculumRepository.java  Lectura UTF-8 y análisis con org.json del SDK
adapters/
  ProfessionalModuleAdapter.java
  CurriculumUnitAdapter.java
ui/common/
  CurriculumActivity.java       Carga, errores, cabecera de ListView e Intents
  CurriculumUi.java             Formatos, plurales, colores y listas de texto
ui/carrera/CarreraActivity.java
ui/competencias/
  CompetenciasActivity.java
  ModuloProfesionalActivity.java
  FichaUnidadActivity.java
  RutaFormativaActivity.java
```

No hay Fragments, RecyclerView, ViewModel, Room o arquitectura avanzada. ListView se
usa con cabecera desplazable; no se anida dentro de ScrollView. Las filas se reciclan
con convertView en ArrayAdapter. Spinner actualiza una copia de la lista sin modificar
el catálogo original y conserva el semestre al recrear la Activity. Los Intents pasan
únicamente el id del módulo/unidad o el número de semestre, no todo el contenido.

El esquema SQLite permanece en versión 1 y los archivos database/ProfileRepository
no se modifican. El repositorio curricular no importa ni consulta el perfil.

### Archivos modificados

- CarreraActivity y CompetenciasActivity sustituyen los destinos pendientes de H1.
- BaseActivity incorpora una sobrecarga setText para contenido local.
- AndroidManifest registra tres Activities internas adicionales, sin permisos nuevos.
- Diez layouts nuevos, dos vectores informativos, fondo de nota y textos/plurales XML.
- include_back: excepción localizada y justificada del falso positivo Overdraw.
- JSON, modelos, repositorio y adapters anteriores.
- Nuevas pruebas CurriculumCatalogTest, CurriculumContentTest y CurriculumNavigationTest.
- NavigationTest conserva sus nueve casos: cambia la expectativa de carrera/catálogo
  a contenido funcional; la captura del estado pendiente pasa a Instrumental, aún pendiente.
- AGENTS, README, REQUERIMIENTOS, IDENTIDAD_VISUAL y PLAN_DESARROLLO actualizados.
- Nuevo RECURSOS_MULTIMEDIA e informe/evidencias H2. Las fuentes del usuario en
  docs/fuentes se leen sin modificarlas. Los documentos/evidencias históricos de H1 se conservan.

El inventario exacto del árbol está en
[archivos-cambiados.txt](evidencias/hito-02/archivos-cambiados.txt).

No se cambian versiones, dependencias, applicationId, namespace, SDK, JDK del proyecto
o wrapper. Se mantienen AGP 9.5.3, Gradle 9.6.0, minSdk 24 y compile/targetSdk 37.

## Componentes del sílabo aplicados

Java, XML, Activities, Intents y paso de datos, LinearLayout, TextView, ImageView,
Button, ScrollView, ListView, ArrayAdapter, Spinner, métodos, variables, conversiones,
if/else/switch, bucles, validación y eventos OnClick. Toast comunica ausencia de navegador.
Recursos Strings/Colors/Dimensions y plurals centralizan textos y cantidades.
Los insets y la navegación inferior de H1 siguen compartidos.

### Complementos y justificación

| Componente | Justificación |
|---|---|
| JSON local y org.json del SDK | Datos institucionales separados de Activities; actualizables y offline sin agregar dependencias |
| VectorDrawable y Shape Drawable | Indicadores y estados vacíos coherentes con H1, sin fotografías inventadas |
| BottomNavigationView / Material básico | Reutilización de la barra y el tema ya existentes, sin nueva arquitectura |
| AndroidX ViewCompat | Encabezados y agrupación de textos accesibles también en API 24–27 |

No se implementa carga de imágenes de red, galería multimedia real o reproducción de video.

## Fuentes institucionales y contenido referencial

1. [Itinerario proporcionado](fuentes/IntinerarioEnfermeria.pdf), página 1, revisada
   mediante extracción y render. Sustenta nombres, distribución por semestre,
   créditos/horas de cada unidad y módulo y totales 134/3240, 101/2430 y 810.
2. Encargo H2 del usuario: título profesional, duración de tres años, descripción,
   dirección, teléfono, turnos y descripciones generales de módulos. Se identifica
   como información proporcionada; contacto y vigencia requieren reconfirmación.
3. [Página institucional](https://iestpvillamaria.edu.pe/programas/enfermeria-tecnica).
   La extracción directa devuelve una aplicación JavaScript sin contenido renderizado.
   La búsqueda del dominio muestra título y una descripción coincidentes, pero no
   permitió reconfirmar todos los datos de contacto. No se usan datos de otras instituciones.
4. [Sílabo de Aplicaciones Móviles](fuentes/SILABO%20APLIC%20MOVL%202026%20II%20%281%29.pdf)
   y [encargo académico DOCX](fuentes/cls%2014-15%20pc%20apps%20proyecto%20final%20DIURNO.docx) aportados: contexto y restricciones de implementación.

Se presentan los seis semestres como itinerario proporcionado con vigencia actual
pendiente de confirmación, no como una certificación de la malla vigente en 2026/2027.
Las normas de 2010 se citan únicamente como referencias que aparecen en ese documento;
no se afirma su vigencia jurídica actual ni se interpretan requisitos normativos.

Se normaliza capitalización/acentos de títulos sin cambiar su significado. La formación
transversal se muestra solo en horas; no se inventan nombres de asignaturas.

Las introducciones, tres temas generales por unidad, importancia y campo laboral son
contenido referencial, pendiente de revisión docente, no sílabos ni competencias oficiales.
Las actividades de módulo son síntesis de las descripciones generales del encargo,
también referenciales. No se agregan instrucciones clínicas, dosis, diagnósticos o tratamientos.
No se inventan requisitos, vacantes, costos ni fechas de Admisión 2027.

Las colecciones Java ArrayList y HashSet se usan para listas y detección de ids/semestres
repetidos. Son operaciones locales pequeñas, sin una librería o arquitectura adicional.

## Datos y validaciones

- IDs estables mp_01, mp_02 y mp_03; unidades ud_<nombre_sin_acentos>.
- Relación unit.module_id → module.id; unidad y módulo deben compartir semestre.
- Sin ids duplicados, rangos solapados, semestres vacíos o totales inconsistentes.
- Distribución de unidades I–VI: 4, 3, 4, 5, 4, 4.
- MP 01: 7 unidades, 31 créditos y 756 horas; MP 02: 9, 35 y 828; MP 03: 8, 35 y 846.
- Las sumas de créditos y horas de unidades deben coincidir con su módulo.
- El cargador exige tres módulos y 24 unidades en la versión 1 del contenido.
- Id inválido muestra un estado recuperable; semestre externo fuera de 1–6 vuelve a I.
- Las futuras lecciones podrán referenciar curriculum_unit_id; H2 no crea lecciones,
  identificadores de lecciones ficticias ni tablas educativas en SQLite.

## Pruebas y resultados reales

assembleDebug, testDebugUnitTest y lintDebug ya se ejecutaron correctamente sobre H2.
Las 14 pruebas nuevas de reglas Java y las 10 previas del perfil pasaron (24 en total).
La última ejecución de lint no encontró problemas: 0 errores y 0 advertencias.
La batería completa de Android terminó con **27 pruebas, 0 fallos, 0 errores y 0
omisiones**, incluyendo las 16 de H1 y las 11 nuevas de H2 (4 de contenido y 7 de UI).
Se recorrieron efectivamente las 24 fichas desde los tres listados de módulos y los
seis semestres mediante Spinner. También se comprobó el acceso como invitado y que
explorar conserva id, nombre y fecha de creación de un perfil ya guardado.

| Tarea | Resultado |
|---|---|
| assembleDebug | BUILD SUCCESSFUL; APK debug disponible |
| testDebugUnitTest | 24 pruebas aprobadas: 10 H1 y 14 H2 |
| lintDebug | No issues found: 0 errores y 0 advertencias |
| connectedDebugAndroidTest, batería completa | 27 aprobadas: 16 H1 y 11 H2 |
| Repetición del caso de capturas | 1 prueba adicional aprobada tras ajustar la sincronización |
| Funcionamiento offline | Wi-Fi y datos móviles desactivados, wifi_on=0 y mobile_data=0; sin permiso INTERNET |
| Integridad del perfil | Identidad, nombre y creación conservados al explorar |
| Versiones y persistencia | Sin cambios en Gradle, SDK, dependencias, esquema/helper SQLite o ProfileRepository |

Comando de batería completa en PowerShell:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug connectedDebugAndroidTest '-Djavax.net.ssl.trustStoreType=Windows-ROOT' '-Djavax.net.ssl.trustStore=NONE' '-Dorg.gradle.jvmargs=-Xmx1024m -Dfile.encoding=UTF-8' '-Pandroid.testInstrumentationRunnerArguments.additionalTestOutputDir=/sdcard/Android/media/pe.edu.iestpvillamaria.villasalud/hito-02-output' --max-workers=1 --console=plain
```

La repetición añade el argumento
`-Pandroid.testInstrumentationRunnerArguments.class=pe.edu.iestpvillamaria.villasalud.ui.CurriculumNavigationTest#captureRealHitoTwoScreens`.
No se filtró la batería completa inicial. El reporte de esa batería se conserva en
[instrumentadas-completas.xml](evidencias/hito-02/instrumentadas-completas.xml); la repetición
en [capturas-repeticion.xml](evidencias/hito-02/capturas-repeticion.xml) y el resumen en
[resultados-gradle.json](evidencias/hito-02/resultados-gradle.json). El reporte temporal
en app/build/reports/androidTests refleja la última ejecución, que es la repetición de capturas.

Se creó el AVD aislado VillaSalud_H2_Test para evitar tocar los datos de Medium_Phone.
Entorno: Android 17, imagen android-37.1, 1080×2400, densidad 420, sin red y sin ventana.
Por la memoria disponible se usó un worker y heap Gradle de 1 GiB, sin modificar el
archivo gradle.properties. La configuración del proyecto y su JDK 25 se conservaron.
El aviso sun.misc.Unsafe de protobuf/JDK del runner es externo al código de la app.

La captura automática de galería devolvió un fotograma anterior aun tras repetir la
prueba y esperar inactividad. La galería se comprobó por UI y se recapturó mediante ADB
sobre el estado visible real, sin retocar la imagen. Esto no implica una espera de carga
en la app. Los estados y recorridos se verifican con pruebas, además de revisar imágenes.

Revisión adicional mediante ADB y jerarquía real de UI Automator:

- Galería vacía y datos de contacto comprobados y capturados tras desplazar la pantalla.
- Tarjetas de los tres módulos revisadas, con colores suaves diferenciados y cifras del itinerario.
- Escala de fuente 2.0: catálogo, ficha de Anatomía Funcional y selección del semestre VI
  utilizables por desplazamiento; textos revisados sin desbordamiento horizontal.
- Orientación horizontal 2400×1080: Nuestra carrera, catálogo, segundo módulo profesional
  y ficha de Documentación en Salud abiertos correctamente.
- Wi-Fi y datos móviles permanecieron desactivados. No se utilizó el enlace externo
  durante la prueba offline.
- Escala y rotación restauradas a sus valores originales. Se cerró y retiró únicamente
  el AVD temporal de pruebas; Medium_Phone y sus datos no se modificaron.

Se conservan **15 capturas reales sin edición**: ocho de la repetición instrumentada,
la galería recapturada por ADB y seis capturas adicionales de tarjetas, texto ampliado
y horizontal. Ver [índice de evidencias](evidencias/hito-02/README.md) y
[verificacion-dispositivo.json](evidencias/hito-02/verificacion-dispositivo.json).
El APK final se volvió a ensamblar correctamente tras corregir únicamente el README
local de assets; no cambió la lógica ni los tres JSON probados.
El primer script auxiliar de revisión terminó antes de la transición al catálogo; se
ajustó la espera por la vista destino y se repitió completo con resultado correcto.
No se usó ese intento incompleto para afirmar el resultado de fuente ampliada u horizontal.

### Revisión de las cuatro advertencias de H1

Los colores incorrect, warning e information ahora se utilizan en error de contenido,
nota de vigencia e iconos informativos. El ripple de include_back no es una raíz de
ventana: se documenta el falso positivo y se exceptúa Overdraw exclusivamente allí.
No hay baseline ni desactivación global de lint. También se corrigieron nuevos avisos:
plurales con Android plurals y contenedores de fila redundantes con separadores de ListView.

## Recursos pendientes y limitaciones

- Confirmación institucional de vigencia curricular, contacto y horarios.
- Revisión docente de introducciones, temas, importancia, actividades y campo laboral.
- Competencias oficiales detalladas, no aportadas; no se inventan para completar fichas.
- Fotografías y clips autorizados: meta de recopilación 60/12, todavía 0 incorporados.
- Logo definitivo y Poppins/Inter con sus licencias; siguen fuentes nativas.
- Recursos visuales reales: el cargador conserva galería vacía y visual_asset=null;
  su integración futura requerirá ampliar las vistas y validar permisos según el plan.
- Solo se probó ejecución en API 37; API 24–36 y equipos físicos requieren revisión.
- TalkBack, modo oscuro, pantallas de 320 dp y otros teclados quedan sin prueba específica.
- No se ensayó una migración de producción: el esquema permanece en versión 1.
- La apertura del navegador externo debe comprobarse con conexión en el dispositivo final.

El plan completo, fuentes, estado y autorizaciones se documentan en RECURSOS_MULTIMEDIA.md.
No se afirma que las unidades referenciales hayan sido aprobadas por docentes.

## Criterios de aceptación

| Criterio | Estado / evidencia |
|---|---|
| Nuestra carrera funcional | Cumplido: información, enlaces internos, contacto y galería; pruebas UI |
| Catálogo de tres módulos | Cumplido: carga validada y tarjetas probadas |
| 24 fichas accesibles | Cumplido: recorrido automatizado de las 24 desde sus listados |
| Ruta de seis semestres | Cumplido: Spinner, distribución exacta y recreación probados |
| Datos institucionales organizados | Cumplido: JSON local, modelos y fuentes identificadas |
| Contenido referencial identificado | Cumplido: notas en catálogo, módulo y ficha; estados validados |
| Sin registro obligatorio | Cumplido: navegación como invitado sin insertar perfil |
| Contenido principal offline | Cumplido: batería sin Wi-Fi/datos y sin permiso INTERNET |
| Identidad visual consistente | Cumplido: recursos H1 y revisión de capturas normales/200 %/horizontal |
| Tecnología acorde al sílabo | Cumplido: Java/XML, Activities/Intents, ListView/ArrayAdapter/Spinner |
| Pruebas anteriores y nuevas documentadas | Cumplido: 24 unitarias, 27 instrumentadas y repetición del caso de capturas |
| Datos de usuario preservados | Cumplido: sin cambios de SQLite y prueba de perfil previo con id/nombre/creación intactos |
| Implementación documentada | Cumplido: informe, README, plan actualizado, fuentes y registro multimedia |

El cumplimiento es del alcance informativo H2. No sustituye la confirmación institucional
ni la revisión docente de textos referenciales.

## Recomendaciones para H3 (sin iniciarlo)

Validar primero las fichas con el docente y confirmar el itinerario con la institución.
Definir un grupo pequeño de lecciones educativas revisadas y relacionarlas con ids ud_...
existentes. Mantener Java/XML y componentes del sílabo; no introducir servicios o
arquitecturas adicionales. Incorporar material gráfico solo con fuente y permiso.
