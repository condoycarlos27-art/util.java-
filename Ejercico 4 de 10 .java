import java.util.Scanner;
class BonoEmpresa {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Ingrese años de antigüedad: ");
            double antiguedad = sc.nextDouble();
            System.out.print("Ingrese sueldo mensual: $");
            double sueldo = sc.nextDouble();
            System.out.print("¿Evaluación excelente? (S/N): ");
            String esExcelente = sc.next().toUpperCase();
            int porcBono;

            if(antiguedad >2){
                porcBono =10;
                if(esExcelente.equals("S")) porcBono +=5;
            }else{
                porcBono =0;
                if(esExcelente.equals("S")) porcBono =5;
            }
            double montoBono = sueldo * porcBono /100;
            double total = sueldo + montoBono;
            System.out.println("Porcentaje de bono: "+porcBono+"%");
            System.out.printf("Sueldo total a recibir: $%.2f%n", total);
        }
    }
}