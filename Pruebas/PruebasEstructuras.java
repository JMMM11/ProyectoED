// Corre las pruebas P-01 a P-24 del plan de Antony con las clases reales del proyecto
// Hay que correrlo desde la carpeta del proyecto, porque P-19 a P-21 leen archivos de Data/
// Compilar: javac -encoding UTF-8 -d out Src/*.java Pruebas/*.java
// Correr:   java -Dstdout.encoding=UTF-8 -cp out PruebasEstructuras
public class PruebasEstructuras {

    static int ok = 0,
        total = 0;

    static void check(String id, String caso, boolean paso, String detalle) {
        total++;
        if (paso) ok++;
        System.out.println(id + " " + (paso ? "OK  " : "FALLA") + " " + caso + " -> " + detalle);
    }

    static ArbolBST arbolBase() {
        ArbolBST a = new ArbolBST();
        a.insertar(new Producto(50, "Laptop Dell", 850.00, 10));
        a.insertar(new Producto(30, "Teclado Mec.", 45.50, 25));
        a.insertar(new Producto(70, "Monitor 24\"", 180.00, 15));
        a.insertar(new Producto(20, "Cable HDMI", 12.00, 50));
        a.insertar(new Producto(40, "Audifonos", 35.00, 30));
        a.insertar(new Producto(60, "Webcam HD", 55.00, 18));
        a.insertar(new Producto(80, "Mouse Gamer", 28.00, 40));
        return a;
    }

    static ListaVentas listaBase() {
        ListaVentas l = new ListaVentas();
        l.agregar(new Venta(1, 50, 2, 850.00));
        l.agregar(new Venta(2, 30, 1, 45.50));
        l.agregar(new Venta(3, 70, 3, 180.00));
        l.agregar(new Venta(4, 20, 4, 12.00));
        l.agregar(new Venta(5, 40, 1, 35.00));
        return l;
    }

    // Saca los totales de la lista en el mismo orden en que los imprime mostrar()
    static String totales(ListaVentas l) {
        String texto = salida(l::mostrar);
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("Total: \\$\\s*([0-9.]+)").matcher(texto);
        String r = "";
        while (m.find()) r += (r.isEmpty() ? "" : " ") + m.group(1);
        return r;
    }

    static String salida(Runnable r) {
        java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
        java.io.PrintStream old = System.out;
        System.setOut(new java.io.PrintStream(bo));
        try {
            r.run();
        } finally {
            System.setOut(old);
        }
        return bo.toString().replace("\r", "").trim().replace("\n", " / ");
    }

