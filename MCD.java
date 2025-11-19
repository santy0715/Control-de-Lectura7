package Recursividad;

public class MCD {
    // Método que calcula el Máximo Común Divisor (MCD) de dos números
    public static int mcd(int a, int b) {
        // Si b es 0, el MCD es a
        if (b == 0) return a;

        // Si no, vuelve a llamar al método con (b, a % b)
        return mcd(b, a % b);
    }

    public static void main(String[] args) {
        // Ejemplo: calcular el MCD de 24 y 18
        int resultado = mcd(24, 18);
        System.out.println("El MCD de 24 y 18 es: " + resultado);
    }
}
