import java.util.Scanner;

public class Rectangulo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese el largo del terreno (metros): ");
        double largo = scanner.nextDouble();
        
        System.out.print("Ingrese el ancho del terreno (metros): ");
        double ancho = scanner.nextDouble();
        
        double area = largo * ancho;
        double perimetro = 2 * (largo + ancho);
        
        System.out.printf("Área del terreno: %.2f m²%n", area);
        System.out.printf("Perímetro del terreno: %.2f m%n", perimetro);
        
        scanner.close();
    }
}