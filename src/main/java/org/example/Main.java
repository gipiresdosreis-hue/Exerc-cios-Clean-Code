
public class Main {

    public static void main(String[] args) {

        double renda = 3000.0;
        int idade = 25;
        boolean nomeLimpo = true;

        System.out.println(aprovarEmprestimo(renda, idade, nomeLimpo));
    }

    public static boolean aprovarEmprestimo(double renda, int idade, boolean nomeLimpo) {

        if (idade < 18) {
            return false;
        }

        if (!nomeLimpo) {
            return false;
        }

        if (renda < 2500.0) {
            return false;
        }

        return true;
    }
}








