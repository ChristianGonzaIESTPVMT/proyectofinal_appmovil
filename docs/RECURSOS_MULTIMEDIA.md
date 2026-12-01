# Recursos multimedia de VillaSalud

## Estado de H2

No se recibieron fotografías institucionales autorizadas ni clips de video. La galería
muestra un estado vacío y las fichas indican que sus recursos visuales están pendientes.
Los vectores locales de H1/H2 son referencias gráficas, no fotografías del instituto.
No se descargó ni generó material fotográfico de sustitución.

## Meta de recopilación: 60 fotografías y 12 clips

El encargo fija esa meta. No se aportó un inventario detallado de las tomas; la siguiente
asignación es una propuesta de organización, pendiente de aprobación institucional.
Las cantidades son objetivos de recopilación, no recursos disponibles.

| Grupo | Fotos previstas | Clips previstos | Fuente prevista | Disponibilidad y autorización | Ubicación prevista |
|---|---:|---:|---|---|---|
| Institucionales: acceso, fachada y espacios comunes | 10 | 2 | Registro autorizado en el IESTP | Pendientes de captura y autorización | assets/media/institucional/ |
| Laboratorios: espacios y materiales de formación | 14 | 3 | Laboratorios autorizados de Enfermería Técnica | Pendientes de captura y autorización | assets/media/laboratorios/ |
| Instrumental: instrumentos de enseñanza identificados | 14 | 2 | Material de laboratorio validado por docente | Pendientes de captura, identificación y autorización | assets/media/instrumental/ |
| Actividades formativas: demostraciones y equipos de práctica | 16 | 3 | Sesiones de enseñanza acordadas con la institución | Pendientes de captura y autorización de participantes | assets/media/actividades/ |
| Promocionales: programa y vida académica | 6 | 2 | Producción del equipo con aprobación institucional | Pendientes de producción y autorización de difusión | assets/media/promocion/ |
| Total planificado | 60 | 12 | Material propio o institucional autorizado | 0 fotografías / 0 clips incorporados en H2 | Integración prevista en H8 |

Los clips pueden mostrar espacios, instrumental y actividades con materiales de
simulación. El video promocional final de 30 a 60 segundos se definirá posteriormente;
no se presenta como un recurso existente ni se implementa reproducción de video en H2.

## Registro por recurso al recibirlo

Anotar id estable, nombre de archivo, descripción accesible, fecha de captura, autor o
fuente, titular de derechos, autorización de uso y difusión, personas identificables,
revisión docente, ubicación en la app y estado (recibido / revisado / autorizado / integrado).
Conservar el permiso con el registro antes de copiar el archivo al APK. Usar nombres
como institucional_001.jpg y laboratorio_001.mp4; no incluir nombres personales en rutas.

No incorporar fotografías de pacientes, historias clínicas, pantallas con información
clínica privada ni documentación sensible. Las prácticas se representarán con espacios,
materiales y simulación autorizada. La autorización de las personas que aparezcan debe
resolverse antes de publicar. No enviar solicitudes ni publicar material automáticamente.

## Preparación técnica y destino

- Carrera: gallery_status=pending y gallery_images=[] en institutional_info.json.
- Fichas: visual_asset=null. Cada futura imagen deberá tener descripción, fuente y permiso.
- Los ids de unidades enlazarán recursos con el catálogo y futuras lecciones.
- Preferir imágenes locales optimizadas JPG/PNG/WebP y dimensiones adecuadas a móviles.
- Validar que las imágenes no contengan datos privados o texto ilegible.
- No añadir dependencias de carga de red ni permisos para mostrar recursos locales.
- El cargador H2 rechaza recursos no integrados: H8 deberá ampliar lectura y presentación
  junto con el registro de autorizaciones, manteniendo un estado vacío si faltan archivos.

## Fuentes e inventario recibido

El itinerario PDF, el sílabo de Aplicaciones Móviles y el encargo académico DOCX están
en docs/fuentes. Son documentos de referencia, no fotografías de galería ni clips.
La meta 60/12 y las categorías proceden del encargo H2 del usuario. Las tomas concretas,
los permisos y las licencias de Poppins/Inter siguen pendientes. No se atribuye una
licencia de reutilización a las imágenes de la página institucional.

## Recursos de Aprende — H3

Se integraron siete símbolos VectorDrawable originales (cuerpo genérico, auxilios, comunidad,
escudo, cuidado, signos y nutrición); educación reutiliza el libro de H1. No tienen origen
fotográfico ni representan anatomía clínica. Los iconos se resuelven por una lista cerrada.
Cada unidad y lección reserva `visual_asset: null` en JSON. El cargador exige ese estado
hasta que exista un recurso revisado y se documente su integración. Para incorporar una
imagen, registrar autor, licencia, permiso si procede, texto alternativo y revisión
académica/sanitaria, y añadir una ruta local permitida al cargador y layout.

Pendientes: ilustración principal revisada para cada una de las ocho unidades; diagramas
opcionales de organización corporal y conceptos de signos vitales; material de higiene
aprobado. No son necesarios para usar las 24 lecciones. No se descargaron fotos ni se
presentan imágenes generadas como institucionales.
