
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("bienvendio a la calculadora!");

        System.out.println("Porfavor ingresa dos numeros:");

        System.out.println("numero 1: ");
        double num1 = scanner.nextDouble();
        System.out.println("numero 2: ");
        double num2 = scanner.nextDouble();

        System.out.println("Selecciona operacion: ");
        System.out.println("1 - suma");
        System.out.println("2 - resta");
        System.out.println("3 - multiplicacion");

        int opcion = scanner.nextInt();
        double resultado;

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.println("El resultado es: " + resultado);
                break;

            case 2:
                resultado = num1 - num2;
                System.out.println("El resultado es: " + resultado);
            case 3:
                  resultado = num1 * num2;
                System.out.println("El resultado es: " + resultado);    
            
            default:
                System.out.println("opcion invalida" );     

                break;

            }  
        
         scanner.close();


    }
}