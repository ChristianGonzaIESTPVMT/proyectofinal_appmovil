# Identidad visual de VillaSalud

Personalidad institucional, sanitaria, humana y educativa. Eslogan: **Descubre, aprende
y cuida.** Los recursos visuales actuales son provisionales y locales; no representan
fotografías ni el logotipo oficial del IESTP Villa María. No había docs/mockups al iniciar H1.

## Paleta centralizada en colors.xml

| Uso | Color |
|---|---|
| Azul institucional / Nuestra carrera | #0D47A1 |
| Turquesa sanitario / Inicio | #009688 |
| Turquesa profundo para texto y botones | #006B70 |
| Superficie turquesa / celeste | #E0F2F1 / #E3F2FD |
| Fondo / superficie | #F5F7FA / #FFFFFF |
| Texto principal / secundario | #10243E / #546E7A |
| Bordes | #DCE4EB |
| Correcto / incorrecto | #2E7D32 / #C62828 |
| Advertencia / información | #E6A23C / #1976D2 |
| Competencias / Aprende | #1565C0 / #00897B |
| Instrumental / Actividades | #0288D1 / #7C3AED |
| Cuestionarios / Progreso | #C77800 / #2E7D32 |

Turquesa profundo se utiliza en controles y etiquetas sobre fondos claros. El ocre
#C77800 identifica el icono de cuestionarios; el texto de estado usa #805000 para mayor
contraste. Los colores de módulo acompañan al icono, nunca son la única indicación.

## Tipografía y dimensiones

H1 utiliza fuentes nativas sans y sans-serif-medium. Poppins para títulos e Inter para
contenidos quedan pendientes de incorporar localmente junto con sus licencias.
No hay descargas de fuentes en tiempo de ejecución.

- Márgenes de 16 dp; espacios de 4, 8, 12, 16, 24 y 32 dp.
- Tarjetas con esquinas de 16 dp; botones de 12 dp, altura mínima de 52 dp.
- Áreas táctiles de 48 dp como mínimo; iconos de navegación de 24 dp.
- Texto educativo de 16 sp, títulos de sección de 20 sp y títulos de pantalla de 24 sp.
- Elevación suave de 1 dp. Sin animaciones personalizadas ni retardos de carga.

`dimens.xml`, `styles.xml` y `themes.xml` centralizan estas decisiones. `strings.xml`
contiene todos los textos estáticos visibles. Los layouts no limitan las líneas de los
párrafos; el formulario usa una sola línea desplazable para el nombre.

## Componentes y justificación académica

| Complemento utilizado | Función y justificación |
|---|---|
| BottomNavigationView y menú XML | Cuatro destinos visibles con selección activa; es el único control Material específico de navegación |
| Shape Drawable / RippleDrawable | Tarjetas y botones redondeados con respuesta táctil usando XML, sin librería de diseño adicional |
| VectorDrawable | Iconos consistentes, logo e ilustración provisionales offline, escalables y sin fotos institucionales inventadas |
| Material Components básico | Tema claro y barra inferior sobre la dependencia ya existente; no introduce arquitectura funcional |
| AndroidX Activity/AppCompat/Core | Activities compatibles, EdgeToEdge y márgenes del sistema; infraestructura de la plantilla, sin Fragments funcionales |
| API de splash del sistema (Android 12+) | Identidad al arrancar sin temporizadores ni nueva dependencia; ventana inicial compatible en versiones anteriores |

Las tarjetas se implementan con LinearLayout y Shape Drawable; no necesitan CardView.
No se añaden ProgressBar, SearchView, fuentes externas, SharedPreferences, JSON o animaciones
sin una necesidad real en este hito. No se crean RecyclerView ni Fragments.

## Navegación y accesibilidad

Inicio / Explora / Aprende / Progreso. Activities e Intents mantienen Inicio como raíz.
Los detalles conservan la pestaña de su ruta, incluido Instrumental desde ambas rutas.
Atrás vuelve al origen y no reinicia el perfil. El formulario puede omitirse.

ScrollView permite desplazarse con texto grande y en orientación horizontal. Insets
aplican márgenes de barras, recortes de pantalla y teclado; la barra inferior no duplica
el margen. Los iconos decorativos se omiten al lector, el logo y la ilustración tienen
descripción, el campo tiene etiqueta y los botones tienen textos explícitos. Las tarjetas
agrupan título y descripción para lectores de pantalla. Se usan encabezados accesibles.

Modo claro prioritario en H1 incluso si el sistema usa modo oscuro. Se retiró el tema
nocturno vacío de la plantilla; los colores semánticos permiten añadir valores nocturnos
revisados en otro hito. No se afirma compatibilidad visual completa con modo oscuro.
Sin animaciones propias, las transiciones quedan bajo el control y las preferencias del sistema.

## Aplicación en H2

Los tres módulos profesionales usan azul con celeste, turquesa profundo con turquesa
claro y violeta con lavanda. Las tarjetas llevan además MP 01/02/03 y títulos, sin
depender exclusivamente del color. Son filas XML de ListView con ArrayAdapter;
los separadores transparentes de 12 dp aportan espacio sin contenedores redundantes.

Las pantallas largas de carrera y ficha usan ScrollView. El catálogo, detalle de módulo
y ruta usan ListView con cabecera desplazable: no hay listas anidadas en ScrollView.
Spinner usa filas XML de texto escalable, mínimo 52 dp y etiqueta asociada. Android
plurals resuelve crédito/créditos, unidad/unidades y demás cantidades.

JSON local es el nuevo complemento: separa datos institucionales y curriculares del
código y permite actualizarlos sin alterar Activities. Se analiza con org.json del SDK;
no se añadió ninguna dependencia. La galería y los recursos de fichas tienen estados
vacíos explícitos, sin fotografías de sustitución ni imágenes generadas.

Las notas de validación usan superficie clara y borde de advertencia; errores de carga
usan texto rojo; el icono de información usa el color ya existente. Así se aplican los
colores que H1 reservaba para estados futuros. La advertencia Overdraw en include_back
se exceptúa solo allí: el ripple pertenece a un control incluido, no al fondo de ventana.

## Aplicación en H3

ListView/ArrayAdapter muestran unidades y lecciones sin listas anidadas. Las cabeceras se
desplazan con el contenido. ProgressBar horizontal muestra el porcentaje entero real; un
TextView contiguo informa conteo y porcentaje para lectores de pantalla. No se comunica
finalización solo mediante color. AlertDialog confirma la lectura y ofrece siguiente o
volver. Siete VectorDrawable originales y el libro existente identifican temas; son
símbolos referenciales, decorativos junto a sus títulos, no ilustraciones anatómicas.
Los textos conservan 16 sp, superficies, colores y dimensiones de H1. Los botones permiten
varias líneas y al menos 52 dp. Los controles anterior/siguiente se apilan para permitir
texto al 200 %. No se añadieron dependencias, fuentes ni animaciones.
