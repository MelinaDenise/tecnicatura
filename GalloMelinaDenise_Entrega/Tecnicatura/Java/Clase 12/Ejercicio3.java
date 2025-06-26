import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese nota de Participación:");
        double participacion = Double.parseDouble(sc.nextLine().trim());

        System.out.println("Ingrese nota del primer parcial:");
        double parcial1 = Double.parseDouble(sc.nextLine().trim());

        System.out.println("Ingrese nota del segundo parcial:");
        double parcial2 = Double.parseDouble(sc.nextLine().trim());

        System.out.println("Ingrese nota del examen final:");
        double examenFinal = Double.parseDouble(sc.nextLine().trim());

        double notaFinal = (participacion * 0.10) + (parcial1 * 0.25) + (parcial2 * 0.25) + (examenFinal * 0.40);

        System.out.println("La nota final es: " + notaFinal);
    }
}
