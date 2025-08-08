import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Menus {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        List<Double> precios = new ArrayList<>();

        int opcion = -1;

        JOptionPane.showMessageDialog(null, "Bienvenido al menú interactivo de productos");

        do {
            String menu = "1. Ingresar un nuevo producto\n"
                    + "2. Listar productos\n"
                    + "3. Buscar producto por nombre\n"
                    + "4. Buscar producto por ID\n"
                    + "5. Actualizar producto\n"
                    + "6. Eliminar producto\n"
                    + "7. Salir\n"
                    + "Seleccione una opción:";
            String input = JOptionPane.showInputDialog(null, menu, "Menu", JOptionPane.QUESTION_MESSAGE);

            if (input == null) {
                // Cancelado: salir por seguridad
                opcion = 7;
            } else {
                try {
                    opcion = Integer.parseInt(input.trim());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Entrada inválida. Debe ser un número entre 1 y 7.", "Error", JOptionPane.ERROR_MESSAGE);
                    opcion = -1;
                }
            }

            switch (opcion) {
                case 1: {
                    String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del producto:");
                    if (nombre == null) { break; }

                    String precioStr = JOptionPane.showInputDialog(null, "Ingrese el precio del producto:");
                    double precio = 0;
                    if (precioStr != null) {
                        try {
                            precio = Double.parseDouble(precioStr);
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "Precio inválido. Se usará 0.", "Aviso", JOptionPane.WARNING_MESSAGE);
                        }
                    } else {
                        precio = 0;
                    }

                    nombres.add(nombre);
                    precios.add(precio);
                    JOptionPane.showMessageDialog(null, "Producto '" + nombre + "' con precio " + precio + " ingresado correctamente.");
                    break;
                }
                case 2: {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Lista de productos:\n");
                    if (nombres.isEmpty()) {
                        sb.append("No hay productos.");
                    } else {
                        for (int i = 0; i < nombres.size(); i++) {
                            sb.append((i + 1)).append(". ").append(nombres.get(i))
                                    .append(" - ").append(precios.get(i)).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, sb.toString(), "Productos", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
                case 3: {
                    String buscar = JOptionPane.showInputDialog(null, "Ingrese nombre a buscar:");
                    if (buscar != null) {
                        StringBuilder sb = new StringBuilder("Resultados:\n");
                        boolean found = false;
                        for (int i = 0; i < nombres.size(); i++) {
                            if (nombres.get(i).equalsIgnoreCase(buscar)) {
                                sb.append("Encontrado: ").append(nombres.get(i))
                                        .append(" - ").append(precios.get(i)).append("\n");
                                found = true;
                            }
                        }
                        if (!found) sb.append("Producto no encontrado.");
                        JOptionPane.showMessageDialog(null, sb.toString(), "Buscar", JOptionPane.INFORMATION_MESSAGE);
                    }
                    break;
                }
                case 4: {
                    String idStr = JOptionPane.showInputDialog(null, "Ingrese ID (posición) del producto:");
                    if (idStr != null) {
                        try {
                            int id = Integer.parseInt(idStr);
                            if (id >= 1 && id <= nombres.size()) {
                                int idx = id - 1;
                                String msg = "Producto " + id + ": " + nombres.get(idx) + " - " + precios.get(idx);
                                JOptionPane.showMessageDialog(null, msg, "Producto", JOptionPane.INFORMATION_MESSAGE);
                            } else {
                                JOptionPane.showMessageDialog(null, "ID fuera de rango.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;
                }
                case 5: {
                    String idUpdStr = JOptionPane.showInputDialog(null, "Ingrese ID del producto a actualizar:");
                    if (idUpdStr != null) {
                        try {
                            int idUpd = Integer.parseInt(idUpdStr);
                            if (idUpd >= 1 && idUpd <= nombres.size()) {
                                int idx = idUpd - 1;
                                String nuevoNombre = JOptionPane.showInputDialog(null, "Nuevo nombre:", nombres.get(idx));
                                if (nuevoNombre == null) nuevoNombre = nombres.get(idx);

                                String nuevoPrecioStr = JOptionPane.showInputDialog(null, "Nuevo precio:", precios.get(idx).toString());
                                double nuevoPrecio = precios.get(idx);
                                if (nuevoPrecioStr != null) {
                                    try {
                                        nuevoPrecio = Double.parseDouble(nuevoPrecioStr);
                                    } catch (NumberFormatException e) {
                                        JOptionPane.showMessageDialog(null, "Precio inválido. Mantendremos el anterior.", "Aviso", JOptionPane.WARNING_MESSAGE);
                                    }
                                }

                                nombres.set(idx, nuevoNombre);
                                precios.set(idx, nuevoPrecio);
                                JOptionPane.showMessageDialog(null, "Producto actualizado.");
                            } else {
                                JOptionPane.showMessageDialog(null, "ID fuera de rango.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;
                }
                case 6: {
                    String idDelStr = JOptionPane.showInputDialog(null, "Ingrese ID del producto a eliminar:");
                    if (idDelStr != null) {
                        try {
                            int idDel = Integer.parseInt(idDelStr);
                            if (idDel >= 1 && idDel <= nombres.size()) {
                                int idxDel = idDel - 1;
                                JOptionPane.showMessageDialog(null, "Eliminando: " + nombres.get(idxDel));
                                nombres.remove(idxDel);
                                precios.remove(idxDel);
                            } else {
                                JOptionPane.showMessageDialog(null, "ID fuera de rango.", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException e) {
                            JOptionPane.showMessageDialog(null, "ID inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    break;
                }
                case 7:
                    JOptionPane.showMessageDialog(null, "Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.", "Aviso", JOptionPane.WARNING_MESSAGE);
            }

        } while (opcion != 7);

    }
}