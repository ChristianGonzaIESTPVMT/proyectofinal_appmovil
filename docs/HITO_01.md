# Hito 1 — Infraestructura, identidad visual y navegación

Fecha del trabajo: 1 de diciembre de 2026 (America/Lima).
Solo H1 está autorizado. No se implementó contenido de H2 y no se realizaron commits o push.

## Funcionalidades implementadas

- Carga con identidad provisional y apertura real del esquema SQLite, sin temporizador.
  Android 12+ utiliza además la pantalla de arranque del sistema. La carga propia puede
  ser muy breve; no se prolonga para permitir leer sus textos.
- Inicio con institución, Enfermería Técnica, eslogan, ilustración provisional,
  explicación educativa, acceso libre y dos rutas.
- Explora con Nuestra carrera, Competencias, Instrumental y paso a Aprende.
- Aprende con Unidades, Instrumental compartido, Actividades, Cuestionarios y Mi progreso.
- Perfil opcional: normalización de espacios, longitud máxima de 30 puntos de código,
  validación de controles/invisibles, guardado, omisión y edición. Sin datos obligatorios.
- Barra inferior de cuatro destinos, selección activa, Atrás y limpieza del recorrido
  al cambiar de pestaña. Los detalles conservan la ruta de origen.
- SQLite versión 1 con un perfil único y consultas/creación/actualización; sin registros
  de progreso ni tablas futuras artificiales. El nombre no cambia el id ni la creación.
- Estados pendientes explícitos por hito. Mi progreso muestra un estado inicial honesto.

## Pantallas y módulos

| Pantalla | Estado |
|---|---|
| Carga / Inicio (M01) | Implementadas |
| Explora | Auxiliar implementada |
| Nuestra carrera (M02) | Destino pendiente H2 |
| Catálogo de competencias (M03) | Destino pendiente H2 |
| Aprende (M04) | Panel implementado; Unidades pendiente H3 |
| Instrumental médico (M05) | Destino pendiente H4, compartido por ambas rutas |
| Actividades de aprendizaje (M06) | Destino pendiente H5 |
| Cuestionarios (M07) | Destino pendiente H6 |
| Mi progreso (M08) | Estado inicial implementado; avances pendientes H7 |
| Perfil | Auxiliar opcional implementada |

## Arquitectura resultante

```text
pe.edu.iestpvillamaria.villasalud
  ui/inicio        SplashActivity, InicioActivity, ExploraActivity
  ui/carrera       CarreraActivity
  ui/competencias  CompetenciasActivity
  ui/aprende       AprendeActivity, UnidadesActivity
  ui/instrumental  InstrumentalActivity
  ui/actividades   ActividadesActivity
  ui/cuestionarios CuestionariosActivity
  ui/progreso      ProgresoActivity
  ui/perfil        PerfilActivity
  ui/common        BaseActivity, Navigation, PendingActivity
  database         DatabaseSchema, VillaSaludDbHelper
  data             ProfileRepository
  models           LocalProfile
  utils            ProfileValidator
```

Activities con XML y OnClick. BaseActivity comparte el contenedor, insets y tarjetas;
PendingActivity comparte exclusivamente el estado pendiente. Navigation usa Intents:
regresa a Inicio con CLEAR_TOP/SINGLE_TOP y consume el destino recibido antes de abrirlo.
Así queda Inicio → destino principal → detalle; cambiar de pestaña retira el recorrido
anterior. No hay Fragments, RecyclerView, ViewModel ni arquitectura avanzada.

Los paquetes adapters/listas se añadirán cuando haya datos reales que los necesiten.
`assets/content/README.txt` reserva la ubicación del contenido educativo futuro.

## Archivos creados y modificados

- Nuevos AGENTS.md, README.md y documentos REQUERIMIENTOS, IDENTIDAD_VISUAL,
  PLAN_DESARROLLO e HITO_01.
- Activities, validación Java, modelo, repositorio, esquema y helper en los paquetes anteriores.
- Diez layouts XML, menú inferior, selector de navegación, dimensiones, estilos,
  temas claro/arranque, paleta, textos, formas e iconos/ilustración vectoriales locales.
- AndroidManifest: destinos internos no exportados, splash de entrada, identidad provisional,
  sin permisos y backups desactivados. Reglas XML excluyen bases en nube/transferencias.
- Pruebas de ejemplo sustituidas por ProfileValidatorTest, ProfileDatabaseTest y NavigationTest.
- La plantilla MainActivity/activity_main, sus iconos launcher sin uso y el tema nocturno
  vacío fueron sustituidos. El inventario completo está en
  [archivos-cambiados.txt](evidencias/hito-01/archivos-cambiados.txt).
- `app/build.gradle.kts` y alias del catálogo: AndroidX Activity **sin KTX**, misma versión
  1.13.0; no se usan extensiones Kotlin. No se agregaron librerías.
- AGP 9.5.3, Gradle 9.6.0, SDK mínimo 24 y compile/target 37 se conservaron como estaban
  en el árbol de trabajo. Los cambios previos de .idea y wrapper no se sobrescribieron.

