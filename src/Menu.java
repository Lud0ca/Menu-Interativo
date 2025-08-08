import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> nombres = new ArrayList<>();
        List<Double> precios = new ArrayList<>();

        int opcion;

        System.out.println("Bienvenido al menú interactivo de productos");

        do {
            // Menu
            System.out.println("1. Ingresar un nuevo producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto por nombre");
            System.out.println("4. Buscar producto por ID");
            System.out.println("5. Actualizar producto");
            System.out.println("6. Eliminar producto");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");

            // Leer opción
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                System.out.println("Entrada inválida. Debe ser un número entre 1 y 7.");
                scanner.next(); // descarta token
                opcion = -1;
            }

            scanner.nextLine(); // limpiar resto de la línea

            switch (opcion) {
                case 1: {
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = scanner.nextLine();

                    System.out.print("Ingrese el precio del producto: ");
                    double precio = 0;
                    if (scanner.hasNextDouble()) {
                        precio = scanner.nextDouble();
                    } else {
                        System.out.println("Precio inválido. Se utilizará 0.");
                    }
                    scanner.nextLine(); // limpiar

                    nombres.add(nombre);
                    precios.add(precio);
                    System.out.println("Producto '" + nombre + "' con precio " + precio + " ingresado correctamente.");
                    System.out.println("------------------------------");
                    break;
                }
                case 2: {
                    System.out.println("Lista de productos:");
                    if (nombres.isEmpty()) {
                        System.out.println("No hay productos.");
                    } else {
                        for (int i = 0; i < nombres.size(); i++) {
                            System.out.println((i + 1) + ". " + nombres.get(i) + " - " + precios.get(i));
                        }
                    }
                    System.out.println("------------------------------");
                    break;
                }
                case 3: {
                    System.out.print("Ingrese nombre a buscar: ");
                    String buscar = scanner.nextLine();
                    boolean found = false;
                    for (int i = 0; i < nombres.size(); i++) {
                        if (nombres.get(i).equalsIgnoreCase(buscar)) {
                            System.out.println("Encontrado: " + nombres.get(i) + " - " + precios.get(i));
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Producto no encontrado.");
                    }
                    System.out.println("------------------------------");
                    break;
                }
                case 4: {
                    System.out.print("Ingrese ID (posición) del producto: ");
                    int id = 0;
                    if (scanner.hasNextInt()) {
                        id = scanner.nextInt();
                    } else {
                        System.out.println("ID inválido.");
                    }
                    scanner.nextLine();
                    if (id >= 1 && id <= nombres.size()) {
                        int idx = id - 1;
                        System.out.println("Producto " + id + ": " + nombres.get(idx) + " - " + precios.get(idx));
                    } else {
                        System.out.println("ID fuera de rango.");
                    }
                    System.out.println("------------------------------");
                    break;
                }
                case 5: {
                    System.out.print("Ingrese ID del producto a actualizar: ");
                    int idUpd = 0;
                    if (scanner.hasNextInt()) {
                        idUpd = scanner.nextInt();
                    } else {
                        System.out.println("ID inválido.");
                    }
                    scanner.nextLine();
                    if (idUpd >= 1 && idUpd <= nombres.size()) {
                        int idx = idUpd - 1;
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = scanner.nextLine();
                        System.out.print("Nuevo precio: ");
                        double nuevoPrecio = precios.get(idx);
                        if (scanner.hasNextDouble()) {
                            nuevoPrecio = scanner.nextDouble();
                        } else {
                            System.out.println("Precio inválido. Se mantendrá el anterior.");
                        }
                        scanner.nextLine();
                        nombres.set(idx, nuevoNombre);
                        precios.set(idx, nuevoPrecio);
                        System.out.println("Producto actualizado.");
                    } else {
                        System.out.println("ID fuera de rango.");
                    }
                    break;
                }
                case 6: {
                    System.out.print("Ingrese ID del producto a eliminar: ");
                    int idDel = 0;
                    if (scanner.hasNextInt()) {
                        idDel = scanner.nextInt();
                    } else {
                        System.out.println("ID inválido.");
                    }
                    scanner.nextLine();
                    if (idDel >= 1 && idDel <= nombres.size()) {
                        int idxDel = idDel - 1;
                        System.out.println("Eliminando: " + nombres.get(idxDel));
                        nombres.remove(idxDel);
                        precios.remove(idxDel);
                    } else {
                        System.out.println("ID fuera de rango.");
                    }
                    break;
                }
                case 7:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }

        } while (opcion != 7);

        scanner.close();
    }
}