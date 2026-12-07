
public class Main {
    double valorMaximo = 200.0;
    double desconto = 0.10;
    double valorAdicional = 15.0;
    double valorInicial = 100.0;

     void main() {
        System.out.println(calcularTotal(valorInicial));
    }

    public double calcularTotal(double valorInicial) {
        if (valorInicial > valorMaximo) {
            return valorInicial - (valorInicial * desconto);
        }
        return valorInicial + valorAdicional;
    }
}


