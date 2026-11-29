import java.util.Locale;

public class Venta {
    private int id;
    private int codigoProducto;
    private int cantidad;
    private double precioUnitario;
    private double total;

    public Venta(int id, int codigoProducto, int cantidad, double precioUnitario) {
        this.id = id;
        this.codigoProducto = codigoProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = cantidad * precioUnitario;
    }

    public int getId() { return id; }
    public int getCodigoProducto() { return codigoProducto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }
    public double getTotal() { return total; }
    
    public String aCsv() {
        return String.format(Locale.US, "%d,%d,%d,%.2f", id, codigoProducto, cantidad, precioUnitario);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Venta #%d | producto %d | %d x $%.2f = $%.2f",
                id, codigoProducto, cantidad, precioUnitario, total);
    }
}