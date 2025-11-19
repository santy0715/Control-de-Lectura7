package Recursividad;

public class SumaDigitos {
    // Método que suma los dígitos de un número
    public static int sumaDigitos(int n) {
        // Si el número es 0, devuelve 0
        if (n == 0) return 0;

        // Toma el último dígito (n % 10) y lo suma con el resto del número (n / 10)
        return n % 10 + sumaDigitos(n / 10);
    }

    public static void main(String[] args) {
        // Ejemplo: sumar los dígitos del número 1234
        int resultado = sumaDigitos(1234);
        System.out.println("La suma de los dígitos es: " + resultado);
    }
}
