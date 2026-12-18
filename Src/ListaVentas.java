public class ListaVentas {

    private NodoVenta cabeza, cola;

    public void agregar(Venta v) {
        NodoVenta nuevo = new NodoVenta(v);
        if (cabeza == null) cabeza = nuevo;
        else cola.setSiguiente(nuevo);
        cola = nuevo;
    }

    public Venta buscar(int id) {
        NodoVenta actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getId() == id) return actual.getDato();
            actual = actual.getSiguiente();
        }
        return null;
    }

    public boolean modificar(int id, Venta nueva) {
        NodoVenta actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getId() == id) {
                actual.setDato(nueva);
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean eliminar(int id) {
        if (cabeza == null) return false;
        if (cabeza.getDato().getId() == id) {
            cabeza = cabeza.getSiguiente();
            if (cabeza == null) cola = null;
            return true;
        }
        NodoVenta anterior = cabeza;
        NodoVenta actual = cabeza.getSiguiente();
        while (actual != null) {
            if (actual.getDato().getId() == id) {
                anterior.setSiguiente(actual.getSiguiente());
                if (actual == cola) cola = anterior;
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void mostrar() {
        NodoVenta actual = cabeza;
        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.getSiguiente();
        }
    }

    public void ordenarPorTotal() {
        boolean cambio = true;
        while (cambio) {
            cambio = false;
            NodoVenta actual = cabeza;
            while (actual != null && actual.getSiguiente() != null) {
                NodoVenta sig = actual.getSiguiente();
                if (actual.getDato().getTotal() > sig.getDato().getTotal()) {
                    Venta temp = actual.getDato();
                    actual.setDato(sig.getDato());
                    sig.setDato(temp);
                    cambio = true;
                }
                actual = sig;
            }
        }
    }

    // Métodos que usan el menú y el guardado de archivos

    public boolean estaVacia() {
        return cabeza == null;
    }

    // Busca el ID más alto de la lista para darle el siguiente número a la venta nueva
    public int mayorId() {
        int mayor = 0;
        NodoVenta actual = cabeza;
        while (actual != null) {
            if (actual.getDato().getId() > mayor) mayor = actual.getDato().getId();
            actual = actual.getSiguiente();
        }
        return mayor;
    }

    // Guarda cada venta en el archivo, en orden de la cabeza a la cola
    public void guardarEn(java.io.BufferedWriter bw) throws java.io.IOException {
        NodoVenta actual = cabeza;
        while (actual != null) {
            bw.write(actual.getDato().aCsv());
            bw.newLine();
            actual = actual.getSiguiente();
        }
    }
}
