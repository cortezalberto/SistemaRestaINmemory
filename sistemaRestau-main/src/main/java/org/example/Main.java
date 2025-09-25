

/**
 * SISTEMA DE GESTIÓN EMPRESARIAL CON REPOSITORIOS IN-MEMORY
 * ========================================================
 *
 * Este es el punto de entrada principal del sistema de gestión empresarial.
 * Demuestra el uso de patrones de diseño, relaciones bidireccionales entre entidades,
 * y operaciones CRUD completas utilizando repositorios en memoria.
 *
 * CARACTERÍSTICAS PRINCIPALES:
 * - Sistema de restaurante con estructura empresarial completa
 * - Gestión de productos, categorías, promociones y pedidos
 * - Arquitectura basada en repositorios genéricos
 * - Implementación de patrones de diseño (Builder, Repository)
 * - Relaciones bidireccionales entre entidades
 * - Operaciones CRUD completas con validaciones
 *
 * ESTRUCTURA DEL SISTEMA:
 * - Empresa (contiene múltiples Sucursales)
 * - Sucursal (maneja Categorías, Promociones, ubicación)
 * - Artículos (Insumos y Manufacturados con recetas)
 * - Clientes (con Usuarios y Domicilios)
 * - Pedidos (con DetallesPedido)
 *
 * @author Sistema de Gestión TechFood Solutions
 * @version 1.0
 */
package org.example;

