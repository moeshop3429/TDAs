package tdas;

import java.util.GregorianCalendar;
import java.util.Calendar;

/**
 * TDA Bitácora (Logbook)
 * 
 * Permite llevar el registro de las entradas de una bitácora
 * para un mes y año determinados.
 * 
 * Invariante: Los datos se almacenan en un arreglo de enteros,
 * donde cada elemento corresponde a la entrada de un día del mes.
 */
public class Logbook {

    // Datos miembros
    private int logMonth;    // Mes de la bitácora (1-12)
    private int logYear;     // Año de la bitácora
    private int[] entry;     // Arreglo de entradas de la bitácora
    private GregorianCalendar logCalendar; // Calendario gregoriano

    // ===================== CONSTRUCTORA =====================

    /**
     * 4.1 Bitácora (Constructor)
     * 
     * Crea un dato del tipo bitácora con valores iniciales para mes y año.
     * 
     * Precondición: El mes es un mes válido entre 1 y 12 inclusive.
     * Postcondición: Crea la bitácora vacía para el mes especificado,
     *                todas las entradas son cero. Si el mes es inválido,
     *                se usa el mes de la fecha actual por defecto.
     * 
     * @param month mes de la bitácora (1-12)
     * @param year  año de la bitácora
     */
    public Logbook(int month, int year) {
        // Si el mes es inválido, usar el mes actual
        if (month < 1 || month > 12) {
            GregorianCalendar now = new GregorianCalendar();
            this.logMonth = now.get(Calendar.MONTH) + 1; // Calendar.MONTH es 0-based
            this.logYear = now.get(Calendar.YEAR);
        } else {
            this.logMonth = month;
            this.logYear = year;
        }

        // Crear el calendario para el mes y año especificados
        // GregorianCalendar usa meses 0-based (0 = enero)
        this.logCalendar = new GregorianCalendar(this.logYear, this.logMonth - 1, 1);

        // Obtener el número de días del mes y crear el arreglo
        int days = daysInMonth();
        this.entry = new int[days];
        // Todas las entradas se inicializan a 0 por defecto en Java
    }

    // ===================== MODIFICADORAS =====================

    /**
     * 4.2 Registrar_entrada (putEntry)
     * 
     * Actualiza una entrada de la bitácora.
     * 
     * Precondición: El día es menor o igual que el número de días del mes.
     * Postcondición: Almacena el valor como entrada para el día especificado.
     * 
     * @param day   día del mes (1 a daysInMonth)
     * @param value valor a almacenar para ese día
     */
    public void putEntry(int day, int value) {
        if (day >= 1 && day <= daysInMonth()) {
            entry[day - 1] = value; // El arreglo es 0-based, los días son 1-based
        }
    }

    // ===================== OBSERVADORAS =====================

    /**
     * 4.3 Mostrar_entrada (getEntry)
     * 
     * Muestra una entrada específica de la bitácora.
     * 
     * Precondición: El día es menor o igual que el número de días del mes.
     * Postcondición: Devuelve la entrada para el día especificado,
     *                o -1 si no existe ese día.
     * 
     * @param day día del mes (1 a daysInMonth)
     * @return valor de la entrada para ese día, o -1 si el día es inválido
     */
    public int getEntry(int day) {
        if (day >= 1 && day <= daysInMonth()) {
            return entry[day - 1];
        }
        return -1; // Día inválido
    }

    /**
     * 4.4 Mostrar_Mes (month)
     * 
     * Muestra el mes para el cual se lleva a cabo el registro.
     * 
     * Precondición: Ninguna.
     * Postcondición: Devuelve el valor del mes correspondiente al registro.
     * 
     * @return número del mes (1-12)
     */
    public int month() {
        return logMonth;
    }

    /**
     * 4.5 Mostrar_Año (year)
     * 
     * Muestra el año para el cual se lleva a cabo el registro.
     * 
     * Precondición: Ninguna.
     * Postcondición: Devuelve el valor del año correspondiente al registro.
     * 
     * @return año de la bitácora
     */
    public int year() {
        return logYear;
    }

    /**
     * 4.6 Mostrar_diasEnMes (daysInMonth)
     * 
     * Muestra cuántos días tiene el mes para el cual se lleva a cabo el registro.
     * 
     * Precondición: Ninguna.
     * Postcondición: Devuelve el número de días del mes correspondiente al registro.
     * 
     * @return número de días en el mes de la bitácora
     */
    public int daysInMonth() {
        return logCalendar.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    // ===================== FACILITADORA (HELPER) =====================

    /**
     * Determina si el año de la bitácora es un año bisiesto.
     * 
     * @return true si el año es bisiesto, false en caso contrario
     */
    private boolean leapYear() {
        return logCalendar.isLeapYear(logYear);
    }

} // class Logbook
