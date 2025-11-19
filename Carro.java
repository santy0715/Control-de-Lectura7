package CNTRLCTR5;

public class Carro {

    String nom;

    public Carro(String nom) {
        this.nom = nom;
    }

    public void mostrarVel(double distancia, double tiempo) {
        double vel = calcularVel(distancia, tiempo);
        System.out.println("la velcidad promedio del "+ nom + " es de:"+ vel + " km por hora");
    }

    public static double calcularVel(double distancia, double tiempo) {
        return distancia / tiempo;
    }

    public static void main(String[] args) {
        Carro carro = new Carro("PoliBus");
        carro.mostrarVel(80, 2);
    }
}