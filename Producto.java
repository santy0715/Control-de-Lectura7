package Recursividad;

public class Producto {
    // Método que multiplica dos números usando sumas
    public static int producto(int a, int b) {
        // Si b es 0, cualquier número por 0 es 0
        if (b == 0) return 0;

        // Suma 'a' tantas veces como diga 'b'
        return a + producto(a, b - 1);
    }

    public static void main(String[] args) {
        // Ejemplo: multiplicar 4 por 3
        int resultado = producto(4, 3);
        System.out.println("El producto de 4 y 3 es: " + resultado);
    }
}
