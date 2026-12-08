public class Modulo1_Catalago {
    //PRIMER MODULO: subalgoritmos encargados de precargar rl catalago (productos y precios)
    
    // Arreglos paralelos del catálogo
    static String[] productos;
    static double[] precios;

    
    // REQ-01: Precarga los arreglos de productos y precios (20 productos)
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

    // REQ-02: Muestra el menú organizado por categorías en consola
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
}
