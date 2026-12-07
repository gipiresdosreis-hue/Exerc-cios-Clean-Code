
public class Main {

    public static void main(String[] args) {

        double[] notas = {8.5, 7.0, 9.0, 6.5, 10.0};

        double soma = somarNotas(notas);
        double media = calcularMedia(soma, notas.length);
        double maiorNota = encontrarMaiorNota(notas);

        exibirResultados(soma, media, maiorNota);
    }

    public static double somarNotas(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma;
    }

    public static double calcularMedia(double soma, int quantidadeNotas) {
        return soma / quantidadeNotas;
    }

    public static double encontrarMaiorNota(double[] notas) {
        double maior = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    public static void exibirResultados(
            double soma, double media, double maiorNota) {

        System.out.println("Soma das notas: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Maior nota: " + maiorNota);
    }
}







