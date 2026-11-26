import java.util.Scanner;
class NotaLetra {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese letra de calificación (A‑F): ");
            String letra = sc.next().toUpperCase();
            switch(letra){
                case "A" -> System.out.println("Rango: 9,0 a 10,0");
                case "B" -> System.out.println("Rango: 8,0 a 8,9");
                case "C" -> System.out.println("Rango: 7,0 a 7,9");
                case "D" -> System.out.println("Rango: 6,0 a 6,9");
                case "F" -> System.out.println("Rango: 0,0 a 5,9");
                default -> System.out.println("Letra inválida.");
            }
        }
    }
}