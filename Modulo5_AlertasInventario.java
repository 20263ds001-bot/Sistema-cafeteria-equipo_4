public class Modulo5_AlertasInventario {

    // REQ-10: Alertas de stock bajo (menos de 80), agotados y valor total del inventario
    public static void generarAlertasInventario() {
        if (Modulo1_Catalago.productos == null ||
            Modulo1_Catalago.precios == null ||
            Modulo2_Inventario.existencias == null) {
            System.out.println("Error: El catálogo o el inventario no han sido inicializados.");
            return;
        }

        String[] productos = Modulo1_Catalago.productos;
        double[] precios = Modulo1_Catalago.precios;
        int[] existencias = Modulo2_Inventario.existencias;

        double valorTotalInventario = 0.0;
        int contadorAgotados = 0;
        int contadorStockBajo = 0;

        System.out.println("\n====================================================");
        System.out.println("        ALERTAS Y VALOR DEL INVENTARIO (REQ-10)     ");
        System.out.println("====================================================");

        System.out.println("\n--- PRODUCTOS AGOTADOS (0 piezas) ---");
        for (int i = 0; i < existencias.length; i++) {
            if (existencias[i] == 0) {
                System.out.println("- " + productos[i] + " (No. " + (i + 1) + ")");
                contadorAgotados++;
            }
        }
        if (contadorAgotados == 0) {
            System.out.println("Ningún producto agotado.");
        }

        System.out.println("\n--- STOCK BAJO (menos de 80 piezas) ---");
        for (int i = 0; i < existencias.length; i++) {
            if (existencias[i] > 0 && existencias[i] < 80) {
                System.out.printf("- %-32s | Quedan: %d pzas%n", productos[i], existencias[i]);
                contadorStockBajo++;
            }
        }
        if (contadorStockBajo == 0) {
            System.out.println("Ningún producto con stock bajo.");
        }

        for (int i = 0; i < existencias.length; i++) {
            valorTotalInventario += precios[i] * existencias[i];
        }

        System.out.println("\n----------------------------------------------------");
        System.out.printf("Valor total del inventario: $%.2f%n", valorTotalInventario);
        System.out.println("====================================================\n");
    }
}
