import java.util.Scanner;

public class Sistema_Cafeteria {

    static Scanner sc = new Scanner(System.in);

    // 1. ARREGLOS COMPARTIDOS (REQ-01, REQ-05)
    static String[] productos = {"Cafe Americano", "Capuchino", "Latte", "Pastel", "Sandwich"};
    static double[] precios = {35.0, 45.0, 50.0, 55.0, 60.0};
    static int[] existencias = {20, 15, 15, 10, 12};

    static double[] historialVentas = new double[100];
    static int contadorVentas = 0;

    // 2. BLOQUE INTEGRANTE 1 (Menú principal y catálogo - REQ-02)
    public static void main(String[] args) {
        
    }

    public static void mostrarMenu() {
        
    }

    // 3. BLOQUE INTEGRANTE 2 (Inventario - REQ-04, REQ-07)
    public static boolean validarStock(int indice, int cantidad) {
        return false;
    }

    public static void actualizarInventario(int indice, int cantidad) {
        
    }

    // 4. BLOQUE INTEGRANTE 3 (Pedidos y cobro - REQ-03, REQ-07)
    public static void realizarVenta() {
        
    }

    public static double calcularSubtotal(double precio, int cantidad) {
        return 0.0;
    }

    public static boolean procesarPago(double total) {
        return false;
    }

    // 5. BLOQUE INTEGRANTE 4 (Historial y corte - REQ-05, REQ-06)
    public static void registrarVenta(double montoTotal) {
        
    }

    public static void generarReporte() {
        
    }
}



