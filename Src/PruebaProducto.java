public class PruebaProducto {
    public static void main(String[] args) {
        Producto p = new Producto(304, "Mantequilla ghee", "Lacteos", 2.75, 16);
        System.out.println(p);
        System.out.println(p.aCsv());
        p.setStock(p.getStock() - 3);
        System.out.println("Stock despues de vender 3: " + p.getStock());
    }
}