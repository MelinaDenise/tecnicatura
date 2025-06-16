import java.util.Scanner;

// Nuestro primer programa Hola Mundo. Comentario de una sola línea
/* Muchas líneas
más
más y
mááás */ // Comentario extensivo cerrado correctamente

public class HolaMundo {

    public static void main(String[] args) {
        /*
        System.out.println("Hola Mundo desde Java");
        int miVariable = 10;
        System.out.println(miVariable);
        miVariable = 5;
        System.out.println(miVariable);
        // Tipo String
        String miVariableCadena = "Bienvenidos";
        System.out.println(miVariableCadena);
        miVariableCadena = "Sigamos creciendo en programación";
        */

        /*
        // Var = inferencia de tipos en Java
        var miVariableEntera2 = 10;
        var miVariableCadena2 = "Seguimos estudiando";
        System.out.println("miVariableEntera2 = " + miVariableEntera2);
        System.out.println("miVariableCadena2 = " + miVariableCadena2);
        // soutv+Tab
        // Para ejecutar shift + F6
        // Reglas para definir una variable Java

        var miVariableEjemplo = 45;

        var usuario = " Osvaldo";
        var titulo = "Ingeniero";
        var union = titulo + usuario;
        System.out.println(union);

        var a = 8;
        var b = 4;
        System.out.println(usuario + (a + b));
        */

        /*
        // Ejercicio caracteres especiales
        var nombre = "Natalia";
        System.out.println("Nueva línea: \n" + nombre); // Diagonal inversa y "n" salto de línea
        System.out.println("Tabulador: \t" + nombre);
        System.out.println("\t.:MENÚ:.");
        System.out.println("\t \t .:MENÚ:.");
        System.out.println("Retroceso: \b" + nombre); // Caracter de retroceso
        System.out.println("Comillas simples \'" + nombre + "\'");
        System.out.println("Comillas dobles \"" + nombre + "\"");
        */

        /*
        // Clase Scanner
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite su nombre: ");
        var usuario2 = entrada.nextLine();
        System.out.println("usuario2 = " + usuario2);
        System.out.println("Escriba el título: ");
        var titulo2 = entrada.nextLine();
        System.out.println("Resultado: " + titulo2 + " " + usuario2);
        */

        /*
        // Tipos numéricos enteros

        byte numeroEnteroByte = 10;
        System.out.println("numeroEnteroByte = " + numeroEnteroByte);
        System.out.println("Valor mínimo del Byte: " + Byte.MIN_VALUE);
        System.out.println("Valor máximo del Byte: " + Byte.MAX_VALUE);

        short numEnteroShort = 10;
        System.out.println("numEnteroShort = " + numEnteroShort);
        System.out.println("Valor mínimo del short = " + Short.MIN_VALUE);
        System.out.println("Valor máximo del short = " + Short.MAX_VALUE);

        int numeroEnteroInt = 10;
        System.out.println("numeroEnteroInt = " + numeroEnteroInt);
        System.out.println("Valor mínimo del int:  = " + Integer.MIN_VALUE);
        System.out.println("Valor máximo del int:  = " + Integer.MAX_VALUE);

        long numeroEnteroLong = 10;
        System.out.println("numeroEnteroLong = " + numeroEnteroLong);
        System.out.println("Valor mínimo de Long:  = " + Long.MIN_VALUE);
        System.out.println("Valor máximo del Long:  = " + Long.MAX_VALUE);
        */

        /*
        float numFloat = 10.0F;
        System.out.println("numFloat = " + numFloat);
        System.out.println("Valor mínimo de Float:  = " + Float.MIN_VALUE);
        System.out.println("Valor máximo de Float:  = " + Float.MAX_VALUE);

        double numDouble = 10.0D;
        System.out.println("numDouble = " + numDouble);
        System.out.println("Valor mínimo de Double:  = " + Double.MIN_VALUE);
        System.out.println("Valor máximo de Double:  = " + Double.MAX_VALUE);
        */

        /*
        // Inferencia de tipos var y tipos primitivos

        var numEntero = 20; // Las literales sin punto, automáticamente son int
        System.out.println("numEntero = " + numEntero);
        var numFloat = 10.0F;
        System.out.println("numFloat = " + numFloat);
        var numDouble = 10D;
        System.out.println("numDouble = " + numDouble);
        */

        /*
        // Tipos primitivos char
        char miVariableChar = 'a';
        System.out.println("miVariableChar = " + miVariableChar);
        char varCaracter = '\u0024'; // Indicamos a Java la asignación del código unicode
        System.out.println("varCaracter = " + varCaracter);
        char varCaracterDecimal = 36; // Valor decimal del juego de caracteres unicode
        System.out.println("varCaracterDecimal = " + varCaracterDecimal);
        char varCaracterSimbolo = '$'; // Un caracter especial, podemos copiar y pegar desde unicode;
        System.out.println("varCaracterSimbolo = " + varCaracterSimbolo);

        var varCaracter2 = '\u0024';
        System.out.println("varCaracter2 = " + varCaracter2);
        var varCaracterDecimal2 = 36;
        System.out.println("varCaracterDecimal2 = " + varCaracterDecimal2);
        var varCaracterSimbolo2 = '$';
        System.out.println("varCaracterSimbolo2 = " + varCaracterSimbolo2);

        int varEntChar = '$';
        System.out.println("varEntChar = " + varEntChar);
        int caracterChar = 'b';
        System.out.println("caracterChar = " + caracterChar);
        */

        /*
        // Tipos primitivos booleanos
        boolean varBool = true;
        System.out.println("varBool = " + varBool);
        if (varBool) {
            System.out.println("La bandera es verde");
        } else {
            System.out.println("La bandera es roja");
        }
        */
/*
        // Algoritmo ¿Es mayor de edad?
        int edad = 30; // Declaración explícita para compatibilidad
        boolean adulto = edad >= 18; // Expresión booleana
        if (adulto) {
            System.out.println("Eres mayor de edad");
        } else {
            System.out.println("Eres menor de edad");
        }
     */
/*
// Conversión de tipos primitivos
var edad = Integer.parseInt("20");
System.out.println("edad = " + edad);
System.out.println("edad = " + (edad + 1));
var varValorPT = Double.parseDouble("3.1416");  
System.out.println("valorPT = " + varValorPT);

// Pedir un valor
var entrada = new Scanner(System.in);
System.out.println("Digite su edad: ");
edad = Integer.parseInt(entrada.nextLine());
System.out.println("edad = " + edad);
*/

// Conversión de tipos primitivos en Java Parte 2
var edadTexto = String.valueOf(10);
System.out.println("edadTexto = " + edadTexto);

var fraseChar = "Programadores".charAt(4);
System.out.println("fraseChar = " + fraseChar);

System.out.println("Digite un número: ");
fraseChar = entrada.nextLine().charAt(0);
System.out.println("fraseChar = " + fraseChar );
    }
    
}