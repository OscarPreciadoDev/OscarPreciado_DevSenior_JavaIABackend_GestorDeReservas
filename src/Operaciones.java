// El cerebro. Guarda y transforma las reservas
// Aqui viven los arreglos paralelos
// Agendar, listar, cancelar. Calcular el reporte del dia

import java.util.Scanner;

public class Operaciones {



    // Declaracion de variables constantes, como se definio desde la guia, las horas disponibles (serian 11 reservas) y los precios dados.
    static final int MAXRESERVAS = 11;
    static final int PRECIOCORTE = 25000;
    static final int PRECIOTINTE = 60000;
    static final int PRECIOMANICURE = 30000;

    // Declaracion de los arrays donde se guardaran paralelamente por index los datos de cada reserva
    static String[] nombres = new String[MAXRESERVAS];      // Nombre del cliente para la reserva
    static int[] horas = new int[MAXRESERVAS];              // Hora de la reserva
    static int[] codServicios = new int[MAXRESERVAS];       // Codigo de servicio
    static int total = 0;                                   // contador de reservas


/*  ARRAYS PRE-ASIGNADOS PARA HACER TESTEOS EN CASO DE NO QUERER LLENAR TODAS LAS CASILLAS

    static String[] nombres = {
            "Juan P",
            "Maria G",
            "Carlos R",
            "Ana M",
            "Luis F",
            "Sofia L",
            "Diego S",
            "Valentina T",
            "Andres r",
            "Camila D",
            "Javier M"
    };

    static int[] horas = {
            8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18
    };

    static int[] codServicios = {
            1, 2, 3, 1, 2, 3, 1, 2, 3, 1, 2
    };

    static int total = 11;
*/


    // Metodo para agendar una reserva
    public static void agendar(Scanner sc){

        System.out.println("\n*** MENU DE INGRESO DE RESERVAS ***\n");

        // Verifica que aun no esten llenas las reservas
        if (total < MAXRESERVAS){

            // Asigna sobre el index de la variable de contador los nuevos datos ingresados, pasados por los validadores.
            nombres[total] = Validador.leerNombre(sc, "Nombre del cliente: ");
            horas[total] = Validador.leerHora(sc, horas, total);
            codServicios[total] = Validador.leerServicio(sc);
            // Aumenta la variable de contador
            total++;
            // Mensaje indicando al usuario el exito de la reserva
            System.out.println("Reserva agendada correctamente.");

        }
        // De estar llenas las reservas, indicar al usuario y no realizar nada mas
        else {
            System.out.println("Sin cupo para reservas disponible. ");
            System.out.println("No pudo agendarse la reserva.");
            return ;
        }
        // Mensaje indicando el retorno al menu principal de manera correcta
        System.out.println("\nSaliendo al menu principal...");

    }

    // Metodo para listar las reservas
    public static void listarReservas(){

        // Verificar si aun no hay reservas agendadas
        if (total == 0) {
            System.out.println("\nSin reservas registradas para hoy.");

        // De haber reservas ejecutar el listado formateado
        } else {
            System.out.println("\n*** LISTA DE RESERVAS DEL DIA ***\n");

            // Formateo de la tabla de reservas, asignando un ancho a cada columna
            System.out.printf("%-18s | %-15s | %-5s%n", "  Nombre", "Procedimiento", "Hora");
            // Separador visual (----------------------)
            System.out.println("-".repeat(45));

            //  Recorrer los arrays con un ciclo para imprimir los datos paralelos
            for (int i = 0; i < total; i++) {
                String procedimiento = llamarProcedimiento(codServicios, i);
                // Formateo del nombre dandole un "index" visual al usuario.
                String numeroYNombre = (i + 1) + ". " + nombres[i];
                System.out.printf("%-18s | %-15s | %02d:00%n", numeroYNombre, procedimiento, horas[i]);
            }


        }
        System.out.println("\nSaliendo al menu principal...");
    }

