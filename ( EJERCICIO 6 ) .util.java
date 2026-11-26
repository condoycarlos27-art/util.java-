import java.util.Scanner;

public class Sueldo_Semanal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese las horas trabajadas: ");
        double horas = scanner.nextDouble();
        
        System.out.print("Ingrese el pago por hora: $");
        double tarifa = scanner.nextDouble();
        
        double sueldo;
        
        if (horas <= 40) {
            sueldo = horas * tarifa;
        } else {
            sueldo = (40 * tarifa) + ((horas - 40) * tarifa * 2);
        }
        
        System.out.printf("El sueldo semanal es: $%.2f%n", sueldo);
        
        scanner.close();
    }
}