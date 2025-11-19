package Recursividad;

public class MayorPotenciaDeDos {
    // Método que encuentra la mayor potencia de 2 menor o igual que n
    public static int mayorPotenciaDeDos(int n) {
        // Si el número es menor que 2, la mayor potencia de 2 es 1
        if (n < 2) return 1;

        // Llama al método con la mitad del número
        int mitad = mayorPotenciaDeDos(n / 2);

        // Multiplica por 2 para volver a subir al valor correcto
        return mitad * 2;
    }

    public static void main(String[] args) {
        // Ejemplo: buscar la mayor potencia de 2 menor o igual a 20
        int resultado = mayorPotenciaDeDos(20);
        System.out.println("La mayor potencia de 2 menor o igual a 20 es: " + resultado);
    }
}
