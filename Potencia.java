package Recursividad;

public class Potencia {
    // Método que calcula a elevado a la potencia b
    public static int potencia(int a, int b) {
        // Si el exponente b es 0, todo número elevado a 0 es 1
        if (b == 0) return 1;

        // Si b es par, multiplica a por sí mismo y divide b entre 2
        if (b % 2 == 0) return potencia(a * a, b / 2);

        // Si b es impar, multiplica a por la potencia con exponente b - 1
        return a * potencia(a, b - 1);
    }

    public static void main(String[] args) {
        // Ejemplo: calcular 2 elevado a la 5
        int resultado = potencia(2, 5);
        System.out.println("2 elevado a la 5 es: " + resultado);
    }
}

