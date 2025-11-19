package Recursividad;

public class Buscar {
    // Método que busca un número dentro de un arreglo (lista)
    public static boolean buscar(int[] arr, int n, int index) {
        // Si ya llegamos al final del arreglo y no lo encontramos → falso
        if (index == arr.length) return false;

        // Si el número en la posición actual es igual al que buscamos → verdadero
        if (arr[index] == n) return true;

        // Si no, sigue buscando en la siguiente posición
        return buscar(arr, n, index + 1);
    }

    public static void main(String[] args) {
        // Ejemplo: buscar el número 7 en el arreglo
        int[] numeros = {2, 4, 6, 7, 9};
        boolean encontrado = buscar(numeros, 7, 0);
        System.out.println("¿El número 7 está en el arreglo? " + encontrado);
    }
}
