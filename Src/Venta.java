public class Venta {

    private int id, codeProduct, cant;
    private double precio;
    private double total;

    public Venta(int id, int codeProduct, int cant, double precio) {
        this.id = id;
        this.codeProduct = codeProduct;
        this.cant = cant;
        this.precio = precio;
        this.total = cant * precio;
    }

    public int getId() {
        return id;
    }

    public int getCodeProduct() {
        return codeProduct;
    }

    public int getCant() {
        return cant;
    }

    public double getPrecio() {
        return precio;
    }

    public double getTotal() {
        return total;
    }

    // Arma la línea para ventas.csv en el mismo orden del encabezado: id,codeProduct,cant,precio
    public String aCsv() {
        return id + "," + codeProduct + "," + cant + "," + String.format(java.util.Locale.US, "%.2f", precio);
    }

    @Override
    public String toString() {
        return String.format(
            "[Venta %d | Producto %d | Cant: %2d | $%7.2f c/u | Total: $%8.2f]",
            id,
            codeProduct,
            cant,
            precio,
            total
        );
    }
}
