public class PruebaArbol {
    public static void main(String[] args) {
        ArbolProductos arbol = new ArbolProductos();
        arbol.insertar(new Producto(304, "Mantequilla ghee", "Lacteos", 2.75, 16));
        arbol.insertar(new Producto(210, "Harina de teff", "Granos", 4.10, 30));
        arbol.insertar(new Producto(450, "Aceite de sacha inchi", "Aceites", 9.80, 8));
        arbol.insertar(new Producto(120, "Miso rojo", "Conservas", 5.25, 12));
        arbol.insertar(new Producto(260, "Tahini", "Conservas", 3.90, 20));

        System.out.println("Tamano: " + arbol.getTamano());
        System.out.println("Buscar 260: " + arbol.buscar(260));
        System.out.println("Buscar 999: " + arbol.buscar(999));
        boolean repetido = arbol.insertar(new Producto(304, "Otro", "X", 1.0, 1));
        System.out.println("Insertar 304 otra vez: " + repetido);
    }
}
