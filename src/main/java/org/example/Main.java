
public class Main {
    static void main() {
        int idade = 20;
        System.out.println(verificacaoIdade(idade));
    }

    public static boolean verificacaoIdade(int idade) {

        if (idade >= 18) {
            return true;
        }
        return false;
    }
}


