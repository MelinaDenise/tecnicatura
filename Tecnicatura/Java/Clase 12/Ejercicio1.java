// Ejercicio 1 Conversión de hrs

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de horas:");
        String horasTexto = sc.nextLine();
        int horasTotales = Integer.parseInt(horasTexto);
        int semanas = horasTotales / 168;
        int dias = (horasTotales % 168) / 24;
        int horas = horasTotales % 24;

        System.out.println("Semanas: " + semanas);
        System.out.println("Dias: " + dias);
        System.out.println("Horas: " + horas);
    }
}
