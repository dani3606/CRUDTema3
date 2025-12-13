# Gestor de Catálogo de Vehículos Premium

## Descripción General

Aplicación móvil nativa de Android desarrollada en Kotlin que implementa un completo sistema CRUD (Create, Read, Update, Delete) para la gestión de un catálogo de vehículos de lujo. La aplicación permite visualizar, crear, editar y eliminar registros de vehículos con soporte para imágenes remotas y descripciones detalladas.

## Características Principales

- **Gestión Completa de Datos**: Implementación de operaciones CRUD completas con interfaz intuitiva
- **Visualización en Tiempo Real**: RecyclerView optimizado para mostrar catálogos de vehículos
- **Carga de Imágenes**: Integración con Glide para carga eficiente de imágenes remotas
- **Interfaz Moderna**: Uso de Material Design y componentes nativos de Android
- **Aplicación Multi-Activity**: Navegación fluida entre pantallas principales y de edición

## Estructura del Proyecto

```
CRUDTema3/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/apptema3danielcazalilla/
│   │   │   │   ├── MainActivity.kt                 # Pantalla de bienvenida
│   │   │   │   ├── Tienda.kt                      # Pantalla principal del catálogo
│   │   │   │   ├── AddCocheActivity.kt            # Actividad para agregar vehículos
│   │   │   │   ├── EditCocheActivity.kt           # Actividad para editar vehículos
│   │   │   │   ├── MyAdapter.kt                   # Adaptador RecyclerView
│   │   │   │   └── Coche.kt                       # Modelo de datos
│   │   │   ├── res/
│   │   │   │   ├── layout/                        # Archivos XML de interfaces
│   │   │   │   ├── drawable/                      # Recursos gráficos
│   │   │   │   ├── mipmap/                        # Iconos de aplicación
│   │   │   │   └── values/                        # Cadenas y estilos
│   │   │   └── AndroidManifest.xml                # Configuración de la aplicación
│   ├── build.gradle.kts                            # Configuración de construcción
│   └── proguard-rules.pro                          # Reglas de ofuscación
├── gradle/libs.versions.toml                       # Gestión de dependencias
├── build.gradle.kts                                # Configuración raíz
└── readme.md                                       # Este archivo

```

## Especificaciones Técnicas

### Requisitos del Sistema
- **SDK Mínimo**: API 24 (Android 7.0)
- **SDK Objetivo**: API 36 (Android 15)
- **Compatibilidad**: Kotlin 2.0.21, Gradle 8.13.1

### Dependencias Principales
- **AndroidX Core**: Funcionalidades base de Android modernizadas
- **Material Design 3**: Componentes de interfaz de usuario Material 3 (v1.13.0)
- **RecyclerView**: Para listas eficientes de vehículos
- **Glide 4.12.0**: Carga y caché de imágenes remotas
- **ConstraintLayout 2.2.1**: Sistema de diseño flexible
- **JUnit 4.13.2**: Framework de pruebas unitarias
- **Espresso 3.7.0**: Testing de interfaz de usuario

## Componentes Principales

### 1. MainActivity
Pantalla de bienvenida de la aplicación. Presenta un botón que navega hacia el catálogo principal de vehículos.

**Responsabilidades:**
- Iniciador de la aplicación
- Navegación hacia la tienda de vehículos

### 2. Tienda (Catálogo Principal)
Pantalla principal que muestra la lista de vehículos disponibles en un RecyclerView. Permite al usuario visualizar, editar y eliminar vehículos, así como agregar nuevos registros.

**Responsabilidades:**
- Gestión de lista de vehículos en memoria
- Manejo de operaciones CRUD
- Orquestación de actividades secundarias
- Actualización en tiempo real de la interfaz

**Métodos Clave:**
- `onActivityResult()`: Procesa resultados de actividades de agregar/editar

### 3. AddCocheActivity
Formulario para crear nuevos registros de vehículos.

**Campos de Entrada:**
- Título del vehículo
- Descripción detallada
- URL de la imagen

