import java.util.Scanner;

public class menu {

    
    // DATOS DEL MENÚ (arreglos paralelos)
    

    // ENTRADAS
    static String[] nombresEntradas = {"Palitos de queso", "Patacones", "Empanadas", "Camarones"};
    static int[]    preciosEntradas = {5000, 4000, 3500, 8000};

    // PLATOS FUERTES
    static String[] nombresPlatos   = {"Sancocho", "Frijoles", "Changua", "Sancocho de pescado"};
    static int[]    preciosPlatos   = {18000, 14000, 12000, 20000};

    // BEBIDAS
    static String[] nombresBebidas  = {"Limonada de cereza", "Limonada de coco", "Ron", "Jugos Naturales"};
    static int[]    preciosBebidas  = {6000, 6000, 9000, 5000};

    // POSTRES
    static String[] nombresPostres  = {"Tiramisu", "Torta de Chocolate", "Galleta Cuca", "Brownie con Helado"};
    static int[]    preciosPostres  = {7000, 8000, 3000, 9000};

    // Variables de admin (globales justificadas: las necesita reporteGeneral y retirarDineroCaja)
    static int saldoCaja     = 50000;
    static int ventasTotales = 0;
    static int totalPropinas = 0;
    static final String CLAVE_ADMIN = "1234";

    static Scanner scanner = new Scanner(System.in);

   
    // MAIN — aqui nacen los arreglos del pedido
    
    public static void main(String[] args) {
        String[] pedidoNombres  = new String[50];
        int[]    pedidoCantidad = new int[50];
        int[]    pedidoSubtotal = new int[50];
        int[]    pedidoTamanio  = {0}; // array de 1 para poder modificarlo dentro de metodos

        opcionesMenu(pedidoNombres, pedidoCantidad, pedidoSubtotal, pedidoTamanio);
    }

  
    // MENÚ PRINCIPAL
    
    public static void mostrarMenuPrincipal() {
        System.out.println("\n----------------------------------------------------------");
        System.out.println("        Bienvenido al Restaurante Don Samuel");
        System.out.println("----------------------------------------------------------");
        System.out.println("  1. Entradas");
        System.out.println("  2. Platos Fuertes");
        System.out.println("  3. Bebidas");
        System.out.println("  4. Postres");
        System.out.println("  5. Ver mi pedido");
        System.out.println("  6. Cancelar ultimo item");
        System.out.println("  7. Administrador");
        System.out.println("  0. Salir y pagar");
        System.out.print("Seleccione una opcion: ");
    }

    public static void opcionesMenu(String[] pNombres, int[] pCantidad, int[] pSubtotal, int[] pTamanio) {
        boolean salir = false;
        while (!salir) {
            mostrarMenuPrincipal();
            int opcion = leerEntero();
            switch (opcion) {
                case 1: mostrarYComprar("ENTRADAS",       nombresEntradas, preciosEntradas, pNombres, pCantidad, pSubtotal, pTamanio); break;
                case 2: mostrarYComprar("PLATOS FUERTES", nombresPlatos,   preciosPlatos,   pNombres, pCantidad, pSubtotal, pTamanio); break;
                case 3: mostrarYComprar("BEBIDAS",        nombresBebidas,  preciosBebidas,  pNombres, pCantidad, pSubtotal, pTamanio); break;
                case 4: mostrarYComprar("POSTRES",        nombresPostres,  preciosPostres,  pNombres, pCantidad, pSubtotal, pTamanio); break;
                case 5: verPedido(pNombres, pCantidad, pSubtotal, pTamanio);        break;
                case 6: cancelarUltimoItem(pNombres, pSubtotal, pTamanio);          break;
                case 7: autenticarAdmin();                                           break;
                case 0: salir = true;                                                break;
                default: System.out.println("Opcion invalida.");
            }
        }
        mostrarResumenFinal(pNombres, pCantidad, pSubtotal, pTamanio);
        System.out.println("\n!Adios puesss. Gracias por visitarnos.");
    }

    
    // MOSTRAR CATEGORÍA Y GESTIONAR COMPRA
    
    public static void mostrarYComprar(String categoria, String[] nombres, int[] precios,
                                       String[] pNombres, int[] pCantidad, int[] pSubtotal, int[] pTamanio) {
        System.out.println("\n--- " + categoria + " ---");
        System.out.printf("%-4s %-25s %-12s\n", "ID", "Producto", "Precio");
        System.out.println("----------------------------------------");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%-4d %-25s $%-11d\n", (i + 1), nombres[i], precios[i]);
        }

