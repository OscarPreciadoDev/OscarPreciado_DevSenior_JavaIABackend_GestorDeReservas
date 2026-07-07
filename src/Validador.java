// Decide si un dato sirve o no
// Nunca guarda datos solo responde si o no

import java.util.Scanner;

public class Validador {

    // Metodo para verificar entrada de un entero
    public static int leerEntero(Scanner sc, String texto) {

        while (true) {
            System.out.print(texto);
            // Verificar si la entrada contiene un número entero
            if (sc.hasNextInt()){
                int valor = sc.nextInt();
                // Consumo de salto de línea pendiente
                sc.nextLine();
                return valor;
            }
            else {
                System.out.println("Eso no es un numero entero. Intenta de nuevo.");
                // Consumo de salto de línea pendiente
                sc.nextLine();
            }
        }
    }

    // Metodo para verificar validez de hora de una reserva. El rango de valores válido de entrada de hora comprende de [8 - 18]
    public static boolean horaValida(int hora) {

        if(hora > 7 && hora < 19 ) {
            System.out.println("La hora ingresada es valida.");
            return true;
        }
        else {
            System.out.println("La hora ingresada no es valida.");
            return false;
        }
    }

    // Metodo que lee una hora validando especificaciones dadas y usando el validador (horaValida)

    // Recibe como parametros el Scanner, el array de horas, y el total
    public static int leerHora(Scanner sc, int[] listaHoras, int total) {
        while (true) {

            // Recibe una hora como entero
            int hora = leerEntero(sc, "Ingrese la hora de la reserva: ");

            // Verifica si la hora es valida
            if (horaValida(hora)) {

                // Bandera para revisar si la hora esta repetida
                boolean horaRepetida = false;

                // Recorre el array hasta el total (cantidad de horas ya asignadas)
                for (int i = 0; i < total; i++) {

                    // Si la hora es igual a alguna del array
                    if (listaHoras[i] == hora) {

                        // Alza la bandera
                        horaRepetida = true;
                        break;
                    }
                }

                // Si la hora está repetida, imprime mensaje, pero no retorna, repite el ciclo
                if (horaRepetida) {
                    System.out.println("La hora ingresada no esta disponible.");
                } else {

                    // Indica que la hora esta disponibles y la retorna como respuesta del metodo
                    System.out.println("La hora ingresada esta disponible.");
                    return  hora;
                }
            }

        }
    }

    // Metodo para verificar si un nombre ingresado es válido, recibe unicamente el nombre a validar
    public static boolean nombreValido(String nombre){

        // Se utiliza el metodo .trim() para quitar los espacios al nombre y se almacena en una variable local
        String nombreSinEspacios = nombre.trim();

        // Verifica si el nombre esta vacio, de ser asi devuelve false, el nombre no es válido
        if (nombreSinEspacios.isEmpty()){
            System.out.println("El nombre es obligatorio.");
            return false;
        }

        // De no estar vacio el nombre, se pasará como válido. Se retorna verdadero
        else {
            System.out.println("El nombre es valido.");
            return true;
        }
    }

    // Metodo para verificar validez de codigo de Servicio, recibe un número entero. Debe estar en un rango de [1 - 3]
    public static boolean servicioValido(int servicio){
        if (servicio > 0 &&  servicio < 4) {
            System.out.println("El servicio es valido.");
            return true;
        }
        else {
            System.out.println("El servicio ingresado no es valido.");
            return false;
        }
    }

    // Metodo para ingresar un servicio. Utizando el validador de servicio (servicioValido).
    public static int leerServicio(Scanner sc){

        while (true) {

            // Lee un numero entero
            int servicio = leerEntero(sc, "Ingrese el codigo del servicio: ");

            // Si el numero es valido al pasarlo por el validador de Servicio lo retorna como respuesta
            if (servicioValido(servicio)){
                return servicio;
            }
            else {
                System.out.println("El servicio ingresado no es valido.");
            }

        }
    }

    // Metodo para ingresar un nombre de Usuario, Utilizando el validador de Nombre.
    public static String leerNombre(Scanner sc, String texto) {
        while (true) {
            System.out.print(texto);
            String nombre = sc.nextLine();

            // Si el nombre es válido, lo retorna como respuesta, de no ser asi, repite.
            if (nombreValido(nombre)){
                return nombre;
            }
        }
    }


}
