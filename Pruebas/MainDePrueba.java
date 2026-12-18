public class MainDePrueba {

    public static void main(String[] args) {
        ArbolBST inventario = new ArbolBST();

        // 1. Insertar los 7 productos exactos del ejemplo de tu diapositiva
        System.out.println("=== 1. INSERTANDO 7 PRODUCTOS ===");
        inventario.insertar(new Producto(50, "Laptop Dell", 850.00, 10));
        inventario.insertar(new Producto(30, "Teclado Mec.", 45.50, 25));
        inventario.insertar(new Producto(70, "Monitor 24\"", 180.00, 15));
        inventario.insertar(new Producto(20, "Cable HDMI", 12.00, 50));
        inventario.insertar(new Producto(40, "Audifonos", 35.00, 30));
        inventario.insertar(new Producto(60, "Webcam HD", 55.00, 18));
        inventario.insertar(new Producto(80, "Mouse Gamer", 28.00, 40));

        // 2. Visualización y métricas
        System.out.println("\n=== 2. ESTRUCTURA VISUAL DEL ÁRBOL ===");
        inventario.imprimirArbolVisual();
        System.out.println("\nTotal de productos (nodos): " + inventario.contarNodos());
        System.out.println("Altura del árbol: " + inventario.calcularAltura());

        // 3. Los 4 Recorridos
        System.out.println("\n=== 3. RECORRIDO IN-ORDEN (Ordenado por ID) ===");
        inventario.recorridoInOrden();

        System.out.println("\n=== 4. RECORRIDO PRE-ORDEN ===");
        inventario.recorridoPreOrden();

        System.out.println("\n=== 5. RECORRIDO POST-ORDEN ===");
        inventario.recorridoPostOrden();

        System.out.println("\n=== 6. RECORRIDO POR NIVELES (BFS) ===");
        inventario.recorridoPorNiveles();

        // 4. Pruebas de Búsqueda
        System.out.println("\n=== 7. PRUEBA DE BÚSQUEDA ===");
        Producto encontrado = inventario.buscar(60);
        System.out.println("Buscando ID 60: " + (encontrado != null ? encontrado : "No encontrado"));
        System.out.println(
            "Buscando ID 99: " + (inventario.buscar(99) != null ? "Encontrado" : "No encontrado")
        );

        // 5. Prueba de Eliminación (Caso estrella: 2 hijos - Raíz 50)
        System.out.println("\n=== 8. ELIMINANDO ID 50 (CASO DE 2 HIJOS) ===");
        inventario.eliminar(50);
        inventario.imprimirArbolVisual();
        System.out.println("\nInOrden después de eliminar el 50 (El 60 subió como nueva raíz):");
        inventario.recorridoInOrden();
    }
}
