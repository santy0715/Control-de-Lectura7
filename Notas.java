package CNTRLCTR5;

public class Notas {

    public static double calcularProm(double[] notas) {
        double sum = 0;
        for (int i = 0; i < notas.length; i++){
            sum += notas[i];
        }
        return sum / notas.length;
    }

    public static void main(String[] args) {
        double[] notasAlum = {3.5, 4.0, 2.8, 5.0, 4.2};
        double promedio = calcularProm(notasAlum);
        System.out.println("El promedio del alunmo es: " + promedio);
    }
}
