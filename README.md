# TAREA
a partir del ejemplo desarrollado en el contenido anterior, se debe crear un programa que permita llevar el registro de las entradas de una bitácora.

**6. Estructura del proyecto**

```markdown
## Estructura

/src
 └── tdas
     └── logbook.java
     └── Main.java
    
```
```

class Logbook
{
// Data members
private int logMonth, // Logbook month
logYear; // Logbook year
private int[] entry = new int[31]; // Array of Logbook entries
private GregorianCalendar logCalendar; // Java’s built-in Calendar class
// Constructor
public Logbook ( int month, int year ) // Create a logbook
{ }
// Logbook marking operations/methods
public void putEntry ( int day, int value ) // Store entry for day
{ }
public int getEntry ( int day ) // Return entry for day
{ }
// General operations/methods
public int month ( ) // Return the month
{ }
public int year ( ) // Return the year
{ }
public int daysInMonth ( ) // Number of days in month
{ }
// Facilitator (helper) method
private boolean leapYear ( ) // Leap year?
{ }
} // class Logbook

```
```
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| caso de prueba                    | mes para la bitacora              | numero de dias en el mes          |  VERIFICADO   (si/no)             |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| mes ejemplo                       | 1 2002                            | 31                                |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| mes en el pasado                  | 7 1999                            |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| mes en el futuro                  | 12 2022                           |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| mes actual                        |                                   |                                   |                                   |
|                                   |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| febrero para un año no bisiesto   | 2 2021                            |                                   |                                   |
|                                   |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| febrero para el año  bisiesto     | 2 2020                            |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| mes invalido                      | 13 2021                           |                                   |                                   |
|                                   |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
```

Compruebe el plan de pruebas siguiente:




```
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| caso de prueba                    | entrada en bitacora               | resultado esperado                |  VERIFICADO   (si/no)             |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| registro de la                    | 1 100                             |                                   |                                   |
| entrada para día 1 y 15 del       | 15 2002                           |                                   |                                   |
| mes                               |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
| registro para el primer y         |                                   |                                   |                                   |
| ultimo dia del mes                |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| registro de entrada para          |                                   |                                   |                                   |
| todos los viernes del mes         |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
|                                   |                                   |                                   |                                   |
| actualizar entrada para el        |                                   |                                   |                                   |
| primer día.                       |                                   |                                   |                                   |
|                                   |                                   |                                   |                                   |
|-----------------------------------|-----------------------------------|-----------------------------------|-----------------------------------|
```


# CONTEXTO
## ESPECIFICACIÓN DEL TDA
#### 2. Descripción del TDA: 
- En el caso del tipo de datos abstracto Bitácora, los elementos son las entradas asociadas a los días del mes y la estructura es lineal: las entradas están dispuestas en el mismo orden que los días correspondientes, lo cual permitirá llevar el registro del dato correspondiente a cada día de un mes determinado, sus operaciones almacenan/recuperan la entrada del diario para un día específico, y proporcionan información general sobre el mes.
#### 3. Invariante del TDA:
- Los datos se almacenarán en un arreglo, cuyos elementos son un conjunto de valores enteros para un mes y su calendario asociado.
- Cada valor entero es la entrada correspondiente para un día determinado del mes. El número de entradas en el cuaderno de bitácora varía en función del mes para el que se registran los datos. Nos referiremos a este mes como el mes del cuaderno de bitácora. Cada mes del cuaderno de bitácora corresponde a un mes del calendario de un año. Por lo tanto, cada mes del cuaderno de bitácora comienza en un día concreto de la semana y tiene un número fijo de días, según nuestro calendario gregoriano.

#### 4. Operaciones del TDA:

### CONSTRUCTORA
### 4.1 Nombre de operación: Bitácora

##### 4.1.1 Descripción: 

- Creador de una bitácora.

##### 4.1.2 Descripción operacional:

- El constructor crea un dato del tipo bitácora, con valores iniciales para mes y año, a partir de los argumentos proporcionados para estos datos de tipo entero.

##### 4.1.3 Precondición:

- El mes es un mes del calendario válido entre el 1 y el 12, ambos inclusive. 

4.1.4 Postcondición:

- Constructor. Crea el libro para la bitácora vacío para el mes especificado, en el que todas las entradas son cero. Si el mes es un valor inválido, por defecto será el mes de la fecha actual.

### MODIFICADORAS

- Nombre de operación: Registrar_entrada

##### 4.2.1 Descripción: 

- Actualiza una entrada de la bitácora.

##### 4.2.2 Descripción operacional: 

- Registrar_Dato modifica para una fecha específica, con los argumentos proporcionados día y valor, una entrada de la bitácora.

##### 4.2.3 Precondición: 

- El día es menor o igual que el número de días del mes de la bitácora.

##### 4.2.4 Postcondición: 

- Almacena el valor como una entrada de la bitácora para el día especificado.

### OBSERVADORAS 

#### 4.3 Nombre de operación: Mostrar_entrada

#### 4.3.1 Descripción: 

- Muestra una entrada específica de la bitácora.

#### 4.3.2 Descripción operacional: 

- Mostrar_Dato retorna para una fecha específica, con el argumento proporcionado día, el valor de la entrada correspondiente a es día de la bitácora.

#### 4.3.3 Precondición: 

- El día es menor o igual que el número de días del mes de la bitácora.

#### 4.3.4 Postcondición: 

- Devuelve la entrada de bitácora para el día especificado o -1 si no existe ese día.
  
#### 4.4 Nombre de operación: Mostrar_Mes

#### 4.4.1 Descripción: 

- Muestra el mes para el cual se lleva a cabo el registro.

#### 4.4.2 Descripción operacional: 

- Mostrar_Mes retorna una cadena que contiene el mes de registro, no requiere argumentos.

#### 4.4.3 Precondición: 

- Ninguna.

#### 4.4.4 Postcondición: 

- Devuelve el valor del mes correspondiente al registro de la bitácora.

### 4.5 Nombre de operación: Mostrar_Año

#### 4.5.1 Descripción: 

- Muestra el año para el cual se lleva a cabo el registro.

#### 4.5.2 Descripción operacional: 

- Mostrar_Año retorna una cadena que contiene el año de registro, no requiere argumentos.

#### 4.5.3 Precondición: 

- Ninguna.

#### 4.5.4 Postcondición: 

- Devuelve el valor del mes correspondiente al registro de la bitácora.
  
### 4.6 Nombre de operación: Mostrar_diasEnMes

4.6.1 Descripción: 

Muestra cuantos días tiene el mes para el cual se lleva a cabo el registro.

4.6.2 Descripción operacional: 

Mostrar_diasEnMes retorna un entero que es el valor del mes que corresponde al registro, no requiere argumentos.

4.6.3 Precondición: 

Ninguna.

4.6.4 Postcondición: 

Devuelve el valor de días del mes correspondiente al registro de la bitácora.

### FORMATO:

#### Criterios de calificación:

```

Paso 1            40 puntos
Paso 2            15 puntos
Prueba 1          5 puntos
Prueba 2          5 puntos
Prueba 3          5 puntos
Prueba 4          5 puntos
Prueba 5          5 puntos
Prueba 6          5 puntos
Prueba 7          5 puntos
Prueba 8          5 puntos
Prueba 9          5 puntos

```
