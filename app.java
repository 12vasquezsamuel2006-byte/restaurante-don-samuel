import java.util.Scanner;

public class app {
    static Scanner app = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        opcionesMenu();
    }

    public static void opcionesMenu() {
        boolean salir = false;

        while (!salir) {
            int opcion = menu();
            switch (opcion) {
                case 1:
                    entradas();
                    break;
                case 2:
                    platosFuertes();
                    break;
                case 3:
                    bebidas();
                    break;
                case 4:
                    postres();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("Opcion Invalida.");
                    break;
            }
        }
        System.out.println("Fin");
    }

    public static int menu() {
        Scanner app = new Scanner(System.in);
        System.out.println("----------------------------------------------------------");
        System.out.println("Bienvenido al Restaurante de Don juanco\n");
        System.out.println("1. Entradas");
        System.out.println("2. Platos Fuertes");
        System.out.println("3. Bebida");
        System.out.println("4. Postres");
        System.out.println("0. Salir");
        System.out.println("Por favor seleccione una opcion: ");
        int opcion = app.nextInt();
        return opcion;
    }

    public static void entradas() {
        System.out.println("Palitos de queso");
        System.out.println("Patacones ");
        System.out.println("Empanadas");
        System.out.println("Camarones");
    }

    public static void platosFuertes() {
        System.out.println("Sancocho");
        System.out.println("Frijoles ");
        System.out.println("Changua");
        System.out.println("Sancocho de pescado");
    }

    public static void bebidas() {
        System.out.println("Limonada de cereza");
        System.out.println("Limonada de coco ");
        System.out.println("Ron");
        System.out.println("Jugos Naturares");       
    }

    public static void postres() {
        System.out.println("Tiramizu");
        System.out.println("Torta de Chocolate");
        System.out.println("Galleta Cuca");
        System.out.println("Brownie con Helado");
    }
}