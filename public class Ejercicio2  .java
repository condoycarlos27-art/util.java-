import java.util.Scanner;

class Ejercicio2 {
     public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);
         
         System.out.print("Ingrese viajes por día: ");
         int viajes_por_dia = scanner.nextInt();
         
         System.out.print("Ingrese costo del pasaje: $");
         double costo_pasaje = scanner.nextDouble();
         
         System.out.print("Ingrese días que viaja a la semana: ");
         int dias_semana = scanner.nextInt();
         
         double gasto_total = viajes_por_dia * costo_pasaje * dias_semana;
         
         System.out.printf("El gasto total semanal es: $%.2f%n", gasto_total);
         
         scanner.close();
     }
 }