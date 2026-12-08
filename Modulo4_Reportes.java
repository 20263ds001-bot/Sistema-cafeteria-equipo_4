public class Modulo4_Reportes {
    static String[] historialProductos = new String[100];
    static int[] historialCantidades = new int[100];
    static double[] historialTotales = new double[100];
    static int totalVentasRealizadas = 0;

    public static void registrarVenta(String producto, int cantidad, double total) {
        if (totalVentasRealizadas < historialProductos.length) {
            historialProductos[totalVentasRealizadas] = producto;
            historialCantidades[totalVentasRealizadas] = cantidad;
            historialTotales[totalVentasRealizadas] = total;
            totalVentasRealizadas++;
        }
    }

    public static void generarCorteCaja() {
        if (totalVentasRealizadas == 0) {
            System.out.println("No hubo ventas registradas.");
            System.out.println("Total en caja: $0.00");
            return;
        }
        int totalProductos = 0;
        double ingresoTotal = 0.0;
        System.out.println("--- CORTE DE CAJA ---");
        for (int i = 0; i < totalVentasRealizadas; i++) {
            System.out.println((i + 1) + ". " + historialProductos[i] + " | Cantidad: " + historialCantidades[i] + " | Total: $" + String.format("%.2f", historialTotales[i]));
            totalProductos += historialCantidades[i];
            ingresoTotal += historialTotales[i];
        }
        System.out.println("Total de productos vendidos: " + totalProductos);
        System.out.println("Ingreso total en caja: $" + String.format("%.2f", ingresoTotal));
    }
}
