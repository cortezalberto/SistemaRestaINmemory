# Sistema de Gestión de Restaurante

Un sistema completo de gestión de restaurantes desarrollado en Java con arquitectura orientada a objetos, diseñado para manejar múltiples sucursales, gestión de inventario, pedidos y clientes.

## 🚀 Características Principales

- **Gestión Multi-Sucursal**: Soporte para múltiples empresas y sucursales
- **Catálogo de Productos**: Manejo de artículos manufacturados e insumos
- **Sistema de Pedidos**: Gestión completa de pedidos con detalles
- **Gestión de Clientes**: Registro de usuarios y direcciones
- **Sistema de Promociones**: Promociones con restricciones temporales y por tipo
- **Categorización Jerárquica**: Organización de productos en categorías y subcategorías
- **Gestión Geográfica**: Estructura completa país → provincia → localidad → domicilio

## 📋 Requisitos Previos

- **Java**: JDK 11 o superior
- **Gradle**: 7.0 o superior (incluido wrapper)
- **IDE**: IntelliJ IDEA, Eclipse, o VS Code recomendados

## 🛠️ Instalación y Configuración

### 1. Clonar el Repositorio
```bash
git clone <url-del-repositorio>
cd sistemaRestau-main
```

### 2. Verificar Instalación de Java
```bash
java -version
```

### 3. Construir el Proyecto
```bash
# En Windows
gradlew.bat build

# En Linux/Mac
./gradlew build
```

## 🎯 Comandos de Desarrollo

### Comandos Principales

| Comando | Windows | Linux/Mac | Descripción |
|---------|---------|-----------|-------------|
| **Construir** | `gradlew.bat build` | `./gradlew build` | Compila y construye todo el proyecto |
| **Ejecutar** | `gradlew.bat run` | `./gradlew run` | Ejecuta la aplicación principal |
| **Limpiar** | `gradlew.bat clean` | `./gradlew clean` | Elimina archivos de construcción |
| **Compilar** | `gradlew.bat compileJava` | `./gradlew compileJava` | Solo compila el código Java |

### Ejemplo de Ejecución
```bash
# Limpiar y construir
gradlew.bat clean build

# Ejecutar la aplicación
gradlew.bat run
```

## 🏗️ Arquitectura del Sistema

### Estructura del Proyecto
```
src/main/java/org/example/
├── entidades/          # Entidades del dominio
├── repositorio/        # Patrón Repository para acceso a datos
└── Main.java          # Punto de entrada de la aplicación
```

### Patrones de Diseño Implementados

1. **Patrón Repository**: Abstracción del acceso a datos
2. **Patrón Builder**: Construcción fluida de objetos complejos (Lombok)
3. **Template Method**: Clase base con métodos abstractos
4. **Composition**: Relaciones entre entidades

### Entidades Principales

#### 🏢 Estructura Empresarial
- **Empresa**: Entidad raíz del sistema
- **Sucursal**: Ubicaciones físicas de la empresa

#### 📦 Catálogo de Productos
- **Articulo** (abstracto)
  - **ArticuloInsumo**: Ingredientes y materias primas
  - **ArticuloManufacturado**: Productos terminados con recetas

#### 🛒 Gestión de Pedidos
- **Pedido**: Orden principal
- **DetallePedido**: Líneas de pedido con cantidades y precios

#### 👥 Gestión de Clientes
- **Cliente**: Información del cliente
- **Usuario**: Datos de acceso y contacto
- **Domicilio**: Direcciones de entrega

#### 🌍 Estructura Geográfica
- **Pais** → **Provincia** → **Localidad** → **Domicilio**

#### 🏷️ Organización
- **Categoria**: Clasificación jerárquica de productos
- **Promocion**: Campañas promocionales con restricciones

## 🔧 Tecnologías Utilizadas

### Core
- **Java**: Lenguaje principal
- **Gradle**: Sistema de construcción
- **Lombok**: Reducción de código boilerplate

### Características de Lombok
- `@SuperBuilder`: Patrón Builder para jerarquías de herencia
- `@Getter/@Setter`: Generación automática de métodos
- `@NoArgsConstructor/@AllArgsConstructor`: Constructores
- `@EqualsAndHashCode`: Implementación de equals y hashCode

## 📊 Modelo de Datos

### Relaciones Principales
```
Empresa
├── Sucursal (1:N)
    ├── Categoria (1:N)
    │   ├── Articulo (1:N)
    │   └── Subcategorias (1:N)
    ├── Promocion (1:N)
    └── Pedido (1:N)
        └── DetallePedido (1:N)

Cliente
├── Usuario (1:1)
└── Domicilio (1:N)
```

### Campos Comunes (Clase Base)
Todas las entidades heredan de `Base.java`:
- `id`: Identificador único
- `nombre`: Nombre descriptivo
- `eliminado`: Flag de eliminación lógica

## 🚦 Inicialización del Sistema

El sistema incluye datos de prueba pre-cargados en `Main.java`:

### Datos Inicializados
- ✅ Estructura geográfica completa
- ✅ Empresa con múltiples sucursales
- ✅ Catálogo de productos (insumos y manufacturados)
- ✅ Categorías organizadas jerárquicamente
- ✅ Promociones con restricciones temporales
- ✅ Clientes y usuarios de ejemplo

## 🔍 Funcionalidades del Repository

### Operaciones CRUD Disponibles
```java
// Crear
T save(T entity)

// Leer
Optional<T> findById(Long id)
List<T> findAll()

// Actualizar
T update(T entity)

// Eliminar
void deleteById(Long id)
```

### Características Avanzadas
- **Eliminación Lógica**: Los registros se marcan como eliminados
- **Generación Automática de ID**: Usando `AtomicLong`
- **Reflexión**: Actualización dinámica de campos

## 🎯 Casos de Uso Principales

1. **Gestión de Sucursales**: Crear y administrar múltiples ubicaciones
2. **Catálogo de Productos**: Mantener inventario de insumos y productos terminados
3. **Procesamiento de Pedidos**: Crear pedidos con múltiples artículos
4. **Gestión de Clientes**: Registrar clientes con múltiples direcciones
5. **Promociones**: Configurar ofertas con restricciones temporales

## 🚀 Próximos Pasos Recomendados

### Mejoras Sugeridas
- [ ] Implementar persistencia en base de datos
- [ ] Agregar API REST
- [ ] Implementar autenticación y autorización
- [ ] Agregar validaciones de negocio
- [ ] Implementar pruebas unitarias
- [ ] Agregar logging

### Extensiones Posibles
- [ ] Sistema de reportes
- [ ] Integración con sistemas de pago
- [ ] Notificaciones en tiempo real
- [ ] Dashboard de administración
- [ ] Aplicación móvil

## 🤝 Contribución

1. Fork del proyecto
2. Crear rama para nueva funcionalidad (`git checkout -b feature/nueva-funcionalidad`)
3. Commit de cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Crear Pull Request

## 📝 Notas de Desarrollo

### Convenciones de Código
- Usar PascalCase para clases
- Usar camelCase para métodos y variables
- Documentar clases y métodos públicos
- Mantener relaciones bidireccionales consistentes

### Manejo de Errores
- Usar `Optional` para valores que pueden ser nulos
- Implementar validaciones en métodos de negocio
- Logging apropiado para debugging

## 📄 Licencia

Este proyecto está bajo la licencia [especificar licencia].

---

**Desarrollado por**: Los Cortez Team
**Versión**: 1.0.0
**Última actualización**: 2025