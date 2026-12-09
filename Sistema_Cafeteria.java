import java.util.Scanner;
public class Sistema_Cafeteria {
static Scanner sc = new Scanner(System.in);

// DECLARACION DE ARREGLOS DEL CATALAGO(SE LLENAN EN EL MODULO 1)
    static String[] productos;
    static double[] precios;
    // =========================================================
    // LÍDER: MENÚ PRINCIPAL Y ORQUESTACIÓN (REQ-08, REQ-09)
    // =========================================================
    public static void main(String[] args) {
// 1. Llamar al subalgoritmo del Módulo 1 que carga el catálogo (REQ-01)
        Modulo1_Catalago.inicializarCatalogo();
        
// 2. Módulo 2 listo: carga el inventario inicial de los 20 productos (REQ-04)
        Modulo2_Inventario.inicializarExistencias();
        
        int opcion = 0;
        do {
            System.out.println("\n==========================================");
            System.out.println("     SISTEMA DE CAFETERÍA - EQUIPO 4      ");
            System.out.println("==========================================");
            System.out.println("1. Consultar menú y precios");
            System.out.println("2. Realizar una venta");
            System.out.println("3. Consultar inventario disponible");
            System.out.println("4. Alertas Inventario");
            System.out.println("5. Corte de caja y salir");
            System.out.println("==========================================");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    // Llamada directa al subalgoritmo del Módulo 1 (REQ-02)
                    Modulo1_Catalago.mostrarMenu();
                    break;

                case 2:
                    // Conectar aquí con Módulo 3 (REQ-03, REQ-07)
                    Modulo3_Ventas.realizarVenta(sc);
                    break;

                case 3:
                   // Módulo 2 (REQ-04) - YA FUNCIONANDO
                    Modulo2_Inventario.consultarInventario();
                    break;
                    
                 case 4:
                    // Módulo 5 (REQ-10) - Alertas y valor del inventario 
                   Modulo5_AlertasInventario.generarAlertasInventario();
                    break;
                break;

                case 5:
                    // Conectar aquí con Módulo 4 antes de cerrar (REQ-05, REQ-06)
                    Modulo4_Reportes.generarCorteCaja();
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Intenta del 1 al 4.");
                    break;
            }

        } while (opcion != 4);

        sc.close();
    }

        // Ciclo do-while / switch para llamar a los subalgoritmos:
        // - mostrarMenu() -> Módulo 1
        // - realizarVenta() -> Módulo 3
        // - consultarInventario() -> Módulo 2
        // - generarReporte() -> Módulo 4
        // - generarAlertasInventario() -> Módulo 5 
    
    // =========================================================
    // MÓDULO 1 (INTEGRANTE 1): CATÁLOGO Y CONSULTA DE MENÚ (REQ-01, REQ-02)
    // =========================================================
    // Subalgoritmo para inicializar los arreglos productos y precios
    // Subalgoritmo para mostrar el menú en consola


    // =========================================================
    // MÓDULO 2 (INTEGRANTE 2): EXISTENCIAS E INVENTARIO (REQ-04, REQ-07)
    // =========================================================
    // Arreglo de existencias y subalgoritmos para inicializar, validar stock y descontar

    // =========================================================
    // MÓDULO 3 (INTEGRANTE 3): TOMA DE PEDIDOS Y COBRO (REQ-03, REQ-07)
    // =========================================================
    // Subalgoritmos para pedir producto/cantidad, calcular total, cobrar y dar cambio

    // =========================================================
    // MÓDULO 4 (INTEGRANTE 4): HISTORIAL EN MEMORIA Y CORTE DE CAJA (REQ-05, REQ-06)
    // =========================================================
    // Arreglo de historial, subalgoritmo para guardar cada venta y generar reporte final

    // =========================================================
    // MÓDULO 5 (INTEGRANTE 5): ALERTAS Y VALOR DEL INVENTARIO (REQ-10)
    // =========================================================
    // Subalgoritmo para revisar agotados, stock bajo (menos de 80) y valor total del inventario
}
