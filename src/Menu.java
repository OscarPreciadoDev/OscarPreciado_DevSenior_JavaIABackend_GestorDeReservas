// Todo lo que el usuario ve y escribe, imprime las opciones y lee la eleccion
// Contiene un metodo que dibuja el menu y un metodo que lee la opcion del usuario

import java.util.Scanner;
public class Menu {

    public static void desplegarMenu(){
        System.out.println();
        System.out.println("***      GESTOR DE RESERVAS      ***");
        System.out.println("Menu principal: ");
        System.out.println("1. Agendar cita.");
        System.out.println("2. Resumen de reservas del dia.");
        System.out.println("3. Cancelar reserva.");
        System.out.println("4. Reporte financiero del dia.");
        System.out.println("5. Salir.");
        System.out.println();
    }

    public static int leerOpcion(Scanner sc){
        return Validador.leerEntero(sc, "Elige una opcion: ");
    }

}