**Validaciones:**
- Todos los campos son obligatorios
- Notificaciones al usuario mediante Toast

### 4. EditCocheActivity
Formulario para modificar registros existentes de vehículos.

**Funcionalidad:**
- Carga automática de datos del vehículo seleccionado
- Edición de todos los campos
- Retorno de cambios a la actividad principal

### 5. Coche (Modelo de Datos)
Clase de datos que representa un vehículo en el catálogo.

```kotlin
data class Coche(
    val titulo: String,
    val descripcion: String,
    val imagenUrl: String
)
```

### 6. MyAdapter
Adaptador personalizado para RecyclerView que gestiona la visualización de vehículos.

**Características:**
- Binding de datos de vehículos a vistas
- Carga de imágenes con Glide
- Gestión de eventos de edición y eliminación
- Notificación de cambios en el conjunto de datos

## Flujo de la Aplicación

```
MainActivity
    |
    v (click botón)
Tienda (Catálogo)
    |
    +-> Agregar (+FAB) --> AddCocheActivity --> Tienda
    |
    +-> Editar (botón) --> EditCocheActivity --> Tienda
    |
    +-> Eliminar (botón) --> Tienda
```

## Modelo de Datos Persistentes

La aplicación mantiene los datos en memoria durante la sesión. Los datos iniciales incluyen tres vehículos premium:

1. **McLaren P1** - Híbrido de Formula 1
2. **McLaren 720S** - Supercar moderno
3. **McLaren Senna** - Vehículo de pista extremo

Nota: Los datos se resetean al cerrar la aplicación. Para persistencia permanente, se recomienda integrar una base de datos local como Room o SQLite.

## Instrucciones de Construcción

### Requisitos Previos
- Android Studio con Kotlin plugin
- JDK 11 o superior
- Gradle Wrapper incluido en el proyecto

### Compilación

```bash
# Limpiar compilaciones previas
./gradlew clean

# Compilar en modo debug
./gradlew assembleDebug

# Compilar en modo release
./gradlew assembleRelease
```

### Ejecución en Emulador o Dispositivo

```bash
# Instalar y ejecutar en dispositivo conectado
./gradlew installDebug

# O a través de Android Studio
# Run > Run 'app' (Shift + F10 en Windows)
```

## Configuración de Permisos

La aplicación requiere el siguiente permiso:
- **INTERNET**: Para descargar imágenes remotas de vehículos

```xml
<uses-permission android:name="android.permission.INTERNET"/>
```

## Oportunidades de Mejora

### Corto Plazo
- Persistencia de datos con Room Database o SQLite
- Búsqueda y filtrado de vehículos
- Soporte para fotografías capturadas desde cámara
- Validación más robusta de URLs de imágenes

### Mediano Plazo
- Integración con API REST para datos dinámicos
- Autenticación de usuarios
- Listados de favoritos
- Comparación de vehículos

### Largo Plazo
- Integración con geolocalización
- Sistema de reservas
- Integración de pagos
- Análisis y estadísticas de uso

## Estándares de Código

- **Lenguaje**: Kotlin 100%
- **Patrón de Arquitectura**: MVC simplificado
- **Nomenclatura**: Convenciones estándar de Kotlin/Android
- **Compatibilidad**: API 24+

## Testing

El proyecto incluye framework de testing:
- **JUnit 4**: Tests unitarios
- **Espresso 3.7.0**: Tests instrumentales de UI

Para ejecutar tests:
```bash
./gradlew test                    # Tests unitarios
./gradlew connectedAndroidTest   # Tests instrumentales
```

## Información del Desarrollador

**Proyecto**: AppTema3DanielCazalilla
**Versión**: 1.0
**Identificador de Aplicación**: com.example.apptema3danielcazalilla
**Tema Visual**: AppTema3DanielCazalilla

## Licencia

Este proyecto fue desarrollado como trabajo académico de programación multimedia.

## Contacto y Soporte

Para reportar problemas o sugerencias, contacte al desarrollador a través de los canales habituales de comunicación del curso.

---

**Última actualización**: 2025
**Estado**: Activo y funcional