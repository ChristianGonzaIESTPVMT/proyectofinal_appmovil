# VillaSalud: instrucciones permanentes

Proyecto académico de Aplicaciones Móviles, VI semestre de Computación e Informática,
IESTP Villa María, sílabo 2026-II. Estas reglas rigen todos los hitos.

## Tecnología y nivel académico

- Android Studio, lógica Java e interfaces XML. Kotlin DSL solo en Gradle.
- Conservar applicationId/namespace, minSdk y versiones compatibles de SDK, AGP y Gradle.
  No sobrescribir cambios previos del usuario.
- Priorizar ConstraintLayout, LinearLayout, TextView, EditText, Button, ImageView,
  ScrollView; Strings/Colors/Dimensions/Drawable; métodos, variables, tipos, operadores,
  conversiones, if/else/switch, bucles, validación y eventos OnClick.
- Navegar con Activities e Intents y paso de datos. Usar ListView y ArrayAdapter
  cuando basten; no añadir Fragments o RecyclerView sin justificación técnica documentada.
- Persistir con SQLite, SQL y SQLiteOpenHelper. No usar Room, Firebase, Retrofit,
  Hilt/Dagger, Compose, Kotlin funcional, backend, autenticación externa, IA integrada,
  Clean Architecture compleja ni MVVM avanzado.
- RadioGroup/RadioButton, CheckBox, Spinner, Toast, AlertDialog y menús son apropiados
  cuando la funcionalidad los necesite. No incorporarlos únicamente para demostrar uso.
- Complementos permitidos: CardView, ProgressBar, SearchView, Shape/VectorDrawable,
  BottomNavigationView, SharedPreferences, fuentes locales, animaciones XML sencillas,
  JSON educativo local y Material básico. Documentar función y justificación de cada uso.
- Preferir la solución del sílabo; código comprensible y comentado para sustentación.

## Organización y alcance

- Implementar únicamente el hito autorizado. H3 está autorizado: Aprende, ocho unidades, 24 lecciones y persistencia mínima de lecturas. No iniciar H4, H5, H6 ni el sistema completo de H7.
- Ocho módulos: Inicio, Nuestra carrera, Competencias, Aprende, Instrumental,
  Actividades, Cuestionarios y Progreso. Explora, carga y perfil son pantallas auxiliares.
- Paquetes ui por módulo; database para esquema/helper, data para operaciones,
  models para datos y utils para validaciones. Evitar capas o dependencias sin uso.
- Contenido futuro en app/src/main/assets/content, separado de vistas y lógica.
- Mantener estados pendientes visibles; nunca inventar contenido institucional, notas,
  insignias, evaluaciones, actividades completadas ni estadísticas.

## Diseño, accesibilidad y privacidad

- Aplicar docs/IDENTIDAD_VISUAL.md. Centralizar textos, colores, dimensiones, estilos y temas.
- Modo claro prioritario, textos escalables, controles de 48 dp y botones de 52 dp como mínimo.
- Manejar insets del sistema/teclado; usar ScrollView; describir imágenes informativas
  y omitir descripciones redundantes en iconos decorativos. Sin emojis como iconos.
- Offline, sin permisos innecesarios, sin logs personales. Perfil local opcional y único.
- No pedir correo, DNI ni contraseña. Cambiar el nombre no elimina el progreso.
- Cerrar Cursor y SQLiteOpenHelper. Migraciones aditivas versionadas; no DROP/recrear datos.
- No descargar fotos aleatorias ni presentar ilustraciones como fotografías institucionales.

## Flujo de trabajo

1. Inspeccionar Git, instrucciones, Gradle, dependencias y mockups disponibles.
2. Implementar solo el hito con recursos reutilizables y métodos Java sencillos.
3. Ejecutar assembleDebug, testDebugUnitTest y lintDebug; instrumentación si hay dispositivo.
4. Documentar pruebas reales, límites y evidencias en el documento del hito.
5. No afirmar verificaciones no ejecutadas. No hacer commit/push sin autorización explícita.
