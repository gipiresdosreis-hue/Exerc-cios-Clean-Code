
public class Main {

    public static void main(String[] args) {

        double[] turmaA = {7.5, 8.0, 6.5, 9.0};
        double[] turmaB = {5.0, 6.0, 7.0, 8.0};

        System.out.println("Média A: " + calcularMedia(turmaA));
        System.out.println("Média B: " + calcularMedia(turmaB));
    }

    public static double calcularMedia(double[] notas) {

        double soma = 0;

        for (double n : notas) {
            soma += n;
        }

        return soma / notas.length;
    }
}