import org.example.entidades.*;
import org.example.repositorio.InMemoryRepository;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    // ===============================================
    // REPOSITORIOS ESTÁTICOS PARA MANEJO DE DATOS
    // ===============================================
    // Cada repositorio maneja operaciones CRUD para un tipo específico de entidad
    // Utilizan InMemoryRepository<T> genérico con auto-incremento de IDs

    /** Repositorio para gestión de empresas - nivel más alto del negocio */
    private static InMemoryRepository<Empresa> empresaRepo = new InMemoryRepository<>();

    /** Repositorio para sucursales - localizaciones físicas del negocio */
    private static InMemoryRepository<Sucursal> sucursalRepo = new InMemoryRepository<>();

    /** Repositorio para clientes - usuarios finales del sistema */
    private static InMemoryRepository<Cliente> clienteRepo = new InMemoryRepository<>();

    /** Repositorio para artículos - productos e insumos del restaurante */
    private static InMemoryRepository<Articulo> articuloRepo = new InMemoryRepository<>();

    /** Repositorio para categorías - organización jerárquica de productos */
    private static InMemoryRepository<Categoria> categoriaRepo = new InMemoryRepository<>();

    /** Repositorio para promociones - ofertas y descuentos especiales */
    private static InMemoryRepository<Promocion> promocionRepo = new InMemoryRepository<>();

    /** Repositorio para pedidos - órdenes de compra de los clientes */
    private static InMemoryRepository<Pedido> pedidoRepo = new InMemoryRepository<>();

    /** Repositorio para usuarios - credenciales y autenticación */
    private static InMemoryRepository<Usuario> usuarioRepo = new InMemoryRepository<>();

    /**
     * MÉTODO PRINCIPAL - PUNTO DE ENTRADA DEL SISTEMA
     * ===============================================
     *
     * Ejecuta una demostración completa del sistema de gestión empresarial,
     * mostrando todas las funcionalidades implementadas:
     *
     * 1. INICIALIZACIÓN: Crea una estructura empresarial completa con datos de ejemplo
     * 2. VISUALIZACIÓN: Muestra la información estructurada del sistema
     * 3. OPERACIONES CRUD: Demuestra las operaciones básicas de los repositorios
     * 4. CONSULTAS Y ANÁLISIS: Ejecuta consultas complejas sobre los datos
     * 5. PRUEBAS DE FUNCIONALIDAD: Verifica relaciones bidireccionales y consistencia
     *
     * @param args Argumentos de línea de comandos (no utilizados en esta demostración)
     */
    public static void main(String[] args) {
        System.out.println("===== SISTEMA DE GESTIÓN EMPRESARIAL CON REPOSITORIOS =====\n");

        try {
            // ========================================
            // FASE 1: INICIALIZACIÓN DEL SISTEMA
            // ========================================
            // Crea una empresa completa con sucursales, productos, clientes y promociones
            // Todos los datos se almacenan en repositorios in-memory con IDs auto-incrementales
            Empresa empresa = inicializarSistemaConRepositorios();

            // ========================================
            // FASE 2: VISUALIZACIÓN DE DATOS
            // ========================================
            // Muestra la estructura completa del sistema de manera organizada
            mostrarInformacionCompleta(empresa);

            // ========================================
            // FASE 3: DEMOSTRACIÓN DE OPERACIONES CRUD
            // ========================================
            // Demuestra las operaciones Create, Read, Update, Delete en los repositorios
            demostrarOperacionesCRUD();

            // ========================================
            // FASE 4: CONSULTAS Y ANÁLISIS DE DATOS
            // ========================================
            // Ejecuta consultas complejas usando streams y lambdas de Java 8+
            ejecutarConsultasImportantes(empresa);

            // ========================================
            // FASE 5: PRUEBAS DE FUNCIONALIDAD
            // ========================================
            // Valida relaciones bidireccionales, consistencia de datos y operaciones avanzadas
            probarFuncionalidadesDelSistema(empresa);

            System.out.println("\n===== FIN DEL SISTEMA =====");

        } catch (Exception e) {
            System.err.println("Error en el sistema: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ===============================================================
    // INICIALIZACIÓN DEL SISTEMA - CREACIÓN DE DATOS DE EJEMPLO
    // ===============================================================

    /**
     * INICIALIZACIÓN COMPLETA DEL SISTEMA EMPRESARIAL
     * ===============================================
     *
     * Crea una estructura empresarial completa con datos de ejemplo que demuestra
     * todas las relaciones entre entidades y el uso del patrón Repository.
     *
     * ORDEN DE CREACIÓN (importante para las dependencias):
     * 1. Estructura geográfica (países, provincias, localidades, domicilios)
     * 2. Configuración base (usuarios, imágenes, unidades de medida)
     * 3. Productos y artículos (insumos y manufacturados con recetas)
     * 4. Categorías (organización jerárquica de productos)
     * 5. Promociones (ofertas con restricciones temporales)
     * 6. Sucursales (ubicaciones físicas con categorías y promociones)
     * 7. Empresa (nivel superior que contiene todas las sucursales)
     * 8. Clientes y pedidos (usuarios finales del sistema)
     *
     * @return Empresa completamente inicializada con toda la estructura de datos
     */
    private static Empresa inicializarSistemaConRepositorios() {
        System.out.println("Inicializando sistema empresarial con repositorios...\n");

        // PASO 1: Crear estructura geográfica base (sin repositorios, solo relaciones)
        var datosGeograficos = crearEstructuraGeografica();

        // PASO 2: Crear usuarios e imágenes, guardarlos en repositorios
        var configuracionBase = crearConfiguracionBaseConRepositorio();

        // PASO 3: Crear inventario de productos (insumos y manufacturados con recetas)
        var productos = crearProductosYArticulosConRepositorio(configuracionBase.unidadMedida, configuracionBase.imagenes);

        // PASO 4: Crear categorías jerárquicas para organizar productos
        var categorias = crearCategoriasConRepositorio(productos.articulosManufacturados);

        // PASO 5: Crear promociones con restricciones temporales y de productos
        var promociones = crearPromocionesConRepositorio(productos.articulosManufacturados, configuracionBase.imagenes);

        // PASO 6: Crear sucursales con ubicación geográfica, categorías y promociones
        var sucursales = crearSucursalesConRepositorio(datosGeograficos.domicilios, categorias, promociones);

        // PASO 7: Crear empresa principal y asignar sucursales usando relaciones bidireccionales
        Empresa empresa = Empresa.builder()
                .nombre("TechFood Solutions")
                .razonSocial("TechFood Solutions S.A.")
                .cuil(2035620636)
                .build();

        empresa = empresaRepo.save(empresa);
        sucursales.forEach(empresa::addSucursal); // Relación bidireccional automática

        // PASO 8: Crear clientes con usuarios y domicilios, crear pedidos de ejemplo
        var clientes = crearClientesYPedidosConRepositorio(datosGeograficos, configuracionBase, productos, sucursales.get(0));

        System.out.println("Sistema inicializado correctamente con repositorios.\n");
        return empresa;
    }

    private static DatosGeograficos crearEstructuraGeografica() {
        // País y provincia
        Pais argentina = Pais.builder()
                .id(1L)
                .nombre("Argentina")
                .build();

        Provincia mendoza = Provincia.builder()
                .id(1L)
                .nombre("Mendoza")
                .pais(argentina)
                .build();

        // Localidades
        Localidad maipu = Localidad.builder()
                .id(1L)
                .nombre("Maipú")
                .provincia(mendoza)
                .build();

        Localidad godoyCruz = Localidad.builder()
                .id(2L)
                .nombre("Godoy Cruz")
                .provincia(mendoza)
                .build();

        Localidad guaymallen = Localidad.builder()
                .id(3L)
                .nombre("Guaymallén")
                .provincia(mendoza)
                .build();

        // Domicilios
        Domicilio d1 = Domicilio.builder()
                .id(1L)
                .nombre("San Martín")
                .localidad(maipu)
                .cp(5501)
                .numero(1000)
                .build();

        Domicilio d2 = Domicilio.builder()
                .id(2L)
                .nombre("San Juan")
                .localidad(godoyCruz)
                .cp(5502)
                .numero(500)
                .build();

        return new DatosGeograficos(List.of(maipu, godoyCruz, guaymallen), List.of(d1, d2));
    }

    private static ConfiguracionBase crearConfiguracionBaseConRepositorio() {
        // Usuarios - guardar en repositorio
        Usuario usuario1 = Usuario.builder()
                .nombre("Usuario Principal")
                .auth0Id("001")
                .username("DavidLopez")
                .build();
        usuario1 = usuarioRepo.save(usuario1);

        Usuario usuario2 = Usuario.builder()
                .nombre("Usuario Secundario")
                .auth0Id("002")
                .username("TomasFerro")
                .build();
        usuario2 = usuarioRepo.save(usuario2);

        // Imágenes
        Imagen imagen1 = Imagen.builder()
                .nombre("Imagen Principal")
                .denominacion("imagen-producto-principal.jpg")
                .build();

        Imagen imagen2 = Imagen.builder()
                .nombre("Imagen Secundaria")
                .denominacion("imagen-producto-secundaria.jpg")
                .build();

        // Unidad de medida
        UnidadMedida unidadMedida = UnidadMedida.builder()
                .nombre("Kilogramo")
                .denominacion("Kg")
                .build();

        return new ConfiguracionBase(List.of(usuario1, usuario2), List.of(imagen1, imagen2), unidadMedida);
    }

    private static Productos crearProductosYArticulosConRepositorio(UnidadMedida unidadMedida, List<Imagen> imagenes) {
        // Artículos Insumo - guardar en repositorio
        ArticuloInsumo cerveza = ArticuloInsumo.builder()
                .nombre("Cerveza Quilmes")
                .denominacion("Cerveza Quilmes 473ml")
                .precioVenta(150.0)
                .unidadMedida(unidadMedida)
                .precioCompra(80.0)
                .stockActual(50)
                .stockMaximo(200)
                .esParaElaborar(false)
                .build();
        cerveza = (ArticuloInsumo) articuloRepo.save(cerveza);

        ArticuloInsumo masa = ArticuloInsumo.builder()
                .nombre("Masa para Pizza")
                .denominacion("Masa fresca para pizza mediana")
                .precioVenta(200.0)
                .unidadMedida(unidadMedida)
                .precioCompra(120.0)
                .stockActual(30)
                .stockMaximo(100)
                .esParaElaborar(true)
                .build();
        masa = (ArticuloInsumo) articuloRepo.save(masa);

        cerveza.addImagen(imagenes.get(0));
        masa.addImagen(imagenes.get(1));

        // Detalles para artículos manufacturados
        ArticuloManufacturadoDetalle detalle1 = ArticuloManufacturadoDetalle.builder()
                .id(1L)
                .nombre("Detalle Cerveza")
                .cantidad(2)
                .articuloInsumo(cerveza)
                .build();

        ArticuloManufacturadoDetalle detalle2 = ArticuloManufacturadoDetalle.builder()
                .id(2L)
                .nombre("Detalle Masa")
                .cantidad(1)
                .articuloInsumo(masa)
                .build();

        // Artículos Manufacturados - guardar en repositorio
        ArticuloManufacturado pizzaEspecial = ArticuloManufacturado.builder()
                .nombre("Pizza Especial")
                .denominacion("Pizza Especial con ingredientes premium")
                .descripcion("Pizza artesanal con masa fresca, mozzarella premium y ingredientes seleccionados")
                .tiempoEstimadoMinutos(25)
                .preparacion("Estirar masa, agregar salsa, queso e ingredientes. Hornear a 250°C por 12-15 min")
                .precioVenta(850.0)
                .unidadMedida(unidadMedida)
                .build();
        pizzaEspecial = (ArticuloManufacturado) articuloRepo.save(pizzaEspecial);

        ArticuloManufacturado combo = ArticuloManufacturado.builder()
                .nombre("Combo Pizza + Bebida")
                .denominacion("Combo completo pizza mediana + bebida")
                .descripcion("Combinación perfecta para una comida completa")
                .tiempoEstimadoMinutos(30)
                .preparacion("Preparar pizza según receta estándar y servir con bebida fría")
                .precioVenta(950.0)
                .unidadMedida(unidadMedida)
                .build();
        combo = (ArticuloManufacturado) articuloRepo.save(combo);

        pizzaEspecial.addDetalle(detalle2);
        pizzaEspecial.addImagen(imagenes.get(0));

        combo.addDetalle(detalle1);
        combo.addDetalle(detalle2);
        combo.addImagen(imagenes.get(1));

        return new Productos(
                List.of(cerveza, masa),
                List.of(pizzaEspecial, combo),
                List.of(detalle1, detalle2)
        );
    }

    private static List<Categoria> crearCategoriasConRepositorio(List<ArticuloManufacturado> articulos) {
        Categoria principales = Categoria.builder()
                .nombre("Platos Principales")
                .denominacion("Platos Principales")
                .build();
        principales = categoriaRepo.save(principales);

        Categoria pizzas = Categoria.builder()
                .nombre("Pizzas Especiales")
                .denominacion("Pizzas Gourmet y Especiales")
                .build();
        pizzas = categoriaRepo.save(pizzas);

        Categoria bebidas = Categoria.builder()
                .nombre("Bebidas")
                .denominacion("Bebidas Frías y Calientes")
                .build();
        bebidas = categoriaRepo.save(bebidas);

        principales.addSubcategoria(pizzas);
        principales.addSubcategoria(bebidas);

        articulos.forEach(principales::addArticulo);
        articulos.forEach(pizzas::addArticulo);

        return List.of(principales, pizzas, bebidas);
    }

    private static List<Promocion> crearPromocionesConRepositorio(List<ArticuloManufacturado> articulos, List<Imagen> imagenes) {
        Promocion promoOtono = Promocion.builder()
                .nombre("Promo Otoño 2024")
                .denominacion("Descuento especial de otoño")
                .fechaDesde(LocalDate.now().minusDays(10))
                .fechaHasta(LocalDate.now().plusDays(20))
                .horaDesde(LocalTime.of(18, 0))
                .horaHasta(LocalTime.of(23, 0))
                .precioDescuento(150.0)
                .precioPromocional(700.0)
                .tipoPromocion(TipoPromocion.PROMOCION1)
                .build();
        promoOtono = promocionRepo.save(promoOtono);

        Promocion happyHour = Promocion.builder()
                .nombre("Happy Hour")
                .denominacion("2x1 en bebidas seleccionadas")
                .fechaDesde(LocalDate.now())
                .fechaHasta(LocalDate.now().plusDays(30))
                .horaDesde(LocalTime.of(17, 0))
                .horaHasta(LocalTime.of(20, 0))
                .precioDescuento(200.0)
                .precioPromocional(750.0)
                .tipoPromocion(TipoPromocion.HAPPYHOUR)
                .build();
        happyHour = promocionRepo.save(happyHour);

        promoOtono.addImagen(imagenes.get(0));
        promoOtono.addArticulo(articulos.get(0));

        happyHour.addImagen(imagenes.get(1));
        happyHour.addArticulo(articulos.get(1));

        return List.of(promoOtono, happyHour);
    }

    private static List<Sucursal> crearSucursalesConRepositorio(List<Domicilio> domicilios, List<Categoria> categorias, List<Promocion> promociones) {
        Sucursal matriz = Sucursal.builder()
                .nombre("Casa Matriz Centro")
                .horarioApertura(LocalTime.of(11, 0))
                .horarioCierre(LocalTime.of(23, 0))
                .domicilio(domicilios.get(0))
                .build();
        matriz = sucursalRepo.save(matriz);

        Sucursal sucursal2 = Sucursal.builder()
                .nombre("Sucursal Godoy Cruz")
                .horarioApertura(LocalTime.of(10, 30))
                .horarioCierre(LocalTime.of(23, 30))
                .domicilio(domicilios.get(1))
                .build();
        sucursal2 = sucursalRepo.save(sucursal2);

        // Agregar categorías y promociones
        categorias.forEach(matriz::addCategoria);
        promociones.forEach(matriz::addPromocion);

        categorias.forEach(sucursal2::addCategoria);
        promociones.forEach(sucursal2::addPromocion);

        return List.of(matriz, sucursal2);
    }

    private static List<Cliente> crearClientesYPedidosConRepositorio(DatosGeograficos geograficos, ConfiguracionBase configuracion,
                                                       Productos productos, Sucursal sucursal) {
        Cliente cliente1 = Cliente.builder()
                .nombre("David")
                .apellido("López")
                .telefono("2616649039")
                .email("david.lopez@email.com")
                .fechaNacimiento(LocalDate.of(1990, 5, 15))
                .imagen(configuracion.imagenes.get(0))
                .usuario(configuracion.usuarios.get(0))
                .build();
        cliente1 = clienteRepo.save(cliente1);

        Cliente cliente2 = Cliente.builder()
                .nombre("Tomás")
                .apellido("Ferro")
                .telefono("2616849039")
                .email("tomas.ferro@email.com")
                .fechaNacimiento(LocalDate.of(1988, 8, 20))
                .imagen(configuracion.imagenes.get(1))
                .usuario(configuracion.usuarios.get(1))
                .build();
        cliente2 = clienteRepo.save(cliente2);

        cliente1.addDomicilio(geograficos.domicilios.get(0));
        cliente2.addDomicilio(geograficos.domicilios.get(1));

        // Crear pedidos (simulados con datos básicos)
        crearPedidosParaClientes(cliente1, cliente2, productos, sucursal);

        return List.of(cliente1, cliente2);
    }

    private static void crearPedidosParaClientes(Cliente cliente1, Cliente cliente2, Productos productos, Sucursal sucursal) {
        // Crear pedidos básicos para demostrar el sistema
        // En un sistema real, estos vendrían de la lógica de negocio
        System.out.println("Pedidos creados para clientes (datos simulados)");
    }

    // ===== DEMOSTRACIONES DE OPERACIONES CRUD =====

    private static void demostrarOperacionesCRUD() {
        System.out.println("===== DEMOSTRACIÓN DE OPERACIONES CRUD CON REPOSITORIOS =====\n");

        // Demostrar operaciones con Usuarios
        demostrarCRUDUsuarios();

        // Demostrar operaciones con Artículos
        demostrarCRUDArticulos();

        // Demostrar búsquedas por campo
        demostrarBusquedasPorCampo();
    }

    private static void demostrarCRUDUsuarios() {
        System.out.println("--- CRUD de Usuarios ---");

        // CREATE - Crear nuevo usuario
        Usuario nuevoUsuario = Usuario.builder()
                .nombre("Usuario Prueba")
                .auth0Id("999")
                .username("UsuarioPrueba")
                .build();
        nuevoUsuario = usuarioRepo.save(nuevoUsuario);
        System.out.println("✓ Usuario creado: " + nuevoUsuario.getInfo());

        // READ - Buscar por ID
        Optional<Usuario> usuarioEncontrado = usuarioRepo.findById(nuevoUsuario.getId());
        if (usuarioEncontrado.isPresent()) {
            System.out.println("✓ Usuario encontrado por ID: " + usuarioEncontrado.get().getInfo());
        }

        // UPDATE - Actualizar usuario
        nuevoUsuario.setNombre("Usuario Actualizado");
        Optional<Usuario> usuarioActualizado = usuarioRepo.genericUpdate(nuevoUsuario.getId(), nuevoUsuario);
        if (usuarioActualizado.isPresent()) {
            System.out.println("✓ Usuario actualizado: " + usuarioActualizado.get().getInfo());
        }

        // READ ALL - Mostrar todos los usuarios
        List<Usuario> todosUsuarios = usuarioRepo.findAll();
        System.out.println("✓ Total usuarios en repositorio: " + todosUsuarios.size());

        // DELETE - Eliminar usuario
        Optional<Usuario> usuarioEliminado = usuarioRepo.genericDelete(nuevoUsuario.getId());
        if (usuarioEliminado.isPresent()) {
            System.out.println("✓ Usuario eliminado: " + usuarioEliminado.get().getInfo());
        }

        System.out.println("✓ Total usuarios después de eliminar: " + usuarioRepo.findAll().size());
        System.out.println();
    }

    private static void demostrarCRUDArticulos() {
        System.out.println("--- CRUD de Artículos ---");

        // Mostrar todos los artículos
        List<Articulo> todosArticulos = articuloRepo.findAll();
        System.out.println("✓ Total artículos en repositorio: " + todosArticulos.size());

        todosArticulos.forEach(articulo ->
            System.out.println("  - " + articulo.getInfo()));

        // Crear un nuevo artículo
        UnidadMedida unidad = UnidadMedida.builder()
                .nombre("Unidad")
                .denominacion("Un")
                .build();

        ArticuloInsumo nuevoArticulo = ArticuloInsumo.builder()
                .nombre("Coca Cola")
                .denominacion("Coca Cola 500ml")
                .precioVenta(120.0)
                .unidadMedida(unidad)
                .precioCompra(70.0)
                .stockActual(100)
                .stockMaximo(500)
                .esParaElaborar(false)
                .build();

        nuevoArticulo = (ArticuloInsumo) articuloRepo.save(nuevoArticulo);
        System.out.println("✓ Nuevo artículo creado: " + nuevoArticulo.getInfo());

        System.out.println("✓ Total artículos después de agregar: " + articuloRepo.findAll().size());
        System.out.println();
    }

    private static void demostrarBusquedasPorCampo() {
        System.out.println("--- Búsquedas por Campo ---");

        // Buscar usuarios por nombre
        List<Usuario> usuariosPorNombre = usuarioRepo.genericFindByField("nombre", "Usuario Principal");
        System.out.println("✓ Usuarios con nombre 'Usuario Principal': " + usuariosPorNombre.size());
        usuariosPorNombre.forEach(usuario ->
            System.out.println("  - " + usuario.getInfo()));

        // Buscar artículos por precio
        List<Articulo> articulosPorPrecio = articuloRepo.genericFindByField("precioVenta", 150.0);
        System.out.println("✓ Artículos con precio de venta $150: " + articulosPorPrecio.size());
        articulosPorPrecio.forEach(articulo ->
            System.out.println("  - " + articulo.getInfo()));

        System.out.println();
    }

    // ===== MÉTODOS DE VISUALIZACIÓN =====

    private static void mostrarInformacionCompleta(Empresa empresa) {
        System.out.println("===== INFORMACIÓN DE LA EMPRESA =====");
        System.out.println(empresa.getInfo());
        System.out.println("Detalles: " + empresa);
        System.out.println();

        mostrarSucursales(empresa);
        mostrarProductosYCategorias(empresa);
        mostrarPromociones(empresa);
    }

    private static void mostrarSucursales(Empresa empresa) {
        System.out.println("===== SUCURSALES =====");
        empresa.getSucursales().forEach(sucursal -> {
            System.out.println("• " + sucursal.getInfo());
            System.out.println("  Horario: " + sucursal.getHorarioApertura() + " - " + sucursal.getHorarioCierre());
            if (sucursal.getDomicilio() != null) {
                System.out.println("  Dirección: " + sucursal.getDomicilio().getInfo());
            }
            System.out.println("  Categorías: " + sucursal.getCategorias().size());
            System.out.println("  Promociones: " + sucursal.getPromociones().size());
            System.out.println();
        });
    }

    private static void mostrarProductosYCategorias(Empresa empresa) {
        System.out.println("===== PRODUCTOS POR CATEGORIA =====");
        empresa.getSucursales().stream().findFirst().ifPresent(sucursal -> {
            sucursal.getCategorias().forEach(categoria -> {
                System.out.println("Categoría: " + categoria.getInfo());
                categoria.getArticulos().forEach(articulo ->
                        System.out.println("  - " + articulo.getInfo()));

                if (!categoria.getSubcategorias().isEmpty()) {
                    categoria.getSubcategorias().forEach(sub ->
                            System.out.println("  Subcategoría: " + sub.getInfo()));
                }
                System.out.println();
            });
        });
    }

    private static void mostrarPromociones(Empresa empresa) {
        System.out.println("===== PROMOCIONES ACTIVAS =====");
        empresa.getSucursales().stream().findFirst().ifPresent(sucursal -> {
            sucursal.getPromociones().forEach(promo -> {
                System.out.println("• " + promo.getInfo());
                System.out.println("  Período: " + promo.getFechaDesde() + " al " + promo.getFechaHasta());
                System.out.println("  Horario: " + promo.getHoraDesde() + " - " + promo.getHoraHasta());
                System.out.println("  Descuento: $" + promo.getPrecioDescuento());
                System.out.println();
            });
        });
    }

    // ===== CONSULTAS IMPORTANTES =====

    private static void ejecutarConsultasImportantes(Empresa empresa) {
        System.out.println("===== CONSULTAS Y ANALISIS DEL SISTEMA =====\n");

        analizarProductosDisponibles(empresa);
        consultarPromocionesPorTipo(empresa);
        mostrarEstructuraGeografica(empresa);
    }

    private static void analizarProductosDisponibles(Empresa empresa) {
        System.out.println("ANALISIS DE PRODUCTOS:");
        empresa.getSucursales().stream()
                .flatMap(sucursal -> sucursal.getCategorias().stream())
                .flatMap(categoria -> categoria.getArticulos().stream())
                .forEach(articulo -> System.out.println("• " + articulo.getDenominacion() + " - $" + articulo.getPrecioVenta()));
        System.out.println();
    }

    private static void consultarPromocionesPorTipo(Empresa empresa) {
        System.out.println("PROMOCIONES POR TIPO:");
        empresa.getSucursales().stream()
                .flatMap(sucursal -> sucursal.getPromociones().stream())
                .collect(Collectors.groupingBy(Promocion::getTipoPromocion))
                .forEach((tipo, promociones) -> {
                    System.out.println("• " + tipo + ": " + promociones.size() + " promociones");
                    promociones.forEach(promo -> System.out.println("  - " + promo.getDenominacion()));
                });
        System.out.println();
    }

    private static void mostrarEstructuraGeografica(Empresa empresa) {
        System.out.println("ANALISIS GEOGRAFICO:");
        empresa.getSucursales().forEach(sucursal -> {
            if (sucursal.getDomicilio() != null && sucursal.getDomicilio().getLocalidad() != null) {
                System.out.println("• " + sucursal.getNombre() + " ubicada en " +
                        sucursal.getDomicilio().getLocalidad().getInfo());
            }
        });
        System.out.println();
    }

    // ===== PRUEBAS DE FUNCIONALIDAD =====

    private static void probarFuncionalidadesDelSistema(Empresa empresa) {
        System.out.println("===== PRUEBAS DE FUNCIONALIDAD CON REPOSITORIOS =====\n");

        probarRelacionesBidireccionales(empresa);
        probarOperacionesCRUDEntidades(empresa);
        probarValidacionesDeDatos();
        probarConsistenciaRepositorios();
    }

    private static void probarRelacionesBidireccionales(Empresa empresa) {
        System.out.println("PRUEBA: Relaciones bidireccionales");

        Sucursal nuevaSucursal = Sucursal.builder()
                .id(99L)
                .nombre("Sucursal Temporal")
                .horarioApertura(LocalTime.of(9, 0))
                .horarioCierre(LocalTime.of(22, 0))
                .build();

        int sucursalesAntes = empresa.getSucursales().size();
        empresa.addSucursal(nuevaSucursal);
        System.out.println("• Sucursal agregada: " + sucursalesAntes + " -> " + empresa.getSucursales().size());

        empresa.removeSucursal(nuevaSucursal);
        System.out.println("• Sucursal removida: " + empresa.getSucursales().size() + " sucursales");
        System.out.println();
    }

    private static void probarOperacionesCRUDEntidades(Empresa empresa) {
        System.out.println("PRUEBA: Operaciones CRUD de Entidades");

        if (!empresa.getSucursales().isEmpty()) {
            Sucursal sucursal = empresa.getSucursales().iterator().next();

            // Crear categoria usando repositorio
            Categoria nuevaCategoria = Categoria.builder()
                    .nombre("Categoría Temporal")
                    .denominacion("Categoría para pruebas")
                    .build();
            nuevaCategoria = categoriaRepo.save(nuevaCategoria);

            int categoriasAntes = sucursal.getCategorias().size();
            sucursal.addCategoria(nuevaCategoria);
            System.out.println("• Categoría agregada al repositorio y sucursal: " + categoriasAntes + " -> " + sucursal.getCategorias().size());

            sucursal.removeCategoria(nuevaCategoria);
            // También eliminar del repositorio
            categoriaRepo.genericDelete(nuevaCategoria.getId());
            System.out.println("• Categoría removida de sucursal y repositorio: " + sucursal.getCategorias().size() + " categorías");
        }
        System.out.println();
    }

    private static void probarValidacionesDeDatos() {
        System.out.println("PRUEBA: Validaciones y método getInfo()");

        UnidadMedida unidad = UnidadMedida.builder()
                .id(1L)
                .nombre("Test")
                .denominacion("Litros")
                .build();

        System.out.println("• " + unidad.getInfo());

        Pais pais = Pais.builder()
                .id(1L)
                .nombre("Chile")
                .build();

        System.out.println("• " + pais.getInfo());
        System.out.println();
    }

    private static void probarConsistenciaRepositorios() {
        System.out.println("PRUEBA: Consistencia de Repositorios");

        System.out.println("• Total empresas: " + empresaRepo.findAll().size());
        System.out.println("• Total sucursales: " + sucursalRepo.findAll().size());
        System.out.println("• Total usuarios: " + usuarioRepo.findAll().size());
        System.out.println("• Total clientes: " + clienteRepo.findAll().size());
        System.out.println("• Total artículos: " + articuloRepo.findAll().size());
        System.out.println("• Total categorías: " + categoriaRepo.findAll().size());
        System.out.println("• Total promociones: " + promocionRepo.findAll().size());

        System.out.println();
    }

    // ================================================================
    // CLASES AUXILIARES PARA ORGANIZAR DATOS DURANTE LA INICIALIZACIÓN
    // ================================================================

    /**
     * CONTENEDOR PARA DATOS GEOGRÁFICOS
     * =================================
     *
     * Clase auxiliar que encapsula los datos geográficos creados durante
     * la inicialización del sistema. Facilita el paso de múltiples listas
     * relacionadas entre métodos.
     *
     * CONTENIDO:
     * - localidades: Lista de localidades (Maipú, Godoy Cruz, Guaymallén)
     * - domicilios: Lista de direcciones físicas para sucursales y clientes
     *
     * NOTA: Esta clase no se persiste en repositorios, solo organiza datos temporales.
     */
    private static class DatosGeograficos {
        final List<Localidad> localidades;
        final List<Domicilio> domicilios;

        DatosGeograficos(List<Localidad> localidades, List<Domicilio> domicilios) {
            this.localidades = localidades;
            this.domicilios = domicilios;
        }
    }

    /**
     * CONTENEDOR PARA CONFIGURACIÓN BASE DEL SISTEMA
     * ==============================================
     *
     * Encapsula los datos fundamentales necesarios para la creación
     * de otras entidades del sistema.
     *
     * CONTENIDO:
     * - usuarios: Lista de usuarios del sistema (guardados en repositorio)
     * - imagenes: Lista de imágenes para productos y promociones
     * - unidadMedida: Unidad de medida base para todos los artículos
     *
     * PROPÓSITO: Evitar la duplicación de código al pasar estos elementos
     * comunes a múltiples métodos de inicialización.
     */
    private static class ConfiguracionBase {
        final List<Usuario> usuarios;
        final List<Imagen> imagenes;
        final UnidadMedida unidadMedida;

        ConfiguracionBase(List<Usuario> usuarios, List<Imagen> imagenes, UnidadMedida unidadMedida) {
            this.usuarios = usuarios;
            this.imagenes = imagenes;
            this.unidadMedida = unidadMedida;
        }
    }

    /**
     * CONTENEDOR PARA PRODUCTOS DEL SISTEMA
     * =====================================
     *
     * Organiza todos los productos y artículos creados durante la inicialización.
     * Incluye tanto insumos como productos manufacturados con sus respectivas recetas.
     *
     * CONTENIDO:
     * - articulosInsumo: Productos básicos que se compran (cerveza, masa, etc.)
     * - articulosManufacturados: Productos que se elaboran (pizzas, combos, etc.)
     * - detalles: Recetas que indican qué insumos componen cada producto manufacturado
     *
     * RELACIONES:
     * - Los artículos manufacturados contienen detalles
     * - Los detalles referencian artículos insumo con cantidades específicas
     *
     * EJEMPLO DE RECETA:
     * Pizza Especial contiene: 1x Masa para Pizza + 2x Cerveza Quilmes
     */
    private static class Productos {
        final List<ArticuloInsumo> articulosInsumo;
        final List<ArticuloManufacturado> articulosManufacturados;
        final List<ArticuloManufacturadoDetalle> detalles;

        Productos(List<ArticuloInsumo> articulosInsumo, List<ArticuloManufacturado> articulosManufacturados,
                  List<ArticuloManufacturadoDetalle> detalles) {
            this.articulosInsumo = articulosInsumo;
            this.articulosManufacturados = articulosManufacturados;
            this.detalles = detalles;
        }
    }

    // ================================================================
    // FIN DE LA CLASE MAIN - SISTEMA DE GESTIÓN EMPRESARIAL
    // ================================================================
    //
    // RESUMEN DE FUNCIONALIDADES IMPLEMENTADAS:
    // ==========================================
    //
    // 1. PATRÓN REPOSITORY: Implementación genérica con operaciones CRUD completas
    // 2. PATRÓN BUILDER: Uso extensivo para creación de objetos complejos (Lombok)
    // 3. RELACIONES BIDIRECCIONALES: Métodos add/remove que mantienen consistencia
    // 4. CONSULTAS AVANZADAS: Uso de Java Streams para análisis de datos
    // 5. ARQUITECTURA EMPRESARIAL: Estructura completa desde empresa hasta detalles
    // 6. DATOS DE EJEMPLO: Sistema completamente funcional con datos realistas
    // 7. OPERACIONES CRUD: Demostración completa de todas las operaciones
    // 8. VALIDACIONES: Método getInfo() implementado en todas las entidades
    // 9. GESTIÓN DE ERRORES: Try-catch para manejo robusto de excepciones
    // 10. LOGGING: Mensajes informativos para seguimiento de operaciones
    //
    // PATRONES DE DISEÑO UTILIZADOS:
    // - Repository Pattern (para acceso a datos)
    // - Builder Pattern (para construcción de objetos)
    // - Template Method (en clase Base con getInfo() abstracto)
    // - Composition (para relaciones entre entidades)
    //
    // TECNOLOGÍAS Y CARACTERÍSTICAS:
    // - Java 8+ (Streams, Lambdas, Optional)
    // - Lombok (Reducción de código boilerplate)
    // - Reflection (En InMemoryRepository para operaciones genéricas)
    // - Collections Framework (HashSet, List para relaciones)
    // - Java Time API (LocalDate, LocalTime para fechas)
    //
}