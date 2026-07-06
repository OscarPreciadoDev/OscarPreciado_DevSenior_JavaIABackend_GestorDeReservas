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

    public static void agendar(Scanner sc){

        if (total <= MAXRESERVAS){
            nombres[total] = Validador.leerNombre(sc, "Nombre del cliente: ");
        }
        else {
            System.out.println("Sin cupo para reservas disponible. ");
            System.out.println("No pudo agendarse la reserva.");
            return ;
        }

    }


    public static void listarReservas(){}

    public static void cancelarReservas(Scanner sc){}

    public static void reporteFinanciero(){}
}