    // Metodo para cancelar una reserva, recibe al Scanner unicamente
    public static void cancelarReservas(Scanner sc){

        // Verificar si aun no hay reservas agendadas
        if (total == 0 ){
            System.out.println("\nSin reservas registradas para hoy.");

        // De haber reservas agendadas ejecutar el bloque a continuacion
        } else {
            // Listar las reservas para que el usuario pueda revisar la reserva a eliminar
            listarReservas();
            System.out.println();

            // Ejecutar un bucle mientras el usuario logra eliminar la reserva.
            while (true){

                // Recibe un index solicitado, este index es el "visual" dado por la funcion listar reservas
                int indexIngresado = Validador.leerEntero(sc, "Ingrese el numero de reserva a eliminar: ");

                // Se ajusta el index al real de array
                int indexEliminar = indexIngresado - 1;

                // Si el index esta dentro del rango de elementos existentes dentro del array
                if (indexEliminar >=0 && indexEliminar < total){

                    // desde la ubicacion de dicho elemento, remplazar moviendo uno a la izquierda cada elemento hasta el ultimo elemento del array
                    for (int i = indexEliminar; i < total -1 ; i++){ // Importante que sea el total -1 porque sino se saldria del index del array.

                        // Se asigna la casilla con el valor del siguiente
                        nombres[i] = nombres[i+1];
                        horas[i] = horas[i+1];
                        codServicios[i] = codServicios[i+1];
                    }
                    // Importante, actualizar el contador con -1, ya que se elimino una reserva
                    total--;
                    // Mensaje de confirmacion de reserva eliminada al usuario
                    System.out.println("Reserva eliminada correctamente.");
                    // Salir de bucle
                    break;
                } else {
                    // Indicar al usuario que el index dado no existe en la lista
                    System.out.println("El numero ingresado no esta registrado.");
                }
            }
        }
        System.out.println("\nSaliendo al menu principal...");
    }

    // Metodo que genera una tabla de reporte de ventas con las reservas agendadas
    public static void reporteFinanciero(){

        // Verificar si hay reservas agendadas para el dia
        if  (total == 0) {
            System.out.println("\nSin reservas registradas para hoy.");
            // De no tener reservas indicar que las ventas son nulas
            System.out.println("Reporte de ventas del dia : $ 0");
        }
        // Si hay reservas se ejecuta el siguiente bloque
        else {
            // Variables de acumulador para los procedimientos agendados
            int ventasTotales = 0;
            int manicures = 0;
            int tintes = 0;
            int cortes = 0;

            // Recorre los servicios y dependiendo de su codigo se acumulan en el contador correspondiente
            for (int i = 0; i <= total-1; i++){
                int procedimiento = codServicios[i];
                switch (procedimiento){
                    case 1:
                        cortes++;
                        break;
                    case 2:
                        tintes++;
                        break;
                    case 3:
                        manicures++;
                        break;
                }
            }

            // Se hace el calculo de la venta final, multiplicando (procedimiento*precio) y sumandolos
            ventasTotales = ((manicures*PRECIOMANICURE) + (tintes*PRECIOTINTE) + (cortes*PRECIOCORTE));


            // Se imprime la tabla con los datos obtenidos
            System.out.println("\n*** REPORTE DE VENTAS DEL DIA ***\n");
            System.out.println("Procedimientos agendados: "+ total);
            System.out.println("Manicures : " + manicures + " \t | Subtotal de venta: $" + (manicures*PRECIOMANICURE));
            System.out.println("Tintes    : " + tintes + " \t | Subtotal de venta: $" + (tintes*PRECIOTINTE));
            System.out.println("Cortes    : " + cortes + " \t | Subtotal de venta: $" + (cortes*PRECIOCORTE));
            System.out.println("Total del ventas del dia: $" + ventasTotales);
        }

        System.out.println("\nSaliendo al menu principal...");
    }

    public static String llamarProcedimiento(int[] codServicios, int index){
        String procedimiento = "";
        switch (codServicios[index]){
            case 1:
                procedimiento = "Corte de cabello";
                return procedimiento;
            case 2:
                procedimiento = "Tinte";
                return procedimiento;
            case 3:
                procedimiento = "Manicure";
                return procedimiento;
            default:
                procedimiento = "";
                return procedimiento;
        }

    }


}
