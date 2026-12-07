
public class Main {

    static final double taxaBonus = 0.2;

    public static void main(String[] args) {
        double salarioBase = 2000.0;

        System.out.println(calculoDeBonusTotal(salarioBase));
    }

    public static double calculoDeBonusTotal(double salarioBase) {
        double valorFinal = salarioBase * taxaBonus;
        return valorFinal;
    }
}







