import java.util.Scanner;

public class Generador {

    // Constantes con los diferentes tipos de caracteres
    public static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    public static final String MAYUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String NUMEROS = "0123456789";
    public static final String ESPECIALES = "!@#$%&*?-_";

    // Método para generar una contraseña
    public static void generarContrasena(Scanner teclado) {

        // Solicitar la longitud de la contraseña
        int longitud = GeneradorContrasenas.leerEntero(
                teclado, "Introduce la longitud de la contraseña: ");

        // Comprobar que la longitud sea positiva
        while (longitud <= 0) {

            System.out.println("La longitud debe ser mayor que cero.");

            longitud = GeneradorContrasenas.leerEntero(
                    teclado, "Introduce la longitud de la contraseña: ");
        }

        // Preguntar qué tipos de caracteres queremos utilizar
        boolean minusculas;
        boolean mayusculas;
        boolean numeros;
        boolean especiales;

        String caracteres;

        // Repetir las preguntas hasta seleccionar algún tipo de carácter
        do {

            minusculas = preguntarOpcion(teclado,
                    "¿Incluir letras minúsculas? (s/n): ");

            mayusculas = preguntarOpcion(teclado,
                    "¿Incluir letras mayúsculas? (s/n): ");

            numeros = preguntarOpcion(teclado,
                    "¿Incluir números? (s/n): ");

            especiales = preguntarOpcion(teclado,
                    "¿Incluir caracteres especiales? (s/n): ");

            // Construir la cadena con los caracteres seleccionados
            caracteres = "";

            if (minusculas) {
                caracteres += MINUSCULAS;
            }

            if (mayusculas) {
                caracteres += MAYUSCULAS;
            }

            if (numeros) {
                caracteres += NUMEROS;
            }

            if (especiales) {
                caracteres += ESPECIALES;
            }

            if (caracteres.length() == 0) {

                System.out.println(
                        "Debes seleccionar al menos un tipo de carácter.");
            }

        } while (caracteres.length() == 0);

        // Convertir la cadena en un array de caracteres
        char[] conjuntoCaracteres = caracteres.toCharArray();

        // Generar la contraseña
        String contrasena = crearContrasena(longitud, conjuntoCaracteres);

        // Mostrar la contraseña generada
        System.out.println("\nTu contraseña generada es: " + contrasena);
    }

    // Método que genera y devuelve una contraseña aleatoria
    public static String crearContrasena(int longitud, char[] caracteres) {

        String contrasena = "";

        // Repetir el proceso según la longitud solicitada
        for (int i = 0; i < longitud; i++) {

            // Generar un número aleatorio
            double aleatorio = Math.random();

            // Obtener una posición aleatoria del array
            int posicion = (int) (aleatorio * caracteres.length);

            // Obtener el carácter correspondiente
            char caracter = caracteres[posicion];

            // Añadir el carácter a la contraseña
            contrasena += caracter;
        }

        return contrasena;
    }

    // Método para preguntar si queremos incluir un tipo de carácter
    public static boolean preguntarOpcion(Scanner teclado, String mensaje) {

        String respuesta;

        do {

            System.out.print(mensaje);
            respuesta = teclado.nextLine();

            // Comprobar que la respuesta sea s o n
            if (!respuesta.equalsIgnoreCase("s")
                    && !respuesta.equalsIgnoreCase("n")) {

                System.out.println("Introduce s o n.");
            }

        } while (!respuesta.equalsIgnoreCase("s")
                && !respuesta.equalsIgnoreCase("n"));

        return respuesta.equalsIgnoreCase("s");
    }
}