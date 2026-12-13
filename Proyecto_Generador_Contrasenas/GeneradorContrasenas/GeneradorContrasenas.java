import java.util.Scanner;

public class GeneradorContrasenas {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int opcion;

        // Mostrar el menú hasta que el usuario decida salir
        do {

            mostrarMenu();

            opcion = leerEntero(teclado, "Selecciona una opción: ");

            switch (opcion) {

                case 1:
                    Generador.generarContrasena(teclado);
                    break;

                case 2:
                    System.out.println("Hasta pronto.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 2);

        teclado.close();
    }

    // Método para mostrar el menú principal
    public static void mostrarMenu() {

        System.out.println("\n==============================");
        System.out.println("   GENERADOR DE CONTRASEÑAS");
        System.out.println("==============================");
        System.out.println("1. Generar contraseña");
        System.out.println("2. Salir");
        System.out.println("==============================");
    }

    // Método para leer y validar números enteros
    public static int leerEntero(Scanner teclado, String mensaje) {

        int numero;

        while (true) {

            System.out.print(mensaje);

            if (teclado.hasNextInt()) {

                numero = teclado.nextInt();
                teclado.nextLine();

                return numero;

            } else {

                System.out.println("Debes introducir un número entero.");
                teclado.nextLine();
            }
        }
    }
}