# Evidencias reales — Hito 2

1 de diciembre de 2026, America/Lima. AVD aislado VillaSalud_H2_Test, Android 17,
imagen android-37.1, 1080×2400 y densidad 420. La orientación horizontal es 2400×1080.
Wi-Fi y datos móviles desactivados; la app carece de permiso INTERNET.
Las imágenes son capturas reales sin retoques. No son mockups ni fotos institucionales.

| Captura | Contenido |
|---|---|
| [01 Nuestra carrera](01-nuestra-carrera.png) | Presentación, duración, título y perfil formativo |
| [02 Galería pendiente](02-galeria-pendiente.png) | Estado vacío, contacto y fuente; recapturada por ADB |
| [03 Catálogo](03-catalogo.png) | Resumen 3/6/24, vigencia y primer módulo |
| [04 Módulo profesional](04-modulo-profesional.png) | MP 01, créditos/horas, actividades y fuente |
| [05 Ficha](05-ficha-unidad.png) | Anatomía Funcional con estado referencial |
| [06 Ruta I](06-ruta-semestre-i.png) | Semestre I y sus unidades |
| [07 Ruta VI](07-ruta-semestre-vi.png) | Semestre VI y unidades del MP 03 |
| [08 Ficha VI](08-ficha-semestre-vi.png) | Asistencia al Usuario Oncológico, sin instrucciones clínicas |
| [09 ID inválido](09-identificador-invalido.png) | Estado recuperable hacia el catálogo |
| [10 Tres módulos](10-tarjetas-de-modulos.png) | Tarjetas MP 01/02/03 y datos del itinerario |
| [11 Catálogo al 200 %](11-catalogo-texto-200.png) | Texto ampliado y cabecera desplazable |
| [12 Ficha al 200 %](12-ficha-texto-200.png) | Textos ampliados y nota de validación |
| [13 Ruta al 200 %](13-ruta-texto-200.png) | Selección real del semestre VI |
| [14 Carrera horizontal](14-carrera-horizontal.png) | Adaptación mediante desplazamiento |
| [15 Catálogo horizontal](15-catalogo-horizontal.png) | Jerarquía y barra inferior en horizontal |

Las capturas 01 y 03–09 proceden de la repetición instrumentada; la 02 y 10–15
proceden de ADB con inspección de la jerarquía de la app. UI Automation devolvía un
fotograma anterior al desplazar hasta la galería, por lo que esa imagen se sustituyó
por una captura estable de la pantalla real. No se editaron sus píxeles.

## Resultados conservados

- assembleDebug aprobado; lintDebug: 0 errores y 0 advertencias.
- 24 pruebas unitarias (10 H1 + 14 H2), sin fallos, errores u omisiones.
- 27 instrumentadas (16 H1 + 11 H2), sin fallos, errores u omisiones.
- Repetición específica del caso de capturas: 1 aprobada.
- Recorrido de las 24 fichas y los seis semestres, sin crear perfil.
- Perfil previamente guardado conserva id, nombre y fecha de creación.
- Galería vacía, texto 200 % y horizontal revisados.

[Resumen Gradle](resultados-gradle.json), [XML de las 27 pruebas](instrumentadas-completas.xml),
[XML de repetición](capturas-repeticion.xml), [verificación adicional](verificacion-dispositivo.json)
y [fuentes recibidas](fuentes-recibidas.json).

El reporte temporal de app/build/reports/androidTests corresponde a la última ejecución
filtrada de capturas; el XML completo preservado aquí acredita la batería de 27.
Consultar [HITO_02.md](../../HITO_02.md) para decisiones, criterios, limitaciones y recursos.
No se afirma revisión completa con TalkBack, otros niveles de Android o equipos físicos.
Se restauraron los ajustes y se retiró el AVD temporal de pruebas al finalizar.
