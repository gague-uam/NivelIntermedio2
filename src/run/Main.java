package run;

import model.Comida;
import model.Electronico;
import model.Inventario;
import model.Ropa;
import interfaces.Producto;

import java.util.Scanner;

public class Main {
    private static void agregarProducto(Inventario inventario, Scanner sc) {
        System.out.println("Tipo de producto:");
        System.out.println("1. Ropa");
        System.out.println("2. Electronico");
        System.out.println("3. Comida");
        String tipo = sc.nextLine();

        System.out.println("Nombre del producto:");
        String nombre = sc.nextLine();
        System.out.println("Precio del producto:");
        double precio;
        try {
            precio = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Operación cancelada.");
            return;
        }

        Producto producto = null;
        if (tipo.equals("1")) {
            producto = new Ropa(nombre, precio);
        } else if (tipo.equals("2")) {
            producto = new Electronico(nombre, precio);
        } else if (tipo.equals("3")) {
            producto = new Comida(nombre, precio);
        } else {
            System.out.println("Tipo no válido.");
            return;
        }
        inventario.agregar(producto);
        System.out.println("Producto agregado correctamente: " + producto.getNombre());
    }

    private static void mostrarProductos(Inventario inventario) {
        if (inventario.getProductos().isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }
        System.out.println("Listado de productos:");
        int i = 1;
        for (Producto p : inventario.getProductos()) {
            System.out.println(i + ". " + p.getNombre() + " - $" + p.getPrecio());
            i++;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();
        while (true) {
            System.out.println("Ingresa una Opcion");
            System.out.println("1. Agregar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Salir");
            String opcion = sc.nextLine();

            if (opcion.equals("1")) {
                agregarProducto(inventario, sc);
            } else if (opcion.equals("2")) {
                mostrarProductos(inventario);
            } else if (opcion.equals("3")) {
                System.out.println("Saliendo del programa...");
                break;
            } else {
                System.out.println("Opción no válida, por favor intenta de nuevo.");
            }
        }
        sc.close();
    }
}
