

import java.util.Scanner;

public class Sistema_cafeteria_final {

    static Scanner sc = new Scanner(System.in);

    // =========================================================
    // ARREGLOS COMPARTIDOS EN MEMORIA
    // =========================================================
    // Módulo 1: Catálogo
    static String[] productos;
    static double[] precios;

    // Módulo 2: Inventario
    static int[] existencias;

    // Módulo 4: Historial de ventas
    static String[] historialProductos = new String[100];
    static int[] historialCantidades = new int[100];
    static double[] historialTotales = new double[100];
    static int totalVentasRealizadas = 0;

    // =========================================================
    // LÍDER: MENÚ PRINCIPAL Y ORQUESTACIÓN (REQ-08, REQ-09)
    // =========================================================
    public static void main(String[] args) {
        // 1. Carga el catálogo inicial de 20 productos (REQ-01)
        inicializarCatalogo();

        // 2. Carga el inventario inicial de los 20 productos (REQ-04)
        inicializarExistencias();

        int opcion = 0;
        do {
            System.out.println("\n==========================================");
            System.out.println("     SISTEMA DE CAFETERÍA - EQUIPO 4      ");
            System.out.println("==========================================");
            System.out.println("1. Consultar menú y precios");
            System.out.println("2. Realizar una venta");
            System.out.println("3. Consultar inventario disponible");
            System.out.println("4. Alertas y valor del inventario");
            System.out.println("5. Corte de caja y salir");
            System.out.println("==========================================");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    mostrarMenu();
                    break;

                case 2:
                    realizarVenta(sc);
                    break;

                case 3:
                    consultarInventario();
                    break;

                case 4:
                    generarAlertasInventario();
                    break;

                case 5:
                    generarCorteCaja();
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta del 1 al 5.");
                    break;
            }

        } while (opcion != 5);

