import java.util.Locale;

public class Producto {
    private int codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    public Producto(int codigo, String nombre, String categoria, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void setPrecio(double precio) { this.precio = precio; }
    public void setStock(int stock) { this.stock = stock; }

    public String aCsv() {
        return String.format(Locale.US, "%d,%s,%s,%.2f,%d", codigo, nombre, categoria, precio, stock);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "[%d] %-22s %-10s $%6.2f  stock: %d",
                codigo, nombre, categoria, precio, stock);
    }

}