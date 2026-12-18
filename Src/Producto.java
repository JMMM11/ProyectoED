public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Arma la línea para productos.txt en el orden id,nombre,precio,stock
    public String aCsv() {
        return id + "," + nombre + "," + String.format(java.util.Locale.US, "%.2f", precio) + "," + stock;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d | %-15s | $%6.2f | Stock: %2d]", id, nombre, precio, stock);
    }
}
