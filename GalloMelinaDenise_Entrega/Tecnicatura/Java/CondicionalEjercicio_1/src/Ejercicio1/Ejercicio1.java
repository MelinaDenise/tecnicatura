
package Ejercicio1;

import java.util.Scanner;


public class Ejercicio1 {
    public static void main(String[] args){ 
 Scanner entrada = new Scanner(System.in);
        
        System.out.println("Digite un mes del año: ");
        var mes = Integer.parseInt(entrada.nextLine()); 
        var estacion = "Estación desconocida.";
        if (mes == 1 || mes == 2 || mes == 12) {
            estacion = "Verano";
        } else if (mes == 3 || mes == 4 || mes == 5) {
            estacion = "Otonio";
        } else if (mes == 6 || mes == 7 || mes == 8) {
            estacion = "Invierno";
        } else if (mes == 9 || mes == 10 || mes == 11) {
            estacion = "Primavera";
        } else {
            estacion = "Mes inválido. Por favor, ingresa un número entre 1 y 12.";
        }
        System.out.println("estación = " + estacion);
}

  }