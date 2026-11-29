public class PruebaArbol2 {
    public static void main(String[] args) {
        ArbolProductos a = new ArbolProductos();
        a.insertar(new Producto(304, "Mantequilla ghee", "Lacteos", 2.75, 16));
        a.insertar(new Producto(210, "Harina de teff", "Granos", 4.10, 30));
        a.insertar(new Producto(450, "Aceite de sacha inchi", "Aceites", 9.80, 8));
        a.insertar(new Producto(120, "Miso rojo", "Conservas", 5.25, 12));
        a.insertar(new Producto(260, "Tahini", "Conservas", 3.90, 20));
        a.insertar(new Producto(180, "Kombu seco", "Conservas", 6.40, 9));
        a.insertar(new Producto(240, "Quinoa roja", "Granos", 3.30, 25));
        a.insertar(new Producto(500, "Vinagre de arroz", "Aceites", 2.60, 14));

        System.out.print("InOrden:   "); a.inOrden();
        System.out.print("PreOrden:  "); a.preOrden();
        System.out.print("PostOrden: "); a.postOrden();
        System.out.println("Altura: " + a.altura() + "  Tamano: " + a.getTamano());

        a.eliminar(180);
        System.out.print("Sin 180 (hoja):      "); a.inOrden();
        a.eliminar(450);
        System.out.print("Sin 450 (1 hijo):    "); a.inOrden();
        a.eliminar(210);
        System.out.print("Sin 210 (2 hijos):   "); a.inOrden();
        System.out.print("PreOrden final:      "); a.preOrden();
        System.out.println("Eliminar 999: " + a.eliminar(999));
        System.out.println("Tamano final: " + a.getTamano());
    }
}