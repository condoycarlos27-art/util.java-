import java.util.Scanner;

class Aprobacion {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Ingrese el promedio final del estudiante (0 a 10): ");
            double promedio = scanner.nextDouble();

            if (promedio >= 7) {
                System.out.println("APRUEBA");
            } else {
                System.out.println("NO APRUEBA");
            }
        }
    }
}