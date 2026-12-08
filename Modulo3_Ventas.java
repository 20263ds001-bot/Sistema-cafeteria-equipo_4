import java.util.Scanner;

public class Modulo3_Ventas {
    public static void realizarVenta(Scanner sc) {
        Modulo1_Catalago.mostrarMenu();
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

        if (!Modulo2_Inventario.validarStock(indice, cantidad)) {
            System.out.println("No hay suficientes piezas disponibles en inventario. Venta cancelada.");
            return;
        }

        double precioUnitario = Modulo1_Catalago.precios[indice];
        double total = calcularSubtotal(precioUnitario, cantidad);

        System.out.println("\n----------------------------------------");
        System.out.println("Producto: " + Modulo1_Catalago.productos[indice]);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Precio unitario: $" + String.format("%.2f", precioUnitario));
        System.out.println("TOTAL A PAGAR: $" + String.format("%.2f", total));
        System.out.println("----------------------------------------");

        boolean pagoExitoso = procesarPago(sc, total);

        if (!pagoExitoso) {
            System.out.println("Venta cancelada por pago insuficiente.");
            return;
        }
        Modulo2_Inventario.actualizarInventario(indice, cantidad);
        Modulo4_Reportes.registrarVenta(
            Modulo1_Catalago.productos[indice],
            cantidad,
            total
        );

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
}