        System.out.print("\nIngrese el ID del producto a comprar (0 para volver): ");
        int id = leerEntero();
        if (id == 0) return;

        int index = id - 1;
        if (index < 0 || index >= nombres.length) {
            System.out.println("ID no existe.");
            return;
        }

        System.out.print("Cuantas unidades de " + nombres[index] + " desea? ");
        int cantidad = leerEntero();
        if (cantidad <= 0) {
            System.out.println("Cantidad invalida.");
            return;
        }

        int subtotal = precios[index] * cantidad;

        // Agregar al pedido
        int pos = pTamanio[0];
        pNombres[pos]  = nombres[index];
        pCantidad[pos] = cantidad;
        pSubtotal[pos] = subtotal;
        pTamanio[0]++;

        // Actualizar caja
        saldoCaja     += subtotal;
        ventasTotales += subtotal;

        System.out.println("\n  ----------------------------------------");
        System.out.println("  [OK] Pedido agregado exitosamente");
        System.out.printf ("      %dx %-22s = $%d\n", cantidad, nombres[index], subtotal);
        System.out.println("      Total acumulado: $" + calcularTotal(pSubtotal, pTamanio));
        System.out.println("  ----------------------------------------");

        if (!categoria.equals("BEBIDAS")) {
            sugerirBebida(pNombres, pCantidad, pSubtotal, pTamanio);
        }
    }

    
    // VER PEDIDO (opción 5)
   
    public static void verPedido(String[] pNombres, int[] pCantidad, int[] pSubtotal, int[] pTamanio) {
        if (pTamanio[0] == 0) {
            System.out.println("\nAun no ha agregado nada a su pedido.");
            return;
        }
        System.out.println("\n========== SU PEDIDO ACTUAL ==========");
        System.out.printf("%-4s %-25s %-8s %-12s\n", "#", "Producto", "Cant.", "Subtotal");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < pTamanio[0]; i++) {
            System.out.printf("%-4d %-25s %-8d $%-11d\n",
                (i + 1), pNombres[i], pCantidad[i], pSubtotal[i]);
        }
        System.out.println("----------------------------------------------");
        System.out.printf("%-38s $%-11d\n", "TOTAL A PAGAR:", calcularTotal(pSubtotal, pTamanio));
        System.out.println("==========================================");
    }

    
    // CANCELAR ÚLTIMO ITEM (opción 6)
    
    public static void cancelarUltimoItem(String[] pNombres, int[] pSubtotal, int[] pTamanio) {
        if (pTamanio[0] == 0) {
            System.out.println("\nNo hay items para cancelar.");
            return;
        }
        int ultimo   = pTamanio[0] - 1;
        String nombre = pNombres[ultimo];
        int subtotal  = pSubtotal[ultimo];

        saldoCaja     -= subtotal;
        ventasTotales -= subtotal;
        pTamanio[0]--;

        System.out.println("\n  ----------------------------------------");
        System.out.println("  [X] Cancelado: " + nombre + " (-$" + subtotal + ")");
        System.out.println("      Items restantes: " + pTamanio[0]);
        System.out.println("  ----------------------------------------");
    }

    // ─────────────────────────────────────────
    // CALCULAR TOTAL DEL PEDIDO
    // ─────────────────────────────────────────
    public static int calcularTotal(int[] pSubtotal, int[] pTamanio) {
        int total = 0;
        for (int i = 0; i < pTamanio[0]; i++) {
            total += pSubtotal[i];
        }
        return total;
    }

    
    // RESUMEN FINAL AL SALIR
    
    public static void mostrarResumenFinal(String[] pNombres, int[] pCantidad, int[] pSubtotal, int[] pTamanio) {
        System.out.println("\n----------------------------------------------------------");
        System.out.println("               RESUMEN DE SU PEDIDO");
        System.out.println("----------------------------------------------------------");

        if (pTamanio[0] == 0) {
            System.out.println("  No realizo ningun pedido.");
            System.out.println("----------------------------------------------------------");
            return;
        }

        System.out.printf("  %-4s %-22s %5s %10s\n", "#", "Producto", "Cant", "Subtotal");
        System.out.println("  -----------------------------------------------");

        for (int i = 0; i < pTamanio[0]; i++) {
            String nombre = pNombres[i];
            if (nombre.length() > 22) nombre = nombre.substring(0, 19) + "...";
            System.out.printf("  %-4d %-22s %5d $%8d\n",
                (i + 1), nombre, pCantidad[i], pSubtotal[i]);
        }

        System.out.println("  -----------------------------------------------");
        System.out.printf("  %-32s $%8d\n", "TOTAL A PAGAR:", calcularTotal(pSubtotal, pTamanio));
        System.out.println("----------------------------------------------------------");
    }

    
    // SUGERIR BEBIDA
    
    public static void sugerirBebida(String[] pNombres, int[] pCantidad, int[] pSubtotal, int[] pTamanio) {
        System.out.println("\n  >> Desea agregar una bebida a su pedido?");
        System.out.print("     1. Si   |   0. No  --> ");
        int resp = leerEntero();
        if (resp == 1) {
            mostrarYComprar("BEBIDAS", nombresBebidas, preciosBebidas, pNombres, pCantidad, pSubtotal, pTamanio);
        }
    }

    
    // ADMIN
   
    public static void autenticarAdmin() {
        System.out.print("\nIngrese clave de administrador: ");
        String clave = scanner.nextLine();
        if (clave.equals(CLAVE_ADMIN)) {
            ejecutarMenuAdmin();
        } else {
            System.out.println("Clave incorrecta.");
        }
    }

    public static void ejecutarMenuAdmin() {
        boolean volver = false;
        while (!volver) {
            System.out.println("\n--- PANEL DE ADMINISTRACION ---");
            System.out.println("1. Ver reporte general");
            System.out.println("2. Cambiar precio");
            System.out.println("3. Retirar dinero de caja");
            System.out.println("4. Salir del modo admin");
            System.out.print("Seleccione una opcion: ");

            int opcion = leerEntero();
            switch (opcion) {
                case 1: reporteGeneral();    break;
                case 2: cambiarPrecio();     break;
                case 3: retirarDineroCaja(); break;
                case 4: volver = true;       break;
                default: System.out.println("Opcion invalida.");
            }
        }
    }

    public static void reporteGeneral() {
        System.out.println("\n=== REPORTE GENERAL ===");
        System.out.println("Ventas totales : $" + ventasTotales);
        System.out.println("Saldo en caja  : $" + saldoCaja);
        System.out.println("Total propinas : $" + totalPropinas);

        System.out.println("\n[ENTRADAS]");
        imprimirReporte(nombresEntradas, preciosEntradas);
        System.out.println("\n[PLATOS FUERTES]");
        imprimirReporte(nombresPlatos, preciosPlatos);
        System.out.println("\n[BEBIDAS]");
        imprimirReporte(nombresBebidas, preciosBebidas);
        System.out.println("\n[POSTRES]");
        imprimirReporte(nombresPostres, preciosPostres);
    }

    public static void imprimirReporte(String[] nombres, int[] precios) {
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("  %d. %-25s | Precio: $%-8d\n",
                (i + 1), nombres[i], precios[i]);
        }
    }

    public static void cambiarPrecio() {
        int[] cat = seleccionarCategoria();
        if (cat == null) return;

        int[] precios = obtenerPrecios(cat[0]);
        System.out.print("ID del producto: ");
        int id = leerEntero() - 1;
        if (id < 0 || id >= precios.length) { System.out.println("ID invalido."); return; }
        System.out.print("Nuevo precio: $");
        int nuevoPrecio = leerEntero();
        precios[id] = nuevoPrecio;
        System.out.println("Precio actualizado.");
    }

    public static void retirarDineroCaja() {
        System.out.println("Saldo en caja: $" + saldoCaja);
        System.out.print("Monto a retirar: $");
        int monto = leerEntero();
        if (monto > 0 && monto <= saldoCaja) {
            saldoCaja -= monto;
            System.out.println("Retiro exitoso. Caja restante: $" + saldoCaja);
        } else {
            System.out.println("Monto invalido o insuficiente en caja.");
        }
    }

    
    // UTILIDADES ADMIN
   
    public static int[] seleccionarCategoria() {
        System.out.println("Categorias: 1-Entradas  2-Platos Fuertes  3-Bebidas  4-Postres");
        System.out.print("Seleccione categoria: ");
        int c = leerEntero();
        if (c < 1 || c > 4) { System.out.println("Categoria invalida."); return null; }
        return new int[]{c};
    }

    public static int[] obtenerPrecios(int categoria) {
        if (categoria == 1) return preciosEntradas;
        if (categoria == 2) return preciosPlatos;
        if (categoria == 3) return preciosBebidas;
        return preciosPostres;
    }

    
    // LEER ENTERO SEGURO
   
    public static int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Entrada invalida, se usara 0.");
            return 0;
        }
    }
}