## Decisiones y cumplimiento académico

La lógica utiliza Java, métodos, variables, bucles, condicionales, validación, eventos,
Toast y AlertDialog. SQLiteOpenHelper ejecuta SQL con parámetros y transacciones;
Cursor/helper se cierran con try-with-resources. Un CHECK y la clave primaria fijan
el perfil en id 1; UPDATE conserva la identidad y no usa INSERT OR REPLACE.
Consultar o cambiar rutas no crea registros. Guardar vacío mantiene el id sin nombre.
Omitir la edición de un nombre ya guardado no lo borra.

`onUpgrade` bloquea cambios de versión sin migración explícita; no contiene DROP ni
borrado de datos. Las tablas de progreso previstas están documentadas, todavía no creadas.
No se ofrece Continuar aprendiendo porque no existe progreso real en H1; se incorporará
condicionado a datos reales cuando se implemente el avance educativo.

BottomNavigationView, Material básico, Shape/RippleDrawable y VectorDrawable se justifican
en IDENTIDAD_VISUAL.md. AndroidX maneja compatibilidad e insets. Se prefieren LinearLayout,
ConstraintLayout, ScrollView, TextView, EditText, Button e ImageView. No se introducen
mecanismos avanzados para conseguir la apariencia. No hay código funcional Kotlin,
Compose, Room, Firebase, Retrofit, backend, autenticación externa o IA.

Modo claro deliberado, fuentes nativas, texto escalable y tarjetas sin límites de líneas.
Sin animaciones propias; las preferencias del sistema controlan sus transiciones.
No se solicitan permisos ni se imprimen nombres en logs. El APK no tiene acceso INTERNET.
La advertencia CustomSplashScreen se exceptúa solo en SplashActivity y se explica en el
código: el encargo requiere nombre e institución durante la apertura del esquema. No hay
espera artificial, animación propia ni una desactivación general de lint.

## Pruebas ejecutadas y resultados

