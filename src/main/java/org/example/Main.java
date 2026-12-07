
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nome;
        int idade;

        System.out.println("Informe seu nome:");
        nome = entrada.nextLine();

        System.out.println("Informe sua idade:");
        idade = entrada.nextInt();

        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else {
            System.out.println("Menor de idade");
        }

        salvarArquivo(nome, idade);

        entrada.close();
    }

    public static void salvarArquivo(String nome, int idade) {

        try {
            FileWriter arquivo = new FileWriter("cadastro.txt");

            arquivo.write("Nome: " + nome );
            arquivo.write("Idade: " + idade);

            if (idade >= 18) {
                arquivo.write(" Maior de idade");
            } else {
                arquivo.write("Menor de idade");
            }

            arquivo.close();

            System.out.println("Cadastro salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}



















