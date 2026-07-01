package ar.edu.utn.programacion3;
import ar.edu.utn.programacion3.entities.*;
import ar.edu.utn.programacion3.enums.Estado;
import ar.edu.utn.programacion3.repository.*;
import ar.edu.utn.programacion3.enums.Rol;
import ar.edu.utn.programacion3.enums.FormaPago;

import java.util.HashSet;
import java.util.Set;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final CategoriaRepository categoriaRepository =
            new CategoriaRepository();

    private static final ProductoRepository productoRepository =
            new ProductoRepository();

    private static final UsuarioRepository usuarioRepository =
            new UsuarioRepository();

    private static final PedidoRepository pedidoRepository =
            new PedidoRepository();

    private static final DetallePedidoRepository detallePedidoRepository =
            new DetallePedidoRepository();

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println("\nMENU PRINCIPAL");
            System.out.println("1 - Categorias");
            System.out.println("2 - Productos");
            System.out.println("3 - Usuarios");
            System.out.println("4 - Pedidos");
            System.out.println("5 - Reportes");
            System.out.println("0 - Salir");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    menuCategorias();
                    break;

                case 2:
                    menuProductos();
                    break;

                case 3:
                    menuUsuarios();
                    break;

                case 4:
                    menuPedidos();
                    break;

                case 5:
                    menuReportes();
                    break;
            }

        } while (opcion != 0);
    }

    private static void menuCategorias() {

        int opcion;

        do {

            System.out.println("\nMENU CATEGORIAS");
            System.out.println("1 - Alta");
            System.out.println("2 - Baja Logica");
            System.out.println("3 - Modificacion");
            System.out.println("4 - Listado");
            System.out.println("0 - Volver");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    altaCategoria();
                    break;

                case 2:
                    bajaCategoria();
                    break;

                case 3:
                    listarCategorias();
                    modificarCategoria();
                    break;

                case 4:
                    listarCategorias();
                    break;
            }

        } while (opcion != 0);
    }

    private static void altaCategoria() {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        if (nombre.isBlank()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        Categoria categoria = Categoria.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .eliminado(false)
                .build();

        categoria = categoriaRepository.guardar(categoria);

        System.out.println(
                "Categoria creada. ID: "
                        + categoria.getId());

    }

    private static void bajaCategoria() {

        System.out.print("Ingrese ID de la categoria: ");
        Long id = Long.parseLong(scanner.nextLine());
        boolean eliminada = categoriaRepository.eliminarLogico(id);

        if (eliminada) {

            Categoria categoria = categoriaRepository.buscarPorId(id).orElse(null);

            System.out.println("Categoria eliminada.");
        } else {
            System.out.println("No existe una categoria con ese ID.");
        }
    }

    private static void modificarCategoria() {

        System.out.print("Ingrese ID de la categoria: ");

        Long id = Long.parseLong(scanner.nextLine());

        var categoriaOpt =
                categoriaRepository.buscarPorId(id);

        if (categoriaOpt.isEmpty()) {

            System.out.println("Categoria no encontrada.");
            return;
        }

        Categoria categoria = categoriaOpt.get();

        System.out.println("Nombre actual: "
                + categoria.getNombre());

        System.out.println("Descripcion actual: "
                + categoria.getDescripcion());

        System.out.print("Nuevo nombre (ENTER para conservar): ");
        String nombre = scanner.nextLine();

        if (!nombre.isBlank()) {
            categoria.setNombre(nombre);
        }

        System.out.print("Nueva descripcion (ENTER para conservar): ");
        String descripcion = scanner.nextLine();

        if (!descripcion.isBlank()) {
            categoria.setDescripcion(descripcion);
        }

        categoriaRepository.guardar(categoria);

        System.out.println("Categoria modificada.");
    }

    private static void listarCategorias() {

        System.out.println("\nCATEGORIAS ACTIVAS");

        for (Categoria categoria : categoriaRepository.listarActivos()) {

            System.out.println(
                    "ID: " + categoria.getId()
                            + " | Nombre: " + categoria.getNombre()
                            + " | Descripcion: " + categoria.getDescripcion()
            );
        }
    }

    private static void menuProductos() {

        int opcion;

        do {

            System.out.println("\nMENU PRODUCTOS");
            System.out.println("1 - Alta");
            System.out.println("2 - Baja Logica");
            System.out.println("3 - Modificacion");
            System.out.println("4 - Listado");
            System.out.println("0 - Volver");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    altaProducto();
                    break;

                case 2:
                    bajaProducto();
                    break;

                case 3:
                    listarCategorias();
                    modificarProducto();
                    break;

                case 4:
                    listarProductos();
                    break;
            }

        } while (opcion != 0);

    }

    private static void altaProducto() {

        System.out.println("\nCATEGORIAS DISPONIBLES");

        for (Categoria categoria : categoriaRepository.listarActivos()) {

            System.out.println(
                    categoria.getId()
                            + " - "
                            + categoria.getNombre()
            );
        }

        System.out.print("ID Categoria: ");
        Long categoriaId =
                Long.parseLong(scanner.nextLine());

        Categoria categoria =
                categoriaRepository.buscarPorId(categoriaId)
                        .orElse(null);

        if (categoria == null) {

            System.out.println("Categoria inexistente.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Precio: ");
        Double precio =
                Double.parseDouble(scanner.nextLine());

        if (precio <= 0) {

            System.out.println(
                    "El precio debe ser mayor a cero."
            );

            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = scanner.nextLine();

        System.out.print("Stock: ");
        Integer stock =
                Integer.parseInt(scanner.nextLine());

        if (stock < 0) {

            System.out.println(
                    "El stock no puede ser negativo."
            );

            return;
        }

        Producto producto = Producto.builder()
                .nombre(nombre)
                .precio(precio)
                .descripcion(descripcion)
                .stock(stock)
                .disponible(true)
                .eliminado(false)
                .categoria(categoria)
                .build();

        producto = productoRepository.guardar(producto);

        System.out.println(
                "Producto creado. ID: "
                        + producto.getId()
        );
    }

    private static void bajaProducto() {

        System.out.print("ID del producto: ");

        Long id =
                Long.parseLong(scanner.nextLine());

        var productoOpt =
                productoRepository.buscarPorId(id);

        if (productoOpt.isEmpty()) {

            System.out.println(
                    "Producto inexistente."
            );

            return;
        }

        Producto producto = productoOpt.get();

        if (producto.isEliminado()) {

            System.out.println(
                    "El producto ya estaba dado de baja."
            );

            return;
        }

        productoRepository.eliminarLogico(id);

        System.out.println(
                "Producto eliminado: "
                        + producto.getNombre()
        );
    }

    private static void modificarProducto() {

        System.out.print("ID del producto: ");

        Long id =
                Long.parseLong(scanner.nextLine());

        var productoOpt =
                productoRepository.buscarPorId(id);

        if (productoOpt.isEmpty()) {

            System.out.println(
                    "Producto inexistente."
            );

            return;
        }

        Producto producto = productoOpt.get();

        System.out.println(
                "Nombre actual: "
                        + producto.getNombre()
        );

        System.out.println(
                "Precio actual: "
                        + producto.getPrecio()
        );

        System.out.println(
                "Stock actual: "
                        + producto.getStock()
        );

        System.out.print("Nuevo nombre (ENTER para conservar): ");
        String nombre = scanner.nextLine();

        if (!nombre.isBlank()) {
            producto.setNombre(nombre);
        }

        System.out.print("Nuevo precio (ENTER para conservar): ");
        String precioTexto = scanner.nextLine();

        if (!precioTexto.isBlank()) {

            Double precio = Double.parseDouble(precioTexto);

            if (precio <= 0) {
                System.out.println("Precio inválido");
                return;
            }

            producto.setPrecio(precio);
        }

        System.out.print("Nuevo stock (ENTER para conservar): ");
        String stockTexto = scanner.nextLine();

        if (!stockTexto.isBlank()) {

            Integer stock = Integer.parseInt(stockTexto);

            if (stock < 0) {
                System.out.println("Stock inválido");
                return;
            }

            producto.setStock(stock);
        }

        productoRepository.guardar(producto);

        System.out.println(
                "Producto actualizado."
        );
    }

    private static void listarProductos() {

        System.out.println(
                "\nPRODUCTOS ACTIVOS"
        );

        for (Producto producto :
                productoRepository.listarActivos()) {

            System.out.println(
                    "ID: " + producto.getId()
                            + " | Nombre: "
                            + producto.getNombre()
                            + " | Precio: "
                            + producto.getPrecio()
                            + " | Stock: "
                            + producto.getStock()
                            + " | Categoria: "
                            + producto.getCategoria()
                            .getNombre()
            );
        }
    }

    private static void menuReportes() {

        int opcion;

        do {

            System.out.println("\nMENU REPORTES");
            System.out.println("1 - Productos por Categoria");
            System.out.println("0 - Volver");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    productosPorCategoria();
                    break;
            }

        } while (opcion != 0);
    }

    private static void productosPorCategoria() {

        System.out.println(
                "\nCATEGORIAS ACTIVAS"
        );

        for (Categoria categoria :
                categoriaRepository.listarActivos()) {

            System.out.println(
                    categoria.getId()
                            + " - "
                            + categoria.getNombre()
            );
        }

        System.out.print(
                "Ingrese ID de categoria: "
        );

        Long categoriaId =
                Long.parseLong(
                        scanner.nextLine()
                );

        var productos =
                productoRepository
                        .buscarPorCategoria(
                                categoriaId
                        );

        if (productos.isEmpty()) {

            System.out.println(
                    "No existen productos para esa categoria."
            );

            return;
        }

        System.out.println(
                "\nPRODUCTOS"
        );

        for (Producto producto : productos) {

            System.out.println(
                    "ID: " + producto.getId()
                            + " | Nombre: "
                            + producto.getNombre()
                            + " | Precio: "
                            + producto.getPrecio()
                            + " | Stock: "
                            + producto.getStock()
            );
        }
    }

    private static void menuUsuarios() {

        int opcion;

        do {

            System.out.println("\nMENU USUARIOS");
            System.out.println("1 - Alta");
            System.out.println("2 - Baja Logica");
            System.out.println("3 - Modificacion");
            System.out.println("4 - Listado");
            System.out.println("5 - Buscar por Mail");
            System.out.println("0 - Volver");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    altaUsuario();
                    break;

                case 2:
                    bajaUsuario();
                    break;

                case 3:
                    modificarUsuario();
                    break;

                case 4:
                    listarUsuarios();
                    break;

                case 5:
                    buscarUsuarioPorMail();
                    break;

            }

        } while (opcion != 0);
    }

    private static void altaUsuario() {

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        if (nombre.isBlank()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Mail: ");
        String mail = scanner.nextLine();

        if (usuarioRepository.buscarPorMail(mail).isPresent()) {
            System.out.println("Ya existe un usuario con ese mail.");
            return;
        }

        System.out.print("Celular: ");
        String celular = scanner.nextLine();

        System.out.print("Contraseña: ");
        String contraseña = scanner.nextLine();

        System.out.println("Rol:");
        System.out.println("1 - ADMIN");
        System.out.println("2 - USUARIO");

        int opcionRol = Integer.parseInt(scanner.nextLine());

        Rol rol;

        if (opcionRol == 1) {
            rol = Rol.ADMIN;
        } else {
            rol = Rol.USUARIO;
        }

        Usuario usuario = Usuario.builder()
                .nombre(nombre)
                .apellido(apellido)
                .mail(mail)
                .celular(celular)
                .contraseña(contraseña)
                .rol(rol)
                .eliminado(false)
                .build();

        usuario = usuarioRepository.guardar(usuario);

        System.out.println(
                "Usuario creado. ID: "
                        + usuario.getId()
        );
    }

    private static void bajaUsuario() {

        System.out.print("Ingrese ID del usuario: ");

        Long id = Long.parseLong(scanner.nextLine());

        var usuarioOpt = usuarioRepository.buscarPorId(id);

        if (usuarioOpt.isEmpty()) {

            System.out.println("Usuario inexistente.");
            return;
        }

        Usuario usuario = usuarioOpt.get();

        if (usuario.isEliminado()) {

            System.out.println("El usuario ya estaba dado de baja.");
            return;
        }

        usuarioRepository.eliminarLogico(id);

        System.out.println(
                "Usuario eliminado: "
                        + usuario.getNombre()
                        + " "
                        + usuario.getApellido()
        );
    }

    private static void modificarUsuario() {

        System.out.print("Ingrese ID del usuario: ");
        Long id = Long.parseLong(scanner.nextLine());

        var usuarioOpt = usuarioRepository.buscarPorId(id);

        if (usuarioOpt.isEmpty()) {

            System.out.println("Usuario no encontrado.");
            return;
        }

        Usuario usuario = usuarioOpt.get();

        System.out.println("Nombre actual: " + usuario.getNombre());
        System.out.println("Apellido actual: " + usuario.getApellido());
        System.out.println("Mail actual: " + usuario.getMail());
        System.out.println("Celular actual: " + usuario.getCelular());

        System.out.print("Nuevo nombre (ENTER para conservar): ");
        String nombre = scanner.nextLine();

        if (!nombre.isBlank()) {
            usuario.setNombre(nombre);
        }

        System.out.print("Nuevo apellido (ENTER para conservar): ");
        String apellido = scanner.nextLine();

        if (!apellido.isBlank()) {
            usuario.setApellido(apellido);
        }

        System.out.print("Nuevo mail (ENTER para conservar): ");
        String mail = scanner.nextLine();

        if (!mail.isBlank()) {

            var existente = usuarioRepository.buscarPorMail(mail);

            if (existente.isPresent() &&
                    !existente.get().getId().equals(usuario.getId())) {

                System.out.println("Ya existe otro usuario con ese mail.");
                return;
            }

            usuario.setMail(mail);
        }

        System.out.print("Nuevo celular (ENTER para conservar): ");
        String celular = scanner.nextLine();

        if (!celular.isBlank()) {
            usuario.setCelular(celular);
        }

        usuarioRepository.guardar(usuario);

        System.out.println("Usuario modificado correctamente.");
    }

    private static void listarUsuarios() {

        System.out.println("\nUSUARIOS ACTIVOS");

        for (Usuario usuario : usuarioRepository.listarActivos()) {

            System.out.println(
                    "ID: " + usuario.getId()
                            + " | Nombre: " + usuario.getNombre()
                            + " " + usuario.getApellido()
                            + " | Mail: " + usuario.getMail()
                            + " | Celular: " + usuario.getCelular()
                            + " | Rol: " + usuario.getRol()
            );
        }
    }

    private static void buscarUsuarioPorMail() {

        System.out.print("Ingrese el mail: ");

        String mail = scanner.nextLine();

        var usuarioOpt = usuarioRepository.buscarPorMail(mail);

        if (usuarioOpt.isEmpty()) {

            System.out.println("No existe un usuario con ese mail.");
            return;
        }

        Usuario usuario = usuarioOpt.get();

        System.out.println();

        System.out.println("ID: " + usuario.getId());
        System.out.println("Nombre: " + usuario.getNombre());
        System.out.println("Apellido: " + usuario.getApellido());
        System.out.println("Mail: " + usuario.getMail());
        System.out.println("Celular: " + usuario.getCelular());
        System.out.println("Rol: " + usuario.getRol());
    }

    private static void menuPedidos() {

        int opcion;

        do {

            System.out.println("\nMENU PEDIDOS");
            System.out.println("1 - Crear Pedido");
            System.out.println("2 - Cambiar Estado");
            System.out.println("3 - Listar Pedidos");
            System.out.println("4 - Buscar por Usuario");
            System.out.println("5 - Buscar por Estado");
            System.out.println("0 - Volver");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1:
                    crearPedido();
                    break;

                case 2:
                    cambiarEstadoPedido();
                    break;

                case 3:
                    listarPedidos();
                    break;

                case 4:
                    buscarPedidosPorUsuario();
                    break;

                case 5:
                    buscarPedidosPorEstado();
                    break;
            }

        } while (opcion != 0);

    }

    private static void crearPedido() {

        System.out.println("\nUSUARIOS");

        for (Usuario usuario : usuarioRepository.listarActivos()) {

            System.out.println(
                    usuario.getId()
                            + " - "
                            + usuario.getNombre()
                            + " "
                            + usuario.getApellido()
            );
        }

        System.out.print("ID del usuario: ");

        Long usuarioId = Long.parseLong(scanner.nextLine());

        Usuario usuario = usuarioRepository
                .buscarPorId(usuarioId)
                .orElse(null);

        if (usuario == null) {

            System.out.println("Usuario inexistente.");
            return;
        }

        System.out.println("\nForma de pago:");
        System.out.println("1 - EFECTIVO");
        System.out.println("2 - TARJETA");
        System.out.println("3 - TRANSFERENCIA");

        int opcionPago = Integer.parseInt(scanner.nextLine());

        FormaPago formaPago;

        switch (opcionPago) {

            case 1:
                formaPago = FormaPago.EFECTIVO;
                break;

            case 2:
                formaPago = FormaPago.TARJETA;
                break;

            case 3:
                formaPago = FormaPago.TRANSFERENCIA;
                break;

            default:
                System.out.println("Forma de pago inválida.");
                return;
        }

        Pedido pedido = Pedido.builder()
                .usuario(usuario)
                .fecha(LocalDate.now())
                .estado(Estado.PENDIENTE)
                .formaPago(formaPago)
                .build();

        Set<DetallePedido> detalles = new HashSet<>();

        String continuar = "";

        do {

            listarProductos();

            System.out.print("ID del producto: ");
            Long productoId = Long.parseLong(scanner.nextLine());

            Producto producto = productoRepository
                    .buscarPorId(productoId)
                    .orElse(null);

            if (producto == null) {
                System.out.println("Producto inexistente.");
                continue;
            }

            System.out.print("Cantidad: ");
            Integer cantidad = Integer.parseInt(scanner.nextLine());

            // Validación
            if (cantidad <= 0) {
                System.out.println("La cantidad debe ser mayor a cero.");
                continue;
            }

            if (cantidad > producto.getStock()) {
                System.out.println("Stock insuficiente.");
                continue;
            }

            DetallePedido detalle = DetallePedido.builder()
                    .pedido(pedido)
                    .producto(producto)
                    .cantidad(cantidad)
                    .build();

            detalles.add(detalle);


            // Descontar stock
            producto.setStock(producto.getStock() - cantidad);

            if (producto.getStock() == 0) {
                producto.setDisponible(false);
            }

            productoRepository.guardar(producto);

            System.out.print("¿Agregar otro producto? (S/N): ");
            continuar = scanner.nextLine();

            System.out.print("¿Agregar otro producto? (S/N): ");
            continuar = scanner.nextLine();

        } while (continuar.equalsIgnoreCase("S"));

        if (detalles.isEmpty()) {

            System.out.println("Debe agregar al menos un producto al pedido.");
            return;
        }

        pedido.setDetalles(detalles);

        pedido.calcularTotal();

        pedido = pedidoRepository.guardar(pedido);
        for (DetallePedido detalle : detalles) {

            Producto producto = detalle.getProducto();

            producto.setStock(
                    producto.getStock() - detalle.getCantidad()
            );

            if (producto.getStock() == 0) {
                producto.setDisponible(false);
            }

            productoRepository.guardar(producto);
        }
        System.out.println("\nPedido creado correctamente.");
        System.out.println("ID: " + pedido.getId());
        System.out.println("Total: $" + pedido.getTotal());
    }

    private static void cambiarEstadoPedido() {

        System.out.print("Ingrese ID del pedido: ");
        Long id = Long.parseLong(scanner.nextLine());

        var pedidoOpt = pedidoRepository.buscarPorId(id);

        if (pedidoOpt.isEmpty()) {

            System.out.println("Pedido inexistente.");
            return;
        }

        Pedido pedido = pedidoOpt.get();

        System.out.println("Estado actual: " + pedido.getEstado());

        System.out.println("\nSeleccione el nuevo estado:");
        System.out.println("1 - PENDIENTE");
        System.out.println("2 - CONFIRMADO");
        System.out.println("3 - TERMINADO");
        System.out.println("4 - CANCELADO");

        int opcion = Integer.parseInt(scanner.nextLine());

        switch (opcion) {

            case 1:
                pedido.setEstado(Estado.PENDIENTE);
                break;

            case 2:
                pedido.setEstado(Estado.CONFIRMADO);
                break;

            case 3:
                pedido.setEstado(Estado.TERMINADO);
                break;

            case 4:
                pedido.setEstado(Estado.CANCELADO);
                break;

            default:
                System.out.println("Opción inválida.");
                return;
        }

        pedidoRepository.guardar(pedido);

        System.out.println("Estado actualizado correctamente.");
    }

    private static void listarPedidos() {

        System.out.println("\nPEDIDOS");

        for (Pedido pedido : pedidoRepository.listarOrdenadosPorFecha()) {

            System.out.println(
                    "ID: " + pedido.getId()
                            + " | Usuario: "
                            + pedido.getUsuario().getNombre()
                            + " "
                            + pedido.getUsuario().getApellido()
                            + " | Fecha: "
                            + pedido.getFecha()
                            + " | Estado: "
                            + pedido.getEstado()
                            + " | Total: $"
                            + pedido.getTotal()
            );

            System.out.println("Productos:");

            for (DetallePedido detalle :
                    pedido.getDetalles()) {

                System.out.println(
                        "   - "
                                + detalle.getProducto().getNombre()
                                + " x"
                                + detalle.getCantidad()
                                + " = $"
                                + detalle.getSubtotal()
                );
            }

            System.out.println("----------------------------------");
        }
    }

    private static void buscarPedidosPorUsuario() {

        System.out.println("\nUSUARIOS");

        for (Usuario usuario : usuarioRepository.listarActivos()) {

            System.out.println(
                    usuario.getId()
                            + " - "
                            + usuario.getNombre()
                            + " "
                            + usuario.getApellido()
            );
        }

        System.out.print("Ingrese ID del usuario: ");
        Long usuarioId = Long.parseLong(Main.scanner.nextLine());

        var pedidos = pedidoRepository.buscarPorUsuario(usuarioId);

        if (pedidos.isEmpty()) {

            System.out.println("El usuario no posee pedidos.");
            return;
        }

        System.out.println("\nPEDIDOS");

        for (Pedido pedido : pedidos) {

            System.out.println(
                    "ID: " + pedido.getId()
                            + " | Fecha: "
                            + pedido.getFecha()
                            + " | Estado: "
                            + pedido.getEstado()
                            + " | Total: $"
                            + pedido.getTotal()
            );
        }
    }

    private static void buscarPedidosPorEstado() {

        System.out.println("\nSeleccione un estado:");

        System.out.println("1 - PENDIENTE");
        System.out.println("2 - CONFIRMADO");
        System.out.println("3 - TERMINADO");
        System.out.println("4 - CANCELADO");

        int opcion = Integer.parseInt(scanner.nextLine());

        Estado estado;

        switch (opcion) {

            case 1:
                estado = Estado.PENDIENTE;
                break;

            case 2:
                estado = Estado.CONFIRMADO;
                break;

            case 3:
                estado = Estado.TERMINADO;
                break;

            case 4:
                estado = Estado.CANCELADO;
                break;

            default:
                System.out.println("Opción inválida.");
                return;
        }

        var pedidos = pedidoRepository.buscarPorEstado(estado);

        if (pedidos.isEmpty()) {

            System.out.println("No existen pedidos con ese estado.");
            return;
        }

        System.out.println("\nPEDIDOS");

        for (Pedido pedido : pedidos) {

            System.out.println(
                    "ID: " + pedido.getId()
                            + " | Usuario: "
                            + pedido.getUsuario().getNombre()
                            + " "
                            + pedido.getUsuario().getApellido()
                            + " | Fecha: "
                            + pedido.getFecha()
                            + " | Total: $"
                            + pedido.getTotal()
            );
        }
    }
}
