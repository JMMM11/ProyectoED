public class NodoVenta {

    private Venta dato;
    private NodoVenta siguiente;

    public NodoVenta(Venta dato) {
        this.dato = dato;
    }

    public Venta getDato() {
        return dato;
    }

    public void setDato(Venta v) {
        this.dato = v;
    }

    public NodoVenta getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoVenta s) {
        this.siguiente = s;
    }
}
