public class PruebaVenta {
    public static void main(String[] args) {
        Venta v = new Venta(1, 304, 3, 2.75);
        System.out.println(v);
        System.out.println(v.aCsv());
    }
}