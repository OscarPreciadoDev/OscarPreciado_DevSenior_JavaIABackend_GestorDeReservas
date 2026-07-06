// Decide si un dato sirve o no
// Nunca guarda datos; solo responde si o no

import java.util.Scanner;

public class Validador {

    // Metodo para verificar entrada de un entero

    public static int leerEntero(Scanner sc, String texto) {

        while (true) {
            System.out.print(texto);
            if (sc.hasNextInt()){
                int valor = sc.nextInt();
                sc.nextLine();
                return valor;
            }
            else {
                System.out.println("Eso no es un numero entero. Intenta de nuevo.");
                sc.nextLine();
            }
        }
    }

    // Metodo para verificar validez de hora de una reserva. El rango de valores valido de entrada de hora comprende de [8 - 18]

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

    // Metodo para verificar validez de un nombre de cliente. Que no sea nulo ni quede vacio al quitar los espacios

    public static int leerHora(Scanner sc, int[] listaHoras, int total) {
        while (true) {
            int hora = leerEntero(sc, "Ingrese la hora de la reserva: ");
            if (horaValida(hora)) {
                boolean horaRepetida = false;

                for (int i = 0; i < total; i++) {
                    if (listaHoras[i] == hora) {
                        horaRepetida = true;
                        break;
                    }
                }
                if (horaRepetida) {
                    System.out.println("La hora ingresada no esta disponible.");
                } else {
                    System.out.println("La hora ingresada esta disponible.");
                    return  hora;
                }
            }

        }
    }


    public static boolean nombreValido(String nombre){

        String nombreSinEspacios = nombre.trim();
        if (nombreSinEspacios.isEmpty()){
            System.out.println("El nombre es obligatorio.");
            return false;
        }
        else {
            System.out.println("El nombre es valido.");
            return true;
        }
    }

    // Metodo para verificar validez de codigo de Servicio. Rango de [1 - 3]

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

    // Metodo vare ingresar un servicio. Utizando el validador de servicio.

    public static int leerServicio(Scanner sc){

        while (true) {
            int servicio = leerEntero(sc, "Ingrese el codigo del servicio: ");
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
            if (nombreValido(nombre)){
                return nombre;
            }
        }
    }


}
