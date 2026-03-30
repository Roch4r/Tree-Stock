import java.util.Scanner;

// Clase Main.java (La interfaz de usuario - Menu)
public class Main {
    public static void main(String[] args) {
        ArbolInventario arbol = new ArbolInventario();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Tree-Stock - Sistema de Inventario ===");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Mostrar Inventario (ordenado)");
            System.out.println("3. Buscar Producto por ID");
            System.out.println("0. Salir");
            System.out.print("Ingrese opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Ingrese Nombre del producto: ");
                    String nombre = sc.nextLine();
                    arbol.insertar(id, nombre);
                    System.out.println("Producto registrado correctamente!");
                    break;

                case 2:
                    System.out.println("\nInventario ordenado por ID:");
                    arbol.recorridoInorden();
                    break;

                case 3:
                    System.out.print("Ingrese ID a buscar: ");
                    int idBusca = sc.nextInt();
                    if (arbol.buscar(idBusca)) {
                        System.out.println("Producto ENCONTRADO");
                    } else {
                        System.out.println("Producto NO encontrado");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción invalida, intenta de nuevo");
            }
        } while (opcion != 0);

        sc.close();
    }
}