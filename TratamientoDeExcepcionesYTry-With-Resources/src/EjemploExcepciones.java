import java.util.Scanner;

public class EjemploExcepciones {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("PARTE A. LECTURA POR TECLADO.");
            int numeroEntero = 0;
            boolean valido = false;

            while (!valido) {
                System.out.print("Introduce un número entero: ");
                String entrada = sc.nextLine();

                try {
                    numeroEntero = Integer.parseInt(entrada);
                    System.out.println("Número válido introducido: " + numeroEntero);
                    valido = true;
                } catch (NumberFormatException e) {
                    System.out.println("Error: el texto introducido no es un número entero válido.");
                } finally {
                    System.out.println("Fin de la lectura");
                }
            }

            /*
            Si hay dos errores antes de acertar, el bloque finally se ejecuta 3 veces: una por cada intento, porque
            finally se ejecuta siempre al salir del bloque try/catch.
             */

            System.out.println("PARTE B. CAPTURA MÚLTIPLE (MULTI-CATCH)");
            String[] array = {"A", "B", "C", "D", "E"};
            String[] casosPrueba = {"abc", "7", "2"};

            System.out.println("\n--- Pruebas Parte B (multi-catch) ---");
            for (String caso : casosPrueba) {
                System.out.println("Entrada: " + caso);
                try {
                    int indice = Integer.parseInt(caso);
                    String valor = array[indice];
                    System.out.println("Acceso correcto al array: índice " + indice + " -> " + valor);
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Dato no válido: " + e.getClass().getSimpleName() + " - " + e.getMessage());
                }
            }

            /*
            Entrada "abc" -> NumberFormatException -> Dato no válido (error de formato numérico).
            Entrada "7" -> ArrayIndexOutOfBoundsException -> Dato no válido (índice fuera de 0..4).
            Entrada "2" -> Acceso correcto al array (muestra el elemento en la posición 2).
             */

            System.out.println("PARTE C. ORDEN DE LOS BLOQUES CATCH.");

             /*
            Prueba con orden incorrecto (Exception antes que NumberFormatException):
            try {
                int n = Integer.parseInt("xyz");
            } catch (Exception e) {
                System.out.println("Captura general: " + e.getMessage());
            }
            Error al poner catch (Exception e):
                Capturada excepción específica (NumberFormatException): For input string: "xyz"
             */

            // Orden correcto: primero la excepción específica y después la general
            System.out.println("\n--- Prueba Parte C (orden correcto de catch) ---");
            try {
                int n = Integer.parseInt("xyz");
                System.out.println("Número: " + n);
            } catch (NumberFormatException e) {
                System.out.println("Capturada excepción específica (NumberFormatException): " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Capturada excepción general (Exception): " + e.getMessage());
            }

            /*
            Las excepciones más específicas deben ir antes que las más generales porque Java evalúa los bloques catch de
            arriba abajo y entra en el primero que coincida con el tipo de la excepción. Si Exception va primero los
            bloques siguientes sin poder ejecutarse y provocará un error.
             */
        }
    }
}