    public static void main(String[] args) {
        // ---------- BST ----------
        ArbolBST vacio = new ArbolBST();
        check("P-01", "Buscar en arbol vacio", vacio.buscar(50) == null, "buscar(50) = null");
        boolean r = false;
        try {
            r = vacio.eliminar(50);
        } catch (Exception e) {
            r = true;
        }
        check("P-02", "Eliminar en arbol vacio", !r, "eliminar(50) = false, sin excepcion");

        ArbolBST a = arbolBase();
        r = a.eliminar(20);
        check(
            "P-03",
            "Eliminar hoja (20)",
            r && a.buscar(20) == null && a.contarNodos() == 6,
            "nodos = " + a.contarNodos()
        );

        a = arbolBase();
        a.eliminar(20); // Así el 30 se queda con un solo hijo (el 40)
        r = a.eliminar(30);
        check(
            "P-04",
            "Eliminar nodo con 1 hijo (30)",
            r && a.buscar(40) != null && a.buscar(30) == null,
            "40 ocupa el lugar de 30, nodos = " + a.contarNodos()
        );

        a = arbolBase();
        r = a.eliminar(30);
        final ArbolBST a5 = a;
        String io = salida(a5::recorridoInOrden);
        check(
            "P-05",
            "Eliminar nodo con 2 hijos (30)",
            r && a.buscar(30) == null && a.buscar(40) != null,
            "sucesor InOrden = 40, InOrden: " + io.replaceAll("\\[ID: (\\d+).*?\\]", "$1")
        );

        a = arbolBase();
        r = a.eliminar(50);
        final ArbolBST a6 = a;
        String pre = salida(a6::recorridoPreOrden).replaceAll("\\[ID: (\\d+).*?\\]", "$1");
        check(
            "P-06",
            "Eliminar la raiz (50)",
            r && a.buscar(50) == null && a.contarNodos() == 6,
            "PreOrden: " + pre + " (nueva raiz 60)"
        );

        a = arbolBase();
        check("P-07", "Buscar inexistente (999)", a.buscar(999) == null, "buscar(999) = null");

        final ArbolBST dup = arbolBase();
        String aviso = salida(() -> dup.insertar(new Producto(50, "Repetido", 1.0, 1)));
        a = dup;
        check(
            "P-08",
            "Insertar id duplicado (50)",
            a.contarNodos() == 7 && aviso.contains("ya existe"),
            "nodos = " + a.contarNodos() + ", aviso: " + aviso
        );

        String s1 = salida(vacio::recorridoInOrden);
        String s2 = salida(vacio::recorridoPreOrden);
        String s3 = salida(vacio::recorridoPostOrden);
        check(
            "P-09",
            "Recorridos en arbol vacio",
            s1.contains("vac") && s2.contains("vac") && s3.contains("vac"),
            "imprime '" + s1 + "'"
        );

        ArbolBST deg = new ArbolBST();
        for (int id = 10; id <= 50; id += 10) deg.insertar(new Producto(id, "P" + id, 1.0, 1));
        check(
            "P-10",
            "Arbol degenerado (ids 10..50 ordenados)",
            deg.calcularAltura() == 5 && deg.buscar(50) != null,
            "altura = " + deg.calcularAltura() + " (n = 5), buscar(50) recorre 5 nodos"
        );

        // ---------- Lista ----------
        ListaVentas lv = new ListaVentas();
        check("P-11", "Eliminar en lista vacia", !lv.eliminar(1), "eliminar(1) = false");

        lv = listaBase();
        r = lv.eliminar(1);
        check(
            "P-12",
            "Eliminar cabeza (id 1)",
            r && lv.buscar(1) == null && lv.buscar(2) != null,
            "la cabeza ahora es la venta 2"
        );

        lv = listaBase();
        r = lv.eliminar(5);
        lv.agregar(new Venta(6, 60, 1, 55.00));
        check(
            "P-13",
            "Eliminar cola (id 5) y agregar despues",
            r && lv.buscar(5) == null && lv.buscar(6) != null && lv.buscar(4) != null,
            "cola se actualiza, la venta 6 queda enlazada tras la 4"
        );

        lv = listaBase();
        r = lv.eliminar(3);
        check(
            "P-14",
            "Eliminar nodo intermedio (id 3)",
            r && lv.buscar(3) == null && lv.buscar(2) != null && lv.buscar(4) != null,
            "2 apunta a 4"
        );

        lv = new ListaVentas();
        lv.agregar(new Venta(1, 50, 1, 10.0));
        r = lv.eliminar(1);
        lv.agregar(new Venta(2, 50, 1, 10.0));
        check(
            "P-15",
            "Eliminar el unico nodo",
            r && lv.buscar(1) == null && lv.buscar(2) != null,
            "lista vacia y reutilizable (cabeza y cola en null)"
        );

        lv = listaBase();
        check("P-16", "Buscar venta inexistente (999)", lv.buscar(999) == null, "buscar(999) = null");

        // ---------- Ordenamiento ----------
        ListaVentas vac = new ListaVentas(),
            uno = new ListaVentas();
        uno.agregar(new Venta(1, 50, 1, 10.0));
        boolean sinError = true;
        try {
            vac.ordenarPorTotal();
            uno.ordenarPorTotal();
        } catch (Exception e) {
            sinError = false;
        }
        check("P-17", "Ordenar lista vacia y de 1 elemento", sinError, "sin excepcion");

        ListaVentas asc = new ListaVentas(),
            inv = new ListaVentas();
        double[] tot = { 10, 20, 30, 40, 50 };
        for (int i = 0; i < 5; i++) asc.agregar(new Venta(i + 1, 1, 1, tot[i]));
        for (int i = 0; i < 5; i++) inv.agregar(new Venta(i + 1, 1, 1, tot[4 - i]));
        asc.ordenarPorTotal();
        inv.ordenarPorTotal();
        String esperado = "10.00 20.00 30.00 40.00 50.00";
        check(
            "P-18",
            "Ordenar ya ordenados e invertidos",
            totales(asc).equals(esperado) && totales(inv).equals(esperado),
            "ambos quedan: " + totales(inv)
        );

        // ---------- Archivos ----------
        ArbolBST av = new ArbolBST();
        Persistencia.ResultadoCarga rc = Persistencia.cargarProductos("Data/productos_vacio.txt", av);
        check(
            "P-19",
            "Cargar archivo vacio",
            rc.archivoExiste && rc.cargados == 0 && av.contarNodos() == 0,
            "0 productos, el programa arranca sin datos"
        );

        final ArbolBST am = new ArbolBST();
        final Persistencia.ResultadoCarga[] rm = new Persistencia.ResultadoCarga[1];
        String avisos = salida(
            () -> rm[0] = Persistencia.cargarProductos("Data/productos_mal_formado.txt", am)
        );
        check(
            "P-20",
            "Cargar archivo mal formado",
            rm[0].cargados == 1 && rm[0].omitidos == 3 && am.buscar(50) != null,
            rm[0] + ", " + avisos.split(" / ").length + " avisos, sigue la carga"
        );

        boolean sinCaida = true;
        Persistencia.ResultadoCarga rx = null;
        try {
            rx = Persistencia.cargarProductos("Data/no_existe.txt", new ArbolBST());
        } catch (Exception e) {
            sinCaida = false;
        }
        check(
            "P-21",
            "Archivo inexistente",
            sinCaida && rx != null && !rx.archivoExiste,
            "mensaje: '" + (rx == null ? "?" : rx.toString()) + "'"
        );

        ArbolBST ag = arbolBase();
        ListaVentas lg = listaBase();
        ag.insertar(new Producto(90, "Base refrigerante", 22.00, 12));
        ag.buscar(30).setStock(24);
        lg.agregar(new Venta(lg.mayorId() + 1, 30, 1, 45.50));
        String tmp = System.getProperty("java.io.tmpdir") + "/ed_prueba_";
        boolean g =
            Persistencia.guardarProductos(tmp + "productos.txt", ag) &
            Persistencia.guardarVentas(tmp + "ventas.csv", lg);
        ArbolBST ag2 = new ArbolBST();
        ListaVentas lg2 = new ListaVentas();
        Persistencia.cargarProductos(tmp + "productos.txt", ag2);
        Persistencia.cargarVentas(tmp + "ventas.csv", lg2);
        final ArbolBST x1 = ag,
            x2 = ag2;
        boolean mismaForma = salida(x1::recorridoPreOrden).equals(salida(x2::recorridoPreOrden));
        check(
            "P-22",
            "Guardado al salir",
            g &&
                mismaForma &&
                ag2.contarNodos() == 8 &&
                ag2.buscar(30).getStock() == 24 &&
                totales(lg2).equals(totales(lg)),
            "8 productos y " + lg2.mayorId() + " ventas vuelven igual, mismo PreOrden"
        );
        new java.io.File(tmp + "productos.txt").delete();
        new java.io.File(tmp + "ventas.csv").delete();

        final java.util.Scanner entrada = new java.util.Scanner("abc\n-1\n99\n7\n");
        final int[] opcion = new int[1];
        String rechazos = salida(() -> opcion[0] = Consola.leerEntero(entrada, "Opcion: ", 0, 13, 0));
        check(
            "P-23",
            "Opcion invalida o texto",
            opcion[0] == 7 && rechazos.split("no v").length == 4,
            "rechaza abc, -1 y 99, acepta 7"
        );

        final java.util.Scanner vacia = new java.util.Scanner("\n   \n3\n");
        String r24 = salida(() -> opcion[0] = Consola.leerEntero(vacia, "Opcion: ", 0, 13, 0));
        check(
            "P-24",
            "Entrada vacia",
            opcion[0] == 3 && r24.split("no v").length == 3,
            "vuelve a pedir la opcion, acepta 3"
        );

        ListaVentas rep = listaBase();
        String antes = totales(rep);
        rep.ordenarPorTotal();
        System.out.println("Reporte de 5 ventas  antes  : " + antes);
        System.out.println("Reporte de 5 ventas  despues: " + totales(rep));

        System.out.println();
        System.out.println("Resultado: " + ok + " de " + total + " pruebas pasaron");
    }
}
