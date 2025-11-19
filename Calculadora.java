package CNTRLCTR5;
import java.util.Scanner;

public class Calculadora {
    public static double operar(double x, double y, int opcion) {
        double res = 0;
        if (opcion == 1) {
            res = x + y;
        } else if (opcion == 2) {
            res = x - y;
        } else if (opcion == 3) {
            res = x * y;
        } else if (opcion == 4) {
            if (y != 0) {
                res = x / y;
            } else {
                System.out.println("No se puede dividir por cero");
            }
        } else {
            System.out.println("Número de operación incorrecto");
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número 1: ");
        double n1 = sc.nextDouble();
        System.out.print("Número 2: ");
        double n2 = sc.nextDouble();
        System.out.println("Operaciones: 1 Suma, 2 Resta, 3 Multiplicación, 4 División");
        System.out.print("Selecciona tipo de operación: ");
        int opcion = sc.nextInt();
        double res = operar(n1, n2, opcion);
        System.out.println("Tu resultado es: " + res);
    }
}
