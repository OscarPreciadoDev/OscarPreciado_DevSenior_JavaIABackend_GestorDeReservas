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

        if(hora > 8 && hora < 19 ) {
            System.out.println("La hora ingresada es valida.");
            return true;
        }
        else {
            System.out.println("La hora ingresada no es valida.");
            return false;
        }
    }

    // Metodo para verificar validez de un nombre de cliente. Que no sea nulo ni quede vacio al quitar los espacios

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

    public static String leerNombre(Scanner sc, String texto) {
        while (true) {
            System.out.print(texto);
            String nombre = sc.nextLine();
            if ()
        }
    }


}