        sc.close();
    }

    // =========================================================
    // MÓDULO 1 (INTEGRANTE 1): CATÁLOGO Y CONSULTA DE MENÚ (REQ-01, REQ-02)
    // =========================================================
    public static void inicializarCatalogo() {
        productos = new String[] {
                // --- Bebidas Calientes (índices 0 al 5) ---
                "Espresso Sencillo",
                "Café Americano",
                "Capuchino Clásico",
                "Latte Vainilla",
                "Moka Oscuro",
                "Chocolate Caliente",

                // --- Bebidas Frías (índices 6 al 10) ---
                "Cold Brew",
                "Frappé Moka",
                "Frappé Caramelo",
                "Matcha Latte Frío",
                "Jugo de Naranja Natural",

                // --- Alimentos y Desayunos (índices 11 al 15) ---
                "Sándwich de Jamón y Queso",
                "Bagel de Salmón y Queso Crema",
                "Panini Tres Quesos",
                "Chilaquiles Verdes con Pollo",
                "Molletes con Pico de Gallo",

                // --- Repostería y Snacks (índices 16 al 19) ---
                "Croissant de Mantequilla",
                "Rol de Canela Glaseado",
                "Rebanada de Pastel de Zanahoria",
                "Galleta Chispas de Chocolate"
        };

        precios = new double[] {
                // Bebidas Calientes
                22.00, 26.00, 38.00, 42.00, 45.00, 36.00,
                // Bebidas Frías
                40.00, 52.00, 52.00, 48.00, 30.00,
                // Alimentos y Desayunos
                46.00, 68.00, 58.00, 62.00, 44.00,
                // Repostería y Snacks
                28.00, 35.00, 48.00, 20.00
        };
    }

    public static void mostrarMenu() {
        if (productos == null || precios == null) {
            System.out.println("Error: El catálogo no ha sido inicializado.");
            return;
        }

        System.out.println("\n====================================================");
        System.out.println("            MENÚ - CAFETERÍA UNIVERSITARIA          ");
        System.out.println("====================================================");
        System.out.printf("%-4s %-34s %s%n", "No.", "Producto", "Precio");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < productos.length; i++) {
            if (i == 0)  System.out.println("--- BEBIDAS CALIENTES ---");
            if (i == 6)  System.out.println("\n--- BEBIDAS FRÍAS ---");
            if (i == 11) System.out.println("\n--- ALIMENTOS Y DESAYUNOS ---");
            if (i == 16) System.out.println("\n--- REPOSTERÍA Y SNACKS ---");

            System.out.printf("%-4d %-34s $%.2f%n", (i + 1), productos[i], precios[i]);
        }
        System.out.println("====================================================\n");
    }

    // =========================================================
    // MÓDULO 2 (INTEGRANTE 2): EXISTENCIAS E INVENTARIO (REQ-04, REQ-07)
    // =========================================================
    public static void inicializarExistencias() {
        existencias = new int[] {
                // Bebidas Calientes (índices 0 al 5)
                120, 150, 100, 90, 80, 95,
                // Bebidas Frías (índices 6 al 10)
                70, 85, 85, 65, 90,
                // Alimentos y Desayunos (índices 11 al 15)
                60, 45, 55, 50, 65,
                // Repostería y Snacks (índices 16 al 19)
                80, 75, 50, 110
        };
    }

    public static void consultarInventario() {
        if (existencias == null || productos == null) {
            System.out.println("Error: El inventario o el catálogo no han sido inicializados.");
            return;
        }

        System.out.println("\n====================================================");
        System.out.println("          INVENTARIO ACTUAL - CAFETERÍA             ");
        System.out.println("====================================================");
        System.out.printf("%-4s %-34s %s%n", "No.", "Producto", "Disponibles");
        System.out.println("----------------------------------------------------");

        for (int i = 0; i < existencias.length; i++) {
            System.out.printf("%-4d %-34s %d pzas%n", (i + 1), productos[i], existencias[i]);
        }
        System.out.println("====================================================\n");
    }

    public static boolean validarStock(int indice, int cantidad) {
        if (indice < 0 || indice >= existencias.length) {
            return false;
        }
        return cantidad > 0 && existencias[indice] >= cantidad;
    }

    public static void actualizarInventario(int indice, int cantidad) {
        if (validarStock(indice, cantidad)) {
            existencias[indice] = existencias[indice] - cantidad;
        }
    }

    // =========================================================
    // MÓDULO 3 (INTEGRANTE 3): TOMA DE PEDIDOS Y COBRO (REQ-03, REQ-07)
    // =========================================================
    public static void realizarVenta(Scanner sc) {
        mostrarMenu();
        System.out.print("Ingresa el numero del producto (1-20): ");
        int numeroProducto = sc.nextInt();

        if (numeroProducto < 1 || numeroProducto > 20) {
            System.out.println("Numero de producto invalido. Venta cancelada.");
            return;
        }
        int indice = numeroProducto - 1;
        System.out.print("Cuantas piezas deseas?: ");
        int cantidad = sc.nextInt();

        if (cantidad <= 0) {
            System.out.println("La cantidad debe ser mayor a 0. Venta cancelada.");
            return;
        }

        if (!validarStock(indice, cantidad)) {
            System.out.println("No hay suficientes piezas disponibles en inventario. Venta cancelada.");
            return;
        }

        double precioUnitario = precios[indice];
        double total = calcularSubtotal(precioUnitario, cantidad);

        System.out.println("\n----------------------------------------");
        System.out.println("Producto: " + productos[indice]);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: $" + String.format("%.2f", precioUnitario));
        System.out.println("TOTAL A PAGAR: $" + String.format("%.2f", total));
        System.out.println("----------------------------------------");

        boolean pagoExitoso = procesarPago(sc, total);

        if (!pagoExitoso) {
            System.out.println("Venta cancelada por pago insuficiente.");
            return;
        }

        actualizarInventario(indice, cantidad);
        registrarVenta(productos[indice], cantidad, total);

        System.out.println("¡Venta realizada con exito!");
    }

    public static double calcularSubtotal(double precio, int cantidad) {
        return precio * cantidad;
    }

    public static boolean procesarPago(Scanner sc, double total) {
        System.out.print("Con cuanto paga el cliente?: $");
        double pago = sc.nextDouble();

        if (pago < total) {
            System.out.println("El pago es insuficiente. Faltan $" +
                    String.format("%.2f", (total - pago)));
            return false;
        }

        double cambio = pago - total;
        System.out.println("Pago recibido: $" + String.format("%.2f", pago));
        System.out.println("Cambio a entregar: $" + String.format("%.2f", cambio));
        return true;
    }

    // =========================================================
    // MÓDULO 4 (INTEGRANTE 4): HISTORIAL EN MEMORIA Y CORTE DE CAJA (REQ-05, REQ-06)
    // =========================================================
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
        System.out.println("\n--- CORTE DE CAJA ---");
        for (int i = 0; i < totalVentasRealizadas; i++) {
            System.out.println((i + 1) + ". " + historialProductos[i]
                    + " | Cantidad: " + historialCantidades[i]
                    + " | Total: $" + String.format("%.2f", historialTotales[i]));
            totalProductos += historialCantidades[i];
            ingresoTotal += historialTotales[i];
        }
        System.out.println("Total de productos vendidos: " + totalProductos);
        System.out.println("Ingreso total en caja: $" + String.format("%.2f", ingresoTotal));
    }

    // =========================================================
    // MÓDULO 5 (ALONSO): ALERTAS Y VALOR DEL INVENTARIO (REQ-10)
    // =========================================================
    public static void generarAlertasInventario() {
        if (productos == null || precios == null || existencias == null) {
            System.out.println("Error: El catálogo o el inventario no han sido inicializados.");
            return;
        }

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
