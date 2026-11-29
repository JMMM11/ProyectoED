public class ArbolProductos {
    private NodoProducto raiz;
    private int tamano;

    public boolean insertar(Producto p) {
        NodoProducto nuevo = new NodoProducto(p);
        if (raiz == null) {
            raiz = nuevo;
            tamano++;
            return true;
        }
        NodoProducto actual = raiz;
        while (true) {
            if (p.getCodigo() == actual.dato.getCodigo()) return false;
            if (p.getCodigo() < actual.dato.getCodigo()) {
                if (actual.izq == null) { actual.izq = nuevo; tamano++; return true; }
                actual = actual.izq;
            } else {
                if (actual.der == null) { actual.der = nuevo; tamano++; return true; }
                actual = actual.der;
            }
        }
    }

    public Producto buscar(int codigo) {
        NodoProducto actual = raiz;
        while (actual != null) {
            if (codigo == actual.dato.getCodigo()) return actual.dato;
            actual = (codigo < actual.dato.getCodigo()) ? actual.izq : actual.der;
        }
        return null;
    }

    public int getTamano() { return tamano; }
}