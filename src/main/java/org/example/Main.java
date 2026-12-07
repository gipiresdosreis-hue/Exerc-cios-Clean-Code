
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    private static final String nomeArquivo = "alunos.txt";

    public static void main(String[] args) {
        lerAlunos();
    }

    public static void lerAlunos() {

        try (BufferedReader leitor = new BufferedReader(
                new FileReader(nomeArquivo))) {

            exibirConteudo(leitor);

        } catch (FileNotFoundException e) {
            System.out.println("Erro: arquivo não encontrado: " + nomeArquivo);

        } catch (IOException e) {
            System.out.println("Erro durante a leitura do arquivo: " + e.getMessage());
        }
    }

    private static void exibirConteudo(BufferedReader leitor) throws IOException {

        String linha;

        while ((linha = leitor.readLine()) != null) {
            System.out.println(linha);
        }
    }
}




















