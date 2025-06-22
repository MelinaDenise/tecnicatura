
package leccion.pkg2;

import java.util.Scanner;


public class Leccion2 {

    
    public static void main(String[] args) {
  /* var condicion = true;
   if (condicion){
       System.out.println("Condición verdadera"); // Condicional sinple
   }
   else   
       System.out.println("Condición Falsa"); // Condicional doble
   
   
   var numero = 2;
   var numeroTexto = "Número desconocido";
   
   if (numero == 1) {
            numeroTexto = "Uno";
        } else if (numero == 2) {
            numeroTexto = "Dos";
        } else if (numero == 3) {
            numeroTexto = "Tres";
        } else if (numero == 4) {
            numeroTexto = "Cuatro";
        } 
        else {
            numeroTexto = "Númerono encontrado";
        }

        System.out.println("numeroTexto = " + numeroTexto);
        */
Scanner entrada = new Scanner(System.in);
        System.out.println("Digite un número del 1 al 4: ");
var numero = Integer.parseInt(entrada.nextLine());
var numeroTexto = "Valor desconocido";
switch(numero){
    case 1:
        numeroTexto = "Número uno";
        break;
    case 2:
        numeroTexto = "Número dos";
        break;   
    case 3:
        numeroTexto = "Número tres";
        break;   
    case 4:
        numeroTexto = "Número cuatro";
        break;    
    default:
        numeroTexto = "Caso no encontrado";
}
System.out.println("numeroTexto = " + numeroTexto);
   }      
        
    }
    
