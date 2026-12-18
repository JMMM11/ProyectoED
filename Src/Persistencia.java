import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

// Carga y guarda el inventario (productos.txt) y las ventas (ventas.csv)
// Los datos van directo al árbol y a la lista, sin pasar por arreglos
// Formato de productos.txt: id,nombre,precio,stock (sin encabezado)
// Formato de ventas.csv: id,codeProduct,cant,precio (con encabezado)
public class Persistencia {

    public static final String ENCABEZADO_VENTAS = "id,codeProduct,cant,precio";

    // Guarda cuántas líneas se cargaron y cuántas se saltaron, para el menú y las pruebas
    public static class ResultadoCarga {

        public boolean archivoExiste;
        public int cargados;
        public int omitidos;

        @Override
        public String toString() {
            if (!archivoExiste) return "archivo no encontrado, se inicia sin datos";
            return (
                cargados +
                (cargados == 1 ? " registro cargado, " : " registros cargados, ") +
                omitidos +
                (omitidos == 1 ? " línea omitida" : " líneas omitidas")
            );
        }
    }

    // ---------- PRODUCTOS ----------

    public static ResultadoCarga cargarProductos(String ruta, ArbolBST arbol) {
        ResultadoCarga r = new ResultadoCarga();
        File archivo = new File(ruta);
        r.archivoExiste = archivo.exists();
        if (!r.archivoExiste) return r;

        try (BufferedReader br = abrirLectura(archivo)) {
            String linea;
            int numero = 0;
            while ((linea = br.readLine()) != null) {
                numero++;
                linea = limpiar(linea, numero);
                if (linea.isEmpty()) continue;

                Producto p = leerProducto(linea);
                if (p == null) {
                    avisar(ruta, numero, "formato inválido: " + linea);
                    r.omitidos++;
                } else if (arbol.buscar(p.getId()) != null) {
                    avisar(ruta, numero, "el ID " + p.getId() + " ya fue cargado");
                    r.omitidos++;
                } else {
                    arbol.insertar(p);
                    r.cargados++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ruta + ": " + e.getMessage());
        }
        return r;
    }

    // Convierte una línea del archivo en producto. Si la línea está mal, devuelve null
    static Producto leerProducto(String linea) {
        String[] p = linea.split(",", -1);
        if (p.length != 4) return null;
        try {
            int id = Integer.parseInt(p[0].trim());
            String nombre = p[1].trim();
            double precio = Double.parseDouble(p[2].trim());
            int stock = Integer.parseInt(p[3].trim());
            if (id <= 0 || nombre.isEmpty() || precio < 0 || stock < 0) return null;
            return new Producto(id, nombre, precio, stock);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean guardarProductos(String ruta, ArbolBST arbol) {
        File destino = new File(ruta);
        File temporal = new File(ruta + ".tmp");
        try {
            prepararCarpeta(destino);
            try (BufferedWriter bw = abrirEscritura(temporal)) {
                arbol.guardarEn(bw);
            }
            reemplazar(temporal, destino);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar " + ruta + ": " + e.getMessage());
            temporal.delete();
            return false;
        }
    }

    // ---------- VENTAS ----------

    public static ResultadoCarga cargarVentas(String ruta, ListaVentas lista) {
        ResultadoCarga r = new ResultadoCarga();
        File archivo = new File(ruta);
        r.archivoExiste = archivo.exists();
        if (!r.archivoExiste) return r;

        try (BufferedReader br = abrirLectura(archivo)) {
            String linea;
            int numero = 0;
            while ((linea = br.readLine()) != null) {
                numero++;
                linea = limpiar(linea, numero);
                if (linea.isEmpty()) continue;
                // El encabezado se detecta por lo que dice, no por ser la primera línea
                if (linea.toLowerCase().startsWith("id,")) continue;

                Venta v = leerVenta(linea);
                if (v == null) {
                    avisar(ruta, numero, "formato inválido: " + linea);
                    r.omitidos++;
                } else if (lista.buscar(v.getId()) != null) {
                    avisar(ruta, numero, "la venta " + v.getId() + " ya fue cargada");
                    r.omitidos++;
                } else {
                    lista.agregar(v);
                    r.cargados++;
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer " + ruta + ": " + e.getMessage());
        }
        return r;
    }

    static Venta leerVenta(String linea) {
        String[] p = linea.split(",", -1);
        if (p.length != 4) return null;
        try {
            int id = Integer.parseInt(p[0].trim());
            int codeProduct = Integer.parseInt(p[1].trim());
            int cant = Integer.parseInt(p[2].trim());
            double precio = Double.parseDouble(p[3].trim());
            if (id <= 0 || codeProduct <= 0 || cant <= 0 || precio < 0) return null;
            return new Venta(id, codeProduct, cant, precio);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean guardarVentas(String ruta, ListaVentas lista) {
        File destino = new File(ruta);
        File temporal = new File(ruta + ".tmp");
        try {
            prepararCarpeta(destino);
            try (BufferedWriter bw = abrirEscritura(temporal)) {
                bw.write(ENCABEZADO_VENTAS);
                bw.newLine();
                lista.guardarEn(bw);
            }
            reemplazar(temporal, destino);
            return true;
        } catch (IOException e) {
            System.out.println("Error al guardar " + ruta + ": " + e.getMessage());
            temporal.delete();
            return false;
        }
    }

    // ---------- APOYO ----------

    // Se usa UTF-8 a propósito, porque con la codificación normal de Windows se dañan las tildes
    private static BufferedReader abrirLectura(File f) throws IOException {
        return new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8));
    }

    private static BufferedWriter abrirEscritura(File f) throws IOException {
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8));
    }

    // Quita los espacios y la marca BOM que el Bloc de notas pone al inicio del archivo
    private static String limpiar(String linea, int numero) {
        if (numero == 1 && linea.startsWith("﻿")) linea = linea.substring(1);
        return linea.trim();
    }

    private static void avisar(String ruta, int numero, String motivo) {
        System.out.println("Aviso: " + ruta + " línea " + numero + " omitida (" + motivo + ")");
    }

    private static void prepararCarpeta(File destino) throws IOException {
        File carpeta = destino.getAbsoluteFile().getParentFile();
        if (carpeta != null && !carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("no se pudo crear la carpeta " + carpeta);
        }
    }

    // Primero se guarda en un .tmp y después ese archivo reemplaza al real
    // Así, si el programa falla a mitad del guardado, el archivo anterior no se pierde
    private static void reemplazar(File temporal, File destino) throws IOException {
        Files.move(temporal.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }
}
