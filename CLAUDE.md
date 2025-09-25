# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Development Commands

This is a Java project using Gradle as the build system. The actual source code is located in the nested `sistemaRestau-main/` directory.

### Navigation
- **Working Directory**: Always navigate to `sistemaRestau-main/` before running commands
- **Source Location**: `sistemaRestau-main/src/main/java/org/example/`

### Essential Commands
- **Build the project**: `cd sistemaRestau-main && ./gradlew build` (Windows: `gradlew.bat build`)
- **Run the application**: `cd sistemaRestau-main && ./gradlew run` (Windows: `gradlew.bat run`)
- **Clean build artifacts**: `cd sistemaRestau-main && ./gradlew clean`
- **Compile only**: `cd sistemaRestau-main && ./gradlew compileJava`

### Dependencies
- **Lombok 1.18.32**: Used extensively for boilerplate reduction
- Annotation processing is configured for Lombok

The main application entry point is `Main.java` in the `org.example` package.

## Project Architecture

This is a restaurant management system built with Java and following an object-oriented design pattern with the following key architectural components:

### Entity Layer (`src/main/java/org/example/entidades/`)
- **Base Entity Pattern**: All entities extend from `Base.java` which provides common fields (`id`, `nombre`, `eliminado`) and the abstract `getInfo()` method
- **Lombok Integration**: Heavy use of Lombok annotations (`@SuperBuilder`, `@Getter`, `@Setter`, etc.) for boilerplate code reduction
- **Bidirectional Relationships**: Entities maintain bidirectional relationships with proper `add` and `remove` methods

### Core Domain Entities
- **Company Structure**: `Empresa` -> `Sucursal` (Company -> Branch)
- **Product Catalog**: `Articulo` (abstract) -> `ArticuloInsumo` / `ArticuloManufacturado`
- **Order Management**: `Pedido` -> `DetallePedido` -> `Articulo`
- **Geographic Hierarchy**: `Pais` -> `Provincia` -> `Localidad` -> `Domicilio`
- **User Management**: `Usuario` -> `Cliente`
- **Categorization**: `Categoria` with support for subcategories
- **Promotions**: `Promocion` with time-based and type-based filtering

### Repository Pattern (`src/main/java/org/example/repositorio/`)
- **InMemoryRepository**: Generic repository implementation providing CRUD operations
- **Reflection-Based**: Uses Java reflection for dynamic field access and method invocation
- **Atomic ID Generation**: Auto-incrementing IDs using `AtomicLong`
- **Key Methods**: `save()`, `findById()`, `findAll()`, `genericUpdate()`, `genericDelete()`, `genericFindByField()`
- **Repository Instances**: Static repositories in Main.java for each entity type (Empresa, Sucursal, Cliente, etc.)

### Key Design Patterns Used
1. **Builder Pattern**: Via Lombok's `@SuperBuilder` for complex object construction
2. **Repository Pattern**: For data access abstraction
3. **Template Method**: In the `Base` class with abstract `getInfo()` method
4. **Composition**: Extensive use of entity relationships

### Entity Relationships Overview
- **Empresa** contains multiple **Sucursal**
- **Sucursal** contains **Categoria** and **Promocion**
- **Categoria** contains **Articulo** and can have subcategories
- **ArticuloManufacturado** contains **ArticuloManufacturadoDetalle** (recipe ingredients)
- **Pedido** contains **DetallePedido** and references **Sucursal** and **Domicilio**
- **Cliente** has **Usuario** and multiple **Domicilio**

### Data Initialization
The `Main.java` class contains a comprehensive system initialization that creates:
- Geographic structure (countries, provinces, localities, addresses)
- Company and branch structure
- Product catalog with ingredients and manufactured items
- Categories with hierarchical organization
- Promotional campaigns with time restrictions
- Sample customers and users

The system demonstrates a complete restaurant management domain model suitable for handling orders, inventory, customer management, and multi-location operations.

## Critical Implementation Details

### Lombok Usage Patterns
All entities follow consistent Lombok patterns:
```java
@SuperBuilder              // For hierarchical builder pattern
@Getter @Setter           // Automatic getters/setters
@NoArgsConstructor        // Default constructor
@AllArgsConstructor       // Full constructor
@ToString(callSuper = true, exclude = {"collections"})  // String representation excluding circular references
```

### Base Class Implementation
- **Abstract Method**: All entities must implement `getInfo()` method
- **Common Fields**: `id` (Long), `nombre` (String), `eliminado` (boolean, defaults to false)
- **Soft Delete**: Uses `eliminado` flag instead of physical deletion

### Collection Management
- **HashSet Default**: Most entity collections use `@Builder.Default private Set<T> = new HashSet<>()`
- **Bidirectional Methods**: All entities with collections provide `add()` and `remove()` helper methods
- **ToString Exclusion**: Collections are excluded from `@ToString` to prevent circular references

### Repository Implementation Notes
- **ID Assignment**: Repository automatically assigns incrementing IDs via reflection
- **Method Convention**: Uses JavaBeans naming convention (getFieldName/setFieldName)
- **Generic Operations**: Single repository class handles all entity types through generics
- **Console Logging**: Prints entity class and assigned ID during save operations

### Entity State Management
- **Immutable After Creation**: Use builders for object creation
- **Repository Updates**: Use `genericUpdate()` for modifications
- **Relationship Consistency**: Always use bidirectional add/remove methods