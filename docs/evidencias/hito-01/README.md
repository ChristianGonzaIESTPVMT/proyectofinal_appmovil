# Evidencias reales — Hito 1

1 de diciembre de 2026, America/Lima. Medium_Phone, Android 17 (API 37), 1080×2400,
densidad 420. Las primeras siete capturas se tomaron durante NavigationTest y fueron
recuperadas mediante additionalTestOutputDir de Gradle. Las restantes se obtuvieron
con ADB durante comprobaciones adicionales. Son capturas reales sin edición.
Estudiante es un nombre de ejemplo usado exclusivamente para verificar el perfil.

| Captura | Qué muestra |
|---|---|
| [01 Inicio](01-inicio.png) | Identidad provisional, dos rutas y barra inferior |
| [02 Explora](02-explora.png) | Destinos de descubrimiento y cambio de ruta |
| [03 Módulo pendiente](03-modulo-pendiente.png) | Nuestra carrera marcada para H2 |
| [04 Aprende invitado](04-aprende-invitado.png) | Acceso educativo sin perfil |
| [05 Perfil opcional](05-perfil-opcional.png) | Formulario omitible, sin datos obligatorios |
| [06 Aprende con perfil](06-aprende-perfil.png) | Bienvenida con nombre de prueba |
| [07 Progreso inicial](07-progreso-inicial.png) | Estado vacío sin estadísticas |
| [08 Tras reabrir](08-perfil-tras-reabrir.png) | Nombre conservado después de am force-stop y arranque |
| [09 Inicio al 200 %](09-inicio-texto-200.png) | Texto grande, contenido desplazable |
| [10 Perfil al 200 %](10-perfil-texto-200.png) | Botones redistribuidos sin recortar texto |
| [11 Progreso al 200 %](11-progreso-texto-200.png) | Texto educativo grande y desplazamiento |
| [12 Inicio horizontal](12-inicio-horizontal.png) | Adaptación al alto disponible mediante ScrollView |
| [13 Explora horizontal](13-explora-horizontal.png) | Destinos y navegación en horizontal |
| [14 Perfil con teclado](14-perfil-teclado.png) | Márgenes de IME y campo visible |

## Resultados

- assembleDebug aprobado.
- testDebugUnitTest: 10 pruebas, sin fallos, errores u omisiones.
- connectedDebugAndroidTest: 16 pruebas, sin fallos, errores u omisiones.
- lintDebug: 0 errores, 4 advertencias (paleta reservada y Overdraw de un include).
- Perfil único conservado tras detener/reabrir el proceso, verificado en UI y SQL.
- Texto al 200 %, teclado y orientación horizontal comprobados.

Resúmenes: [Gradle](resultados-gradle.json), [dispositivo](verificacion-dispositivo.json).
El [informe H1](../../HITO_01.md) describe decisiones, errores corregidos y limitaciones.
Las capturas prueban los estados mostrados; no certifican accesibilidad completa en
otros dispositivos o con lectores de pantalla. Los ajustes del emulador se restauraron.
