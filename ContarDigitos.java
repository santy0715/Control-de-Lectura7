package Recursividad;

public class ContarDigitos {
    // Método que cuenta cuántos dígitos tiene un número
    public static int contarDigitos(int n) {
        // Si el número es 0, devuelve 0
        if (n == 0) return 0;

        // Suma 1 por cada dígito y divide el número entre 10 para quitar el último
        return 1 + contarDigitos(n / 10);
    }

    public static void main(String[] args) {
        // Ejemplo: contar los dígitos del número 12345
        int resultado = contarDigitos(12345);
        System.out.println("El número tiene " + resultado + " dígitos.");
    }
}
