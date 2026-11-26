import java.util.Scanner;

class Jueves4 {
    public static void main(String[] args) {
        // Plan de materias según semestre y rendimiento
        Scanner sc = new Scanner(System.in);
        System.out.print("Semestre actual (1-4): ");
        int semestre = sc.nextInt();
        System.out.print("Promedio actual: ");
        double promedio = sc.nextDouble();
        int materias;
        switch (semestre) {
            case 1, 2 -> materias = 5;
            case 3, 4 -> materias = 4;
            default -> {
                System.out.println("Semestre inválido");
                return;
            }
        }
        if (promedio >= 8.5) {
            materias++;
        } else if (promedio < 7) {
            materias--;
        }
        if (materias < 3) {
            materias = 3;
        }
        if (materias > 6) {
            materias = 6;
        }
        System.out.println("Materias recomendadas: " + materias);
    }
}