// Clase Producto.java (El Nodo del arbol)
// Cada producto es un nodo con su ID, nombre y punteros a hijos
public class Producto {
    int id;           // Clave para ordenar el arbol (BST)
    String nombre;    // Nombre del producto
    Producto izquierdo;  // Puntero al subarbol izquierdo (menores IDs)
    Producto derecho;    // Puntero al subarbol derecho (mayores IDs)

    // Constructor: se crea el nodo con sus datos y punteros en null
    public Producto(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.izquierdo = null;
        this.derecho = null;
    }
}