package CNTRLCTR5;
import java.util.Scanner;

class Pokemon {
    String nombre;
    String tipo;
    int vida;

    Pokemon(String n, String t, int v) {
        nombre = n;
        tipo = t;
        vida = v;
    }

    void atacar() {
        vida -= 10;
        System.out.println(nombre + " atacó, quedan " + vida + " puntos de vida.");
    }

    void defender() {
        vida += 5;
        System.out.println(nombre + " se defendió, ahora tiene " + vida + " puntos de vida.");
    }
}

public class Juegoo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del Pokémon: ");
        String nombre = sc.nextLine();

        System.out.print("Tipo del Pokémon: ");
        String tipo = sc.nextLine();

        System.out.print("Vida inicial: ");
        int vida = sc.nextInt();

        Pokemon pokemon = new Pokemon(nombre, tipo, vida);

        System.out.print("¿Cuántas veces quieres jugar?: ");
        int turnos = sc.nextInt();

        for (int i = 1; i <= turnos; i++) {
            System.out.println("\n Turno " + i + ": ¿Quieres atacar (1) o defender (2)?");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                pokemon.atacar();
            } else if (opcion == 2) {
                pokemon.defender();
            } else {
                System.out.println(" Pierdes el turno. Opción inválida.");
            }

            if (pokemon.vida <= 0) {
                System.out.println(nombre + " ha perdido el combate.");
                break;
            }
        }
    }
}
