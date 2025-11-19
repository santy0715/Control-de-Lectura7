package CNTRLCTR5;

import java.time.LocalTime;
import java.util.Scanner;

public class Saludo {
    String nom;

    public Saludo(String nom) {
        this.nom = nom;
    }
    public void Hora() {
        int hora = LocalTime.now().getHour();

        if (hora < 12) {
            System.out.println("Buenos días, " + nom);
        } else if (hora < 18) {
            System.out.println("Buenas tardes, " + nom);
        } else {
            System.out.println("Buenas noches, " + nom);
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese su nombre:");
        String nom = entrada.nextLine();

        Saludo p1 = new Saludo(nom);

        p1.Hora();
    }
}
