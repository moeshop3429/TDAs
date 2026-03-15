package tdas;

import java.util.Scanner;

/**
 * Programa principal para probar el TDA Bitácora (Logbook).
 * Permite crear una bitácora para un mes/año y registrar/consultar entradas.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Crear la bitácora ---
        System.out.println("========================================");
        System.out.println("       BITACORA - TDA Logbook");
        System.out.println("========================================");
        System.out.print("Ingrese el mes (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Ingrese el año: ");
        int year = scanner.nextInt();

        Logbook logbook = new Logbook(month, year);

        System.out.println("\nBitacora creada para: Mes " + logbook.month() + ", Año " + logbook.year());
        System.out.println("Dias en el mes: " + logbook.daysInMonth());

        // --- Menú interactivo ---
        int opcion;
        do {
            System.out.println("\n========================================");
            System.out.println("              MENU");
            System.out.println("========================================");
            System.out.println("1. Registrar entrada (putEntry)");
            System.out.println("2. Mostrar entrada (getEntry)");
            System.out.println("3. Mostrar mes");
            System.out.println("4. Mostrar año");
            System.out.println("5. Mostrar dias en el mes");
            System.out.println("6. Mostrar todas las entradas");
            System.out.println("0. Salir");
            System.out.println("========================================");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el dia: ");
                    int day = scanner.nextInt();
                    System.out.print("Ingrese el valor: ");
                    int value = scanner.nextInt();
                    logbook.putEntry(day, value);
                    System.out.println("Entrada registrada para el dia " + day + " con valor " + value);
                    break;

                case 2:
                    System.out.print("Ingrese el dia a consultar: ");
                    int queryDay = scanner.nextInt();
                    int result = logbook.getEntry(queryDay);
                    if (result == -1) {
                        System.out.println("Dia invalido.");
                    } else {
                        System.out.println("Entrada del dia " + queryDay + ": " + result);
                    }
                    break;

                case 3:
                    System.out.println("Mes de la bitacora: " + logbook.month());
                    break;

                case 4:
                    System.out.println("Año de la bitacora: " + logbook.year());
                    break;

                case 5:
                    System.out.println("Dias en el mes: " + logbook.daysInMonth());
                    break;

                case 6:
                    System.out.println("\n--- Todas las entradas ---");
                    for (int i = 1; i <= logbook.daysInMonth(); i++) {
                        System.out.println("Dia " + i + ": " + logbook.getEntry(i));
                    }
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        } while (opcion != 0);

        scanner.close();
    }
}
