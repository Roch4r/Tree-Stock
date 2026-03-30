// Clase ArbolInventario.java (La logica del arbol binario de busqueda)
public class ArbolInventario {
    private Producto raiz;  // Raiz del arbol

    public ArbolInventario() {
        this.raiz = null;
    }

    // === METODO INSERTAR (recursivo) ===
    // Inserta un producto segun su ID (regla BST)
    public void insertar(int id, String nombre) {
        raiz = insertarRec(raiz, id, nombre);
    }

    private Producto insertarRec(Producto actual, int id, String nombre) {
        // Caso base: llegamos a una hoja → creamos el nuevo nodo
        if (actual == null) {
            return new Producto(id, nombre);
        }

        // Recursion: decidimos si va a la izquierda o derecha
        if (id < actual.id) {
            actual.izquierdo = insertarRec(actual.izquierdo, id, nombre);
        } else if (id > actual.id) {
            actual.derecho = insertarRec(actual.derecho, id, nombre);
        }
        // Si el ID ya existe, no se inserta (evita duplicados)

        return actual;
    }

    // === MÉTODO RECORRIDO INORDEN ===
    // Muestra el inventario ordenado por ID (izquierda - raiz - derecha)
    public void recorridoInorden() {
        recorridoInordenRec(raiz);
        System.out.println(); // salto de linea final
    }

    private void recorridoInordenRec(Producto nodo) {
        if (nodo != null) {
            recorridoInordenRec(nodo.izquierdo);           // subarbol izquierdo
            System.out.println("ID: " + nodo.id + " → " + nodo.nombre);
            recorridoInordenRec(nodo.derecho);             // subarbol derecho
        }
    }

    // === METODO BUSCAR (por ID) ===
    public boolean buscar(int id) {
        return buscarRec(raiz, id) != null;
    }

    private Producto buscarRec(Producto actual, int id) {
        if (actual == null || actual.id == id) {
            return actual;
        }
        if (id < actual.id) {
            return buscarRec(actual.izquierdo, id);
        } else {
            return buscarRec(actual.derecho, id);
        }
    }
}