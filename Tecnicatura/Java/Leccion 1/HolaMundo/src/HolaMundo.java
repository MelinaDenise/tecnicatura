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
//var edadTexto = String.valueOf(10);
//System.out.println("edadTexto = " + edadTexto);
//
//var fraseChar = "Programadores".charAt(4);
//System.out.println("fraseChar = " + fraseChar);
//
//System.out.println("Digite un número: ");
//fraseChar = entrada.nextLine().charAt(0);
//System.out.println("fraseChar = " + fraseChar );

/*
int num1 = 5, num2 = 4;
var solucion = num1 + num2;
System.out.println("Suma solución = " + solucion);

solucion = num1 - num2;
System.out.println("Resta solución = " + solucion);

solucion = num1 * num2;
System.out.println("Multiplicación solución = " + solucion);

solucion = num1 / num2;
System.out.println("División solución = " + solucion);

var solucion2 = 3.4/num2;
System.out.println("solucion2 resultado de la división = " + solucion);

solucion = num1%num2; // Guarda residuo entero de la división
System.out.println("solucion = " + solucion);       

if (num1 % 2 == 0)
 System.out.println("Es un número PAR");
else
 System.out.println("Es un número IMPAR");
*/
/*
int varNum1 = 1, varNum2 = 4;
var varNum3 = varNum1 + 6 - varNum2; // Una operación
System.out.println("varNum3 = " + varNum3);

varNum1 += 1; //
System.out.println("varNum1 = " + varNum1);

// -= += *= /=
varNum2 -= 2;
System.out.println("varNum2 = " + varNum2);
varNum1 *= 5;
System.out.println("varNum1 = " + varNum1);   
varNum3 /= 4;
System.out.println("varNum3 = " + varNum3);
varNum2 %= 6;
System.out.println("varNum1 = " + varNum1);
*/
/*
// Operdores unarios: Cambio de signo
var varA = 7;
var varB = -varA;
System.out.println("varA = " + varA);
System.out.println("varB = " + varB);

// Operador de negación
var varC = true; // Esta literal por defecto en Java es tipo boolean
var varD = !varC; // ACá está invirtiendo el valor
System.out.println("varC = " + varC);
System.out.println("varD = " + varD);

// Operadores unarios de incremento: Preincremento
var varE = 9; // Se va a modificar su valor
var varF = ++varE; // Símbolo antes de la variable
// Primero se incrementa la variable y luego se usa su valor
System.out.println("varE = " + varE); // Se incrementa en la unidad
System.out.println("varF = " + varF); // Va a sumar uno.

// PosIncremento (el símbolo va después de la variable)
var varG = 3;
var varH = varG++; // Primero el valor de la variable y luego el incremento.
System.out.println("varG = " + varG);
System.out.println("varH = " + varH);

// Operadores unarios de decremento
var varI = 4;
var varJ = --varI; // La variable ya está con decremento
System.out.println("varI = " + varI);
System.out.println("varJ = " + varJ);

// PosDecremento
var varK = 8;
var varL = varK--; // Primero el valor de la variable y luego el decremento.
System.out.println("varK = " + varK);
System.out.println("varL = " + varL);
*/
/*
// Operadores de igualdad y relacionales
var aNum = 5;
var bNum = 4;       
var cNum = (aNum == bNum);
System.out.println("cNum = " + cNum );

var dNum = aNum != bNum;
System.out.println("dNum = " + dNum );

var cadenaA = "Hello";
var cadenaB = "Bye, Bye";       
var cVar = cadenaA == cadenaB;
System.out.println("cVar = " + cVar );

var fVar = cadenaA.equals(cadenaB);
System.out.println("fVar = " + fVar);
var gVar = aNum >= bNum;
System.out.println("gVar = " + gVar);

if (aNum % 2 == 0)
 System.out.println("Es un número PAR");
else
 System.out.println("Es un número IMPAR");

var edad = 30; 
var adulto = 18; 
if (edad >= adulto){
System.out.println("Eres mayor de edad");
} else {
System.out.println("Eres menor de edad");
 }
*/
/*
// Operador condicional AND
var valorA = 7;
var valorMinimo = 0; // Rango del 0 al 10
var valorMaximo = 10;
var respuesta = valorA >= 0 && valorA <= 10;

if (respuesta)
    System.out.println("Está dentro del rango establecido");
else
    System.out.println("Está fuera del rango establecido");

var vacaciones = false;
var diaLibre = false;
if (vacaciones || diaLibre)
    System.out.println("Papá puede asistir al juego de su hijo");
else
    System.out.println("Papá no puede asistir al juego de su hijo");
*/
/*
// Operador ternario
var resultadoT = (5 > 4) ? "Verdadero" : "Falso";
System.out.println("resultadoT = " + resultadoT);

var numeroT = 7;
resultadoT = (numeroT % 2 == 0) ? "Es PAR" : "Es IMPAR";
*/  

var x = 5;
var y = 10;
var z = ++x + y--;
System.out.println("x = " + x); // 6
System.out.println("y = " + y); // 9
System.out.println("z = " + z); // 16

var solucionAritmetica = 4 + 5*6 /3; // 4 + ((5*6)/3)
System.out.println("solucionAritmetica = " + solucionAritmetica);

    }   
}