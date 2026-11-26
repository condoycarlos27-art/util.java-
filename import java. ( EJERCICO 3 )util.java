import java.util.Scanner;

class PromedioNotas {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            // Entrada de datos
            System.out.print("Ingrese la primera nota (0 a 10): ");
        double nota1 = scanner.nextDouble();
        
        System.out.print("Ingrese la segunda nota (0 a 10): ");
        double nota2 = scanner.nextDouble();
        
        System.out.print("Ingrese la tercera nota (0 a 10): ");
        double nota3 = scanner.nextDouble();
        
        // Cálculo del promedio
        double promedio = (nota1 + nota2 + nota3) / 3;
        
        // Mostrar resultado
        System.out.printf("El promedio del estudiante es: %.2f%n", promedio);
        
        scanner.close();
    }
}
}