package Recursividad;

public class Invertir {
    // Método que invierte un texto (cadena)
    public static String invertir(String str) {
        // Si el texto está vacío, lo devuelve igual
        if (str.isEmpty()) return str;

        // Llama al método con el texto sin la primera letra,
        // y al final agrega esa primera letra
        return invertir(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        // Ejemplo: invertir la palabra "hola"
        String resultado = invertir("hola");
        System.out.println("La palabra invertida es: " + resultado);
    }
}
