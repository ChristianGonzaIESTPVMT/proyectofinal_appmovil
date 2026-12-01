# Evidencias de H3 y revisión H3.1

La revisión actual está en [h3-1/README.md](h3-1/README.md). H3 sigue sin aceptación técnica.
Los archivos de esta carpeta raíz son evidencia histórica anterior a H3.1:

- `resultados-gradle.json`: alcance exacto de los resultados, 33 unitarias y lint 0/0.
- `TEST-*.xml`: informes de pruebas JVM.
- `lint-debug.xml`: último informe de lint sin incidencias.
- `instrumentadas-intento-system-ui.xml`: primer intento completo, 26/40 aprobadas.
- `incidencia-system-ui.png` y `.json`: 14 errores de foco con aviso nativo visible.
- `instrumentadas-repeticion-parcial.*`: repetición interrumpida al solicitar cerrar.
- `verificacion-dispositivo.json`: AVD aislado, API y conectividad desactivada.
- `fuentes-consultadas.json`: 27 fuentes oficiales; no implica revisión de especialistas.
- `archivos-cambiados.txt`: inventario de la entrega, sin commit.

Pendientes: compilar la última corrección de cabecera, ejecutar las 41 instrumentadas,
prueba de cierre forzado y reapertura, texto 200 %, horizontal y capturas funcionales.
La captura incluida documenta un fallo del entorno; no acredita calidad visual de H3.
Los datos de las pruebas son ficticios y se limitan al emulador temporal.
