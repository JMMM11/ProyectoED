import java.util.Scanner;

// Menú en consola para manejar el inventario y las ventas
// Al empezar carga Data/productos.txt y Data/ventas.csv, y al salir los guarda
public class Main {

    static final String RUTA_PRODUCTOS = "Data/productos.txt";
    static final String RUTA_VENTAS = "Data/ventas.csv";
    static final int MAX_ID = 999999;

    static ArbolBST inventario = new ArbolBST();
    static ListaVentas ventas = new ListaVentas();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Cargando datos...");
        System.out.println("Productos: " + Persistencia.cargarProductos(RUTA_PRODUCTOS, inventario));
        System.out.println("Ventas: " + Persistencia.cargarVentas(RUTA_VENTAS, ventas));

        int opcion;
        do {
            mostrarMenu();
            opcion = Consola.leerEntero(sc, "Opción: ", 0, 13, 0);
            System.out.println();
            switch (opcion) {
                case 1:
                    registrarProducto();
                    break;
                case 2:
                    buscarProducto();
                    break;
                case 3:
                    modificarProducto();
                    break;
                case 4:
                    eliminarProducto();
                    break;
                case 5:
                    inventario.recorridoInOrden();
                    break;
                case 6:
                    verArbol();
                    break;
                case 7:
                    registrarVenta();
                    break;
                case 8:
                    buscarVenta();
                    break;
                case 9:
                    modificarVenta();
                    break;
                case 10:
                    anularVenta();
                    break;
                case 11:
                    mostrarVentas();
                    break;
                case 12:
                    reporteVentas();
                    break;
                case 13:
                    guardar();
                    break;
                case 0:
                    guardar();
                    System.out.println("Hasta luego.");
                    break;
            }
        } while (opcion != 0);
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("========= INVENTARIO Y VENTAS =========");
        System.out.println(" Productos (árbol binario de búsqueda)");
        System.out.println("  1. Registrar producto");
        System.out.println("  2. Buscar producto por ID");
        System.out.println("  3. Modificar precio o stock");
        System.out.println("  4. Eliminar producto");
        System.out.println("  5. Listar productos ordenados por ID");
        System.out.println("  6. Recorridos y forma del árbol");
        System.out.println(" Ventas (lista enlazada)");
        System.out.println("  7. Registrar venta");
        System.out.println("  8. Buscar venta");
        System.out.println("  9. Modificar cantidad de una venta");
        System.out.println(" 10. Anular venta");
        System.out.println(" 11. Mostrar ventas");
        System.out.println(" 12. Reporte de ventas ordenado por total");
        System.out.println(" Archivos");
        System.out.println(" 13. Guardar ahora");
        System.out.println("  0. Guardar y salir");
    }

    // ---------- PRODUCTOS ----------

    static void registrarProducto() {
        int id = Consola.leerEntero(sc, "ID del producto: ", 1, MAX_ID, 1);
        if (inventario.buscar(id) != null) {
            System.out.println("Ya existe un producto con el ID " + id + ".");
            return;
        }
        String nombre = Consola.leerTexto(sc, "Nombre: ");
        double precio = Consola.leerDecimal(sc, "Precio: ", 0, 1000000);
        int stock = Consola.leerEntero(sc, "Stock: ", 0, 1000000, 0);
        inventario.insertar(new Producto(id, nombre, precio, stock));
        System.out.println("Producto registrado.");
    }

    static void buscarProducto() {
        int id = Consola.leerEntero(sc, "ID a buscar: ", 1, MAX_ID, 1);
        Producto p = inventario.buscar(id);
        System.out.println(p != null ? p : "No existe un producto con el ID " + id + ".");
    }

    static void modificarProducto() {
        int id = Consola.leerEntero(sc, "ID del producto: ", 1, MAX_ID, 1);
        Producto p = inventario.buscar(id);
        if (p == null) {
            System.out.println("No existe un producto con el ID " + id + ".");
            return;
        }
        System.out.println(p);
        int que = Consola.leerEntero(sc, "1. Precio  2. Stock  0. Cancelar: ", 0, 2, 0);
        if (que == 1) p.setPrecio(Consola.leerDecimal(sc, "Nuevo precio: ", 0, 1000000));
        if (que == 2) p.setStock(Consola.leerEntero(sc, "Nuevo stock: ", 0, 1000000, p.getStock()));
        if (que != 0) System.out.println("Actualizado: " + p);
    }

    static void eliminarProducto() {
        int id = Consola.leerEntero(sc, "ID a eliminar: ", 1, MAX_ID, 1);
        System.out.println(
            inventario.eliminar(id) ? "Producto eliminado." : "No existe un producto con el ID " + id + "."
        );
    }

    static void verArbol() {
        System.out.println("PreOrden:");
        inventario.recorridoPreOrden();
        System.out.println("PostOrden:");
        inventario.recorridoPostOrden();
        System.out.println("Por niveles:");
        inventario.recorridoPorNiveles();
        System.out.println("Forma del árbol (la raíz a la izquierda):");
        inventario.imprimirArbolVisual();
        System.out.println(
            "Productos: " +
                inventario.contarNodos() +
                " | Altura: " +
                inventario.calcularAltura() +
                " niveles"
        );
    }

    // ---------- VENTAS ----------

    static void registrarVenta() {
        int idProducto = Consola.leerEntero(sc, "ID del producto vendido: ", 1, MAX_ID, 1);
        Producto p = inventario.buscar(idProducto);
        if (p == null) {
            System.out.println("No existe un producto con el ID " + idProducto + ".");
            return;
        }
        if (p.getStock() == 0) {
            System.out.println("Sin stock de " + p.getNombre() + ".");
            return;
        }
        System.out.println(p);
        int cant = Consola.leerEntero(sc, "Cantidad (1 a " + p.getStock() + "): ", 1, p.getStock(), 1);
        int id = ventas.mayorId() + 1;
        Venta v = new Venta(id, idProducto, cant, p.getPrecio());
        ventas.agregar(v);
        p.setStock(p.getStock() - cant);
        System.out.println("Venta registrada: " + v);
    }

    static void buscarVenta() {
        int id = Consola.leerEntero(sc, "Número de venta: ", 1, MAX_ID, 1);
        Venta v = ventas.buscar(id);
        System.out.println(v != null ? v : "No existe la venta " + id + ".");
    }

    static void modificarVenta() {
        int id = Consola.leerEntero(sc, "Número de venta: ", 1, MAX_ID, 1);
        Venta v = ventas.buscar(id);
        if (v == null) {
            System.out.println("No existe la venta " + id + ".");
            return;
        }
        Producto p = inventario.buscar(v.getCodeProduct());
        if (p == null) {
            System.out.println("El producto de esta venta ya no está en el inventario.");
            return;
        }
        System.out.println(v);
        int disponible = p.getStock() + v.getCant();
        int nueva = Consola.leerEntero(
            sc,
            "Nueva cantidad (1 a " + disponible + "): ",
            1,
            disponible,
            v.getCant()
        );
        ventas.modificar(id, new Venta(id, v.getCodeProduct(), nueva, v.getPrecio()));
        p.setStock(disponible - nueva);
        System.out.println("Venta actualizada: " + ventas.buscar(id));
    }

    static void anularVenta() {
        int id = Consola.leerEntero(sc, "Número de venta a anular: ", 1, MAX_ID, 1);
        Venta v = ventas.buscar(id);
        if (v == null || !ventas.eliminar(id)) {
            System.out.println("No existe la venta " + id + ".");
            return;
        }
        Producto p = inventario.buscar(v.getCodeProduct());
        if (p != null) p.setStock(p.getStock() + v.getCant());
        System.out.println("Venta anulada, el stock se devolvió al inventario.");
    }

    static void mostrarVentas() {
        if (ventas.estaVacia()) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        ventas.mostrar();
    }

    static void reporteVentas() {
        if (ventas.estaVacia()) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        ventas.ordenarPorTotal();
        System.out.println("Ventas de menor a mayor total:");
        ventas.mostrar();
    }

    // ---------- ARCHIVOS ----------

    static void guardar() {
        boolean ok =
            Persistencia.guardarProductos(RUTA_PRODUCTOS, inventario) &
            Persistencia.guardarVentas(RUTA_VENTAS, ventas);
        System.out.println(
            ok ? "Datos guardados en la carpeta Data." : "No se pudieron guardar todos los datos."
        );
    }
}