La ejecución final conjunta terminó con **BUILD SUCCESSFUL**. Se utilizó el wrapper
Windows y el almacén de confianza Windows-ROOT, sin cambiar la verificación HTTPS:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest lintDebug connectedDebugAndroidTest '-Djavax.net.ssl.trustStoreType=Windows-ROOT' '-Djavax.net.ssl.trustStore=NONE' '-Pandroid.testInstrumentationRunnerArguments.additionalTestOutputDir=/sdcard/Android/media/pe.edu.iestpvillamaria.villasalud/hito-01' --max-workers=2 --console=plain
```

| Verificación | Resultado real |
|---|---|
| assembleDebug | Aprobado, APK debug generado |
| testDebugUnitTest | 10 pruebas, 0 fallos, 0 errores, 0 omitidas |
| lintDebug | Aprobado: 0 errores y 4 advertencias |
| connectedDebugAndroidTest | 16 pruebas, 0 fallos, 0 errores, 0 omitidas |
| SQLite | 7 pruebas: ausencia de perfil al consultar como invitado, reapertura, normalización, edición estable, vaciado de nombre, rechazo de datos inválidos, restricción de id y esquema/versionado |
| Navegación y UI | 9 pruebas: ambas rutas y todos los destinos, invitado, guardado/edición/reapertura de Activity, validación, recreación con borrador, cambios repetidos de pestaña, Atrás y capturas |
| Evidencias instrumentadas | 7 capturas reales recuperadas por Gradle y revisadas visualmente |
| git diff --check | Sin errores de espacios; aviso de conversión de línea en .idea/misc.xml preexistente |

Entorno: Medium_Phone, Android 17 / API 37, 1080 × 2400, densidad 420. El emulador
original dejó de estar disponible y se inició el mismo AVD sin ventana para las pruebas.
El daemon usa JDK 25, la compatibilidad Java del módulo sigue en 11. El runner imprimió
además una advertencia de sun.misc.Unsafe de protobuf/JDK; no corresponde al código del APK.

Advertencias lint: tres colores exigidos por la paleta y reservados para futuros estados
(incorrect, warning e information), y Overdraw en include_back, que es un control incluido,
no el fondo de una ventana. No se creó baseline ni se desactivó globalmente lint.

Informes locales regenerables: app/build/reports/tests/testDebugUnitTest/index.html,
app/build/reports/lint-results-debug.html y
app/build/reports/androidTests/connected/debug/index.html.
El resumen de la ejecución se conserva en [resultados-gradle.json](evidencias/hito-01/resultados-gradle.json).

Comprobaciones adicionales mediante ADB y la jerarquía real de UI Automator:

- Instalación del APK debug y arranque por SplashActivity: correctos.
- Creación del nombre de ejemplo Estudiante desde la interfaz; teclado sin cubrir el campo.
- am force-stop, nuevo arranque y acceso a Aprende: conserva Hola, Estudiante.
  Lectura de la BD debug confirma una sola fila id 1 y user_version = 1.
- Escala de texto 2.0: textos y botones se redistribuyen; navegación y formulario
  siguen accesibles por desplazamiento. Se revisaron Inicio, Perfil y Progreso.
- Orientación horizontal: Inicio, Explora, acceso a Aprende y Progreso operativos.
- Se restauraron escala de fuente y preferencias de rotación originales.
- 7 capturas adicionales, 14 en total, revisadas visualmente. Son capturas sin retoques,
  no mockups. Estudiante es exclusivamente un dato de prueba, sin avances inventados.

Resultados en [verificacion-dispositivo.json](evidencias/hito-01/verificacion-dispositivo.json)
y [índice de evidencias](evidencias/hito-01/README.md).
Se limpiaron los datos de ejemplo al terminar y se cerró el emulador sin ventana iniciado
para estas comprobaciones. El APK queda disponible para instalar desde la compilación.

## Errores encontrados y resolución

1. Descarga Maven bloqueada por PKIX/certificado del JDK: se empleó el almacén de confianza
   Windows-ROOT mediante propiedades de ejecución, conservando la validación HTTPS.
2. El atributo XML itemActiveIndicatorEnabled no existe en el recurso Material instalado:
   se retiró el atributo; el tema básico no requiere esa personalización.
3. Lint MissingInflatedId al buscar Atrás en el contenedor: la búsqueda se hace sobre
   la vista del contenido que realmente se acaba de inflar. Los encabezados usan
   ViewCompat para conservar accesibilidad también en API 24 a 27.
4. Imports estáticos ambiguos de Espresso/ViewActions: se hicieron explícitos.
5. ActivityScenario perdía el seguimiento de Inicio tras reemplazar su Intent:
   onNewIntent ahora consume el destino recibido y conserva el Intent de lanzamiento.
   La primera ejecución instrumentada se interrumpió para aplicar esta corrección.
6. Las capturas en archivos privados externos desaparecían al desinstalar el APK de
   prueba: la captura acepta additionalTestOutputDir para que Gradle recupere evidencias
   antes de la limpieza del dispositivo.

## Recursos pendientes y límites

Logo definitivo, fotos institucionales autorizadas, ilustraciones revisadas, contenidos
oficiales y fuentes Poppins/Inter con licencias. No había mockups disponibles. Los vectores
actuales se identifican como provisionales y no pretenden representar instalaciones reales.

Solo se probó ejecución en API 37; API 24 a 36 y dispositivo físico quedan para revisión.
No se afirma haber probado TalkBack, todas las densidades, pantallas de 320 dp, otros
teclados, modo oscuro o reducción de movimiento en cada fabricante. No hay animaciones
propias. La pantalla de carga no se prolongó para capturar una imagen estática.

La persistencia de avances, cuestionarios y actividades corresponde a sus siguientes hitos.
La revisión educativa de especialistas y validación humana con lectores de pantalla
siguen siendo necesarias antes de una entrega institucional. El esquema H1 solo tiene
versión 1; no se afirma haber probado una migración de producción todavía inexistente.

## Criterios de aceptación

| # | Criterio | Estado y evidencia |
|---|---|---|
| 1 | Compilación correcta | Cumplido: assembleDebug |
| 2 | Compatibilidad AGP y Gradle | Cumplido: versiones iniciales conservadas y compilación conjunta exitosa |
| 3 | Identidad visual consistente | Cumplido: recursos centralizados y revisión de capturas reales |
| 4 | Inicio implementado | Cumplido: captura 01 y pruebas UI |
| 5 | Dos rutas operativas | Cumplido: pruebas de descubrimiento y aprendizaje |
| 6 | Perfil opcional | Cumplido: acceso libre y prueba de omisión sin insertar registro |
| 7 | Perfil conservado por SQLite | Cumplido: pruebas SQLite y comprobación tras detener/reabrir el proceso |
| 8 | Barra inferior funcional | Cumplido: selección, repetición de destinos y Atrás probados |
| 9 | Ocho módulos accesibles | Cumplido: rutas probadas; contenido futuro explícitamente pendiente |
| 10 | Sin estadísticas ficticias | Cumplido: estado inicial y única tabla necesaria, esquema probado |
| 11 | Documentación creada | Cumplido: AGENTS, README y cuatro documentos del proyecto |
| 12 | Pruebas y limitaciones reportadas | Cumplido: este informe, resúmenes y capturas |

El cumplimiento corresponde a la infraestructura y destinos de H1, no a contenidos
educativos de hitos posteriores ni a una certificación completa en todos los dispositivos.

## Revisión manual y siguiente hito

Recorrer Inicio → Explora → detalles y regresar; pasar libremente a Aprende; abrir cada
módulo pendiente; omitir perfil, guardar uno, cerrar/abrir la app y cambiar el nombre.
Comprobar barras y teclado, tamaño de fuente grande, rotación, Atrás y TalkBack en un
dispositivo físico. Revisar identidad institucional y licencias antes de sustituir recursos.

Para H2, reunir la información oficial de Nuestra carrera y competencias, fuentes y
aprobación educativa. Definir ids estables y un catálogo local sencillo con ListView y
ArrayAdapter. No iniciar H2 sin autorización.
