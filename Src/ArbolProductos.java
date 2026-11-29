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

    public void inOrden()   { inOrden(raiz);   System.out.println(); }
    public void preOrden()  { preOrden(raiz);  System.out.println(); }
    public void postOrden() { postOrden(raiz); System.out.println(); }

    private void inOrden(NodoProducto n) {
        if (n == null) return;
        inOrden(n.izq);
        System.out.print(n.dato.getCodigo() + " ");
        inOrden(n.der);
    }

    private void preOrden(NodoProducto n) {
        if (n == null) return;
        System.out.print(n.dato.getCodigo() + " ");
        preOrden(n.izq);
        preOrden(n.der);
    }

    private void postOrden(NodoProducto n) {
        if (n == null) return;
        postOrden(n.izq);
        postOrden(n.der);
        System.out.print(n.dato.getCodigo() + " ");
    }

    public int altura() { return altura(raiz); }

    private int altura(NodoProducto n) {
        if (n == null) return 0;
        return 1 + Math.max(altura(n.izq), altura(n.der));
    }

    public boolean eliminar(int codigo) {
        int antes = tamano;
        raiz = eliminarRec(raiz, codigo);
        return tamano < antes;
    }

    private NodoProducto eliminarRec(NodoProducto nodo, int codigo) {
        if (nodo == null) return null;

        if (codigo < nodo.dato.getCodigo()) {
            nodo.izq = eliminarRec(nodo.izq, codigo);
        } else if (codigo > nodo.dato.getCodigo()) {
            nodo.der = eliminarRec(nodo.der, codigo);
        } else {
            if (nodo.izq == null && nodo.der == null) { tamano--; return null; }
            if (nodo.izq == null) { tamano--; return nodo.der; }
            if (nodo.der == null) { tamano--; return nodo.izq; }

            NodoProducto sucesor = nodo.der;
            while (sucesor.izq != null) sucesor = sucesor.izq;
            nodo.dato = sucesor.dato;
            nodo.der = eliminarRec(nodo.der, sucesor.dato.getCodigo());
        }
        return nodo;
    }
}