
package Ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args){
       /* Scanner entrada = new Scanner(System.in);
        System.out.print("Digite un número entre 0 y 10: ");
        int calificacion = Integer.parseInt(entrada.nextLine());

        // Sistema con if-else
        if (calificacion >= 9 && calificacion <= 10) {
            System.out.println("Calificación con if-else: A");
        } else if (calificacion >= 8 && calificacion < 9) {
            System.out.println("Calificación con if-else: B");
        } else if (calificacion >= 7 && calificacion < 8) {
            System.out.println("Calificación con if-else: C");
        } else if (calificacion >= 6 && calificacion < 7) {
            System.out.println("Calificación con if-else: D");
        } else if (calificacion >= 0 && calificacion < 6) {
            System.out.println("Calificación con if-else: F");
        } else {
            System.out.println("Calificación con if-else: Fuera de rango");
        }
        */

// Tarea switch
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese una nota entre 0 y 10: ");
        int nota = Integer.parseInt(entrada.nextLine());

        String calificacion;

        switch (nota) {
            case 10: case 9:
                calificacion = "Sobresaliente";
                break;
            case 8: case 7:
                calificacion = "Notable";
                break;
            case 6:
                calificacion = "Bien";
                break;
            case 5:
                calificacion = "Suficiente";
                break;
            case 4: case 3: case 2: case 1: case 0:
                calificacion = "Insuficiente";
                break;
            default:
                calificacion = "Fuera de rango";
                break;
        }

        System.out.println("Calificación: " + calificacion);

      
    }
}
