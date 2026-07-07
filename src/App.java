// Arranque con el main. Muestra un meno en un ciclo y llama a las demas clases
// Debe coontener el ciclo principal del programa y el scanner compartido


import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        while (opcion != 5) {
            Menu.desplegarMenu();
            opcion = Menu.leerOpcion(sc);

            switch (opcion) {
                case 1:
                    Operaciones.agendar(sc);
                    break;
                case 2:
                    Operaciones.listarReservas();
                    break;
                case 3:
                    Operaciones.cancelarReservas(sc);
                    break;
                case 4:
                    Operaciones.reporteFinanciero();
                    break;
                case 5:
                    System.out.println("Saliendo del sistema... ");
                    break;
                default:
                    System.out.println("La opcion ingresada no es valida. Intente nuevamente.");
            }
        }

        sc.close();

    }
}
