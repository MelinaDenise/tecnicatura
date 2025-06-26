import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el valor de a:");
        String aTexto = sc.nextLine().trim(); // limpiamos espacios
        int a = Integer.parseInt(aTexto);

        System.out.println("Ingrese el valor de b:");
        String bTexto = sc.nextLine().trim();
        int b = Integer.parseInt(bTexto);

        int resultado = (a * a) + (b * b) + (2 * a * b);

        System.out.println("El resultado de (a + b)^2 es: " + resultado);
    }
}
