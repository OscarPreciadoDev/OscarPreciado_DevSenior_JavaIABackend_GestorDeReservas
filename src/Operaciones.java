// El cerebro. Guarda y transforma las reservas
// Aqui viven los arreglos paralelos
// Agendar, listar, cancelar. Calcular el reporte del dia

import java.util.Scanner;

public class Operaciones {

    // Declaraciones de arreglos paralelos de almacenamiento de datos

    static final int MAXRESERVAS = 11;

    static String[] nombres = new String[MAXRESERVAS];
    static int[] horas = new int[MAXRESERVAS];
    static int[] codServicios = new int[MAXRESERVAS];
    static int total = 0;

    // Metodo para agendar una reserva

    public static void agendar(Scanner sc){

        System.out.println("\n*** MENU DE INGRESO DE RESERVAS ***");

        if (total < MAXRESERVAS){
            nombres[total] = Validador.leerNombre(sc, "Nombre del cliente: ");
            horas[total] = Validador.leerHora(sc, horas, total);
            codServicios[total] = Validador.leerServicio(sc);
            total++;
            System.out.println("Reserva agendada correctamente.");

        }
        else {
            System.out.println("Sin cupo para reservas disponible. ");
            System.out.println("No pudo agendarse la reserva.");
            return ;
        }

        System.out.println("Saliendo al menu principal...");

    }

    // Metodo para listar las reservas

    public static void listarReservas(){

        if (total == 0) {
            System.out.println("\nSin reservas registradas para hoy.");
        } else {
            System.out.println("\n*** LISTA DE RESERVAS DEL DIA ***\n");
            System.out.printf("%-18s | %-15s | %-5s%n", "  Nombre", "Procedimiento", "Hora");
            System.out.println("-".repeat(45));

            for (int i = 0; i < total; i++) {
                String procedimiento = llamarProcedimiento(codServicios, i);
                String numeroYNombre = (i + 1) + ". " + nombres[i];
                System.out.printf("%-18s | %-15s | %02d:00%n", numeroYNombre, procedimiento, horas[i]);
            }
        }
    }

    public static void cancelarReservas(Scanner sc){

        if (total == 0 ){
            System.out.println("\nSin reservas registradas para hoy.");
        } else {
            listarReservas();
            while (true){
                int indexEliminar = Validador.leerEntero(sc, "Ingrese el numero de reserva a eliminar: ");
                if (indexEliminar < 1 && indexEliminar > total){
                    System.out.println("El numero ingresado no esta registrado.");
                } else {
                    nombres[indexEliminar] = "";
                    FIN DE ADELANTO HEREEEEEEEEEEEEEEEEEE
                }

            }
        }


    }

    public static void reporteFinanciero(){}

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
