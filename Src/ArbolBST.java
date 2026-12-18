public class ArbolBST {

    private NodoArbol raiz;

    public ArbolBST() {
        this.raiz = null;
    }

    // 1. Insertar: el producto va a la izquierda si su ID es menor y a la derecha si es mayor
    public void insertar(Producto nuevoProducto) {
        this.raiz = insertarRecursivo(this.raiz, nuevoProducto);
    }

    private NodoArbol insertarRecursivo(NodoArbol actual, Producto nuevoProducto) {
        if (actual == null) {
            return new NodoArbol(nuevoProducto);
        }
        if (nuevoProducto.getId() < actual.dato.getId()) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, nuevoProducto);
        } else if (nuevoProducto.getId() > actual.dato.getId()) {
            actual.derecho = insertarRecursivo(actual.derecho, nuevoProducto);
        } else {
            System.out.println("Aviso: El ID " + nuevoProducto.getId() + " ya existe en el árbol.");
        }
        return actual;
    }

    // 2. Buscar: baja por el árbol comparando IDs hasta encontrar el producto o llegar a null
    public Producto buscar(int idBuscado) {
        NodoArbol resultado = buscarRecursivo(this.raiz, idBuscado);
        return resultado != null ? resultado.dato : null;
    }

    private NodoArbol buscarRecursivo(NodoArbol actual, int idBuscado) {
        if (actual == null || actual.dato.getId() == idBuscado) {
            return actual;
        }
        if (idBuscado < actual.dato.getId()) {
            return buscarRecursivo(actual.izquierdo, idBuscado);
        }
        return buscarRecursivo(actual.derecho, idBuscado);
    }

    // 3. Recorridos en profundidad (DFS): InOrden, PreOrden y PostOrden
    public void recorridoInOrden() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        inOrdenRecursivo(this.raiz);
    }

    private void inOrdenRecursivo(NodoArbol actual) {
        if (actual != null) {
            inOrdenRecursivo(actual.izquierdo);
            System.out.println(actual.dato);
            inOrdenRecursivo(actual.derecho);
        }
    }

    public void recorridoPreOrden() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        preOrdenRecursivo(this.raiz);
    }

    private void preOrdenRecursivo(NodoArbol actual) {
        if (actual != null) {
            System.out.println(actual.dato);
            preOrdenRecursivo(actual.izquierdo);
            preOrdenRecursivo(actual.derecho);
        }
    }

    public void recorridoPostOrden() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        postOrdenRecursivo(this.raiz);
    }

    private void postOrdenRecursivo(NodoArbol actual) {
        if (actual != null) {
            postOrdenRecursivo(actual.izquierdo);
            postOrdenRecursivo(actual.derecho);
            System.out.println(actual.dato);
        }
    }

    // 4. Recorrido por niveles (BFS): usa una cola hecha a mano para ir nivel por nivel
    public void recorridoPorNiveles() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }

        class NodoCola {

            NodoArbol nodoArbol;
            NodoCola siguiente;

            NodoCola(NodoArbol n) {
                this.nodoArbol = n;
            }
        }

        NodoCola frente = new NodoCola(this.raiz);
        NodoCola fin = frente;

        while (frente != null) {
            NodoArbol actual = frente.nodoArbol;
            frente = frente.siguiente;
            if (frente == null) fin = null;

            System.out.println(actual.dato);

            if (actual.izquierdo != null) {
                NodoCola nuevo = new NodoCola(actual.izquierdo);
                if (fin == null) {
                    frente = fin = nuevo;
                } else {
                    fin.siguiente = nuevo;
                    fin = nuevo;
                }
            }
            if (actual.derecho != null) {
                NodoCola nuevo = new NodoCola(actual.derecho);
                if (fin == null) {
                    frente = fin = nuevo;
                } else {
                    fin.siguiente = nuevo;
                    fin = nuevo;
                }
            }
        }
    }

    // 5. Cuenta los nodos, calcula la altura y dibuja el árbol en la consola
    public int contarNodos() {
        return contarNodosRecursivo(this.raiz);
    }

    private int contarNodosRecursivo(NodoArbol actual) {
        if (actual == null) return 0;
        return 1 + contarNodosRecursivo(actual.izquierdo) + contarNodosRecursivo(actual.derecho);
    }

    public int calcularAltura() {
        return calcularAlturaRecursivo(this.raiz);
    }

    private int calcularAlturaRecursivo(NodoArbol actual) {
        if (actual == null) return 0;
        return (
            1 + Math.max(calcularAlturaRecursivo(actual.izquierdo), calcularAlturaRecursivo(actual.derecho))
        );
    }

    public void imprimirArbolVisual() {
        if (raiz == null) {
            System.out.println("Árbol vacío.");
            return;
        }
        imprimirVisualRecursivo(this.raiz, 0);
    }

    private void imprimirVisualRecursivo(NodoArbol actual, int nivel) {
        if (actual == null) return;
        imprimirVisualRecursivo(actual.derecho, nivel + 1);
        for (int i = 0; i < nivel; i++) {
            System.out.print("        ");
        }
        System.out.println("└── [" + actual.dato.getId() + "] " + actual.dato.getNombre());
        imprimirVisualRecursivo(actual.izquierdo, nivel + 1);
    }

    // 6. Eliminar: cubre los casos de 0, 1 y 2 hijos, este último con el sucesor InOrden
    public boolean eliminar(int idEliminar) {
        if (buscar(idEliminar) == null) return false;
        this.raiz = eliminarRecursivo(this.raiz, idEliminar);
        return true;
    }

    private NodoArbol eliminarRecursivo(NodoArbol actual, int idEliminar) {
        if (actual == null) return null;

        if (idEliminar < actual.dato.getId()) {
            actual.izquierdo = eliminarRecursivo(actual.izquierdo, idEliminar);
        } else if (idEliminar > actual.dato.getId()) {
            actual.derecho = eliminarRecursivo(actual.derecho, idEliminar);
        } else {
            // Caso 1: es una hoja, así que solo se quita
            if (actual.izquierdo == null && actual.derecho == null) {
                return null;
            }
            // Caso 2: tiene un solo hijo, y ese hijo ocupa su lugar
            if (actual.izquierdo == null) return actual.derecho;
            if (actual.derecho == null) return actual.izquierdo;

            // Caso 3: tiene dos hijos. Se copia el sucesor InOrden (el menor de la derecha) y luego se borra ese
            NodoArbol sucesor = encontrarMinimo(actual.derecho);
            actual.dato = sucesor.dato;
            actual.derecho = eliminarRecursivo(actual.derecho, sucesor.dato.getId());
        }
        return actual;
    }

    private NodoArbol encontrarMinimo(NodoArbol nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    // 7. Guardar en archivo
    // Guarda los productos en PreOrden (raíz, izquierdo, derecho)
    // Así, al volver a cargarlos en ese orden, el árbol queda con la misma forma
    public void guardarEn(java.io.BufferedWriter bw) throws java.io.IOException {
        guardarPreOrden(this.raiz, bw);
    }

    private void guardarPreOrden(NodoArbol actual, java.io.BufferedWriter bw) throws java.io.IOException {
        if (actual == null) return;
        bw.write(actual.dato.aCsv());
        bw.newLine();
        guardarPreOrden(actual.izquierdo, bw);
        guardarPreOrden(actual.derecho, bw);
    }
}
