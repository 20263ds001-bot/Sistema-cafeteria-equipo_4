public class Modulo2_Inventario {

   static int[] existencias;

    // REQ-04: Carga el stock inicial de los 20 productos (mismo orden que Modulo1_Catalago)
    public static void inicializarExistencias() {
        existencias = new int[] {
            // Bebidas Calientes (índices 0 al 5) - alta rotación en la mañana
            120, 150, 100, 90, 80, 95,
            // Bebidas Frías (índices 6 al 10)
            70, 85, 85, 65, 90,
            // Alimentos y Desayunos (índices 11 al 15)
            60, 45, 55, 50, 65,
            // Repostería y Snacks (índices 16 al 19)
            80, 75, 50, 110
        };
    }

    // REQ-04: Muestra en consola cuántos productos quedan disponibles (Opción 3 del menú principal)
    public static void consultarInventario() {
        if (existencias == null || Modulo1_Catalago.productos == null) {
            System.out.println("Error: El inventario o el catálogo no han sido inicializados.");
            return;
        }

        System.out.println("\n====================================================");
        System.out.println("          INVENTARIO ACTUAL - CAFETERÍA             ");
        System.out.println("====================================================");
        System.out.printf("%-4s %-34s %s%n", "No.", "Producto", "Disponibles");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < existencias.length; i++) {
            System.out.printf("%-4d %-34s %d pzas%n", (i + 1), Modulo1_Catalago.productos[i], existencias[i]);
        }
        System.out.println("====================================================\n");
    }

    // REQ-07: Verifica que la cantidad sea mayor a 0 y alcance el stock disponible
    public static boolean validarStock(int indice, int cantidad) {
        if (indice < 0 || indice >= existencias.length) {
            return false;
        }
        if (cantidad > 0 && existencias[indice] >= cantidad) {
            return true;
        } else {
            return false;
        }
    }

    // REQ-07: Resta las unidades vendidas del arreglo existencias
    public static void actualizarInventario(int indice, int cantidad) {
        if (validarStock(indice, cantidad)) {
            existencias[indice] = existencias[indice] - cantidad;
        }
    }
}